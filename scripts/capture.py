"""Record a demonstration on a disposable Android emulator without user data."""
import re
import subprocess as sp
import time
from pathlib import Path
import xml.etree.ElementTree as ET

package = 'com.example.todolist'
dest = Path('verification/device')
dest.mkdir(parents=True, exist_ok=True)

def adb(*args):
    return sp.check_output(['adb', *map(str, args)], timeout=45)

def shell(*args):
    return adb('shell', *args).decode().strip()

def dump():
    shell('uiautomator', 'dump', '/sdcard/module3-ui.xml')
    return ET.fromstring(adb('exec-out', 'cat', '/sdcard/module3-ui.xml'))

def bounds(node):
    return tuple(map(int, re.findall(r'\d+', node.get('bounds', ''))))

def find(label, scroll=False):
    for attempt in range(7):
        tree = dump()
        for node in tree.iter('node'):
            if label in (node.get('text', '').splitlines() + node.get('content-desc', '').splitlines()):
                x,y,r,b = bounds(node)
                if r > x and b - y >= 12:
                    return x,y,r,b
        if scroll and attempt >= 1:
            w,h = bounds(tree.find('node'))[2:]
            shell('input', 'swipe', w//2, int(.78*h), w//2, int(.33*h), 400)
        time.sleep(.5)
    raise RuntimeError(f'No visible element {label!r}')

def click(text, scroll=False):
    x,y,r,b = find(text, scroll)
    shell('input', 'tap', (x+r)//2, (y+b)//2)
    time.sleep(.65)

def back():
    shell('input','keyevent','KEYCODE_BACK')
    time.sleep(.8)

def snap(name, text):
    find(text)
    time.sleep(.5)
    png = adb('exec-out', 'screencap', '-p')
    if not png.startswith(b'\x89PNG\r\n\x1a\n'):
        raise ValueError('screencap did not return a PNG')
    (dest / (name + '.png')).write_bytes(png)
    print(name, len(png), flush=True)

def launch():
    shell('am','start','-W','-a','android.intent.action.MAIN','-c','android.intent.category.LAUNCHER','-f','0x10200000','-n',package+'/.MainActivity')
    time.sleep(1)

def rotate(turn):
    shell('settings','put','system','user_rotation',turn)
    time.sleep(2)

if __name__ == '__main__':
    if shell('getprop','ro.kernel.qemu') != '1' and shell('getprop','ro.boot.qemu') != '1':
        raise RuntimeError('For an isolated emulator only.')
    old_rotate = shell('settings','get','system','accelerometer_rotation')
    old_angle = shell('settings','get','system','user_rotation')
    old_night = shell('cmd','uimode','night').split()[-1]
    adb('install','-r','app/build/outputs/apk/debug/app-debug.apk')
    shell('settings','put','system','accelerometer_rotation',0)
    try:
        rotate(0)
        shell('cmd','uimode','night','no')
        shell('am','force-stop',package)
        launch()
        snap('01-home','Перейти в Details')
        shell('cmd','uimode','night','yes')
        time.sleep(2)
        snap('02-dark','Перейти в Details')
        shell('cmd','uimode','night','no')
        time.sleep(2)
        click('Жизненный цикл')
        snap('03-lifecycle','Жизненный цикл')
        shell('input','keyevent','KEYCODE_HOME')
        time.sleep(2)
        launch()
        if any(n.get('text')=='Назад' for n in dump().iter('node')):
            back()
        click('Счётчик',True)
        snap('04-zero','0')
        for _ in range(3):
            click('Увеличить')
        snap('04-three','3')
        rotate(1)
        snap('04-rotate','3')
        rotate(0)
        back()
        click('Перейти в Details')
        snap('05-details','Details')
        back()
        snap('05-return','Перейти в Details')
        click('Адаптивный макет',True)
        snap('06-compact','Список')
        rotate(1)
        snap('06-landscape','Список')
        shell('wm','size','1440x2560')
        shell('wm','density',320)
        time.sleep(2)
        snap('06-expanded','Список')
        rotate(0)
        snap('06-medium','Список')
        shell('wm','size','reset')
        shell('wm','density','reset')
        time.sleep(2)
        back()
        find('TodoList',True)
        snap('01-scroll','TodoList')
        click('TodoList')
        snap('07-list','Выполнено: 1 из 3')
        click('Купить молоко')
        snap('07-detail','Статус: В работе')
        click('К списку')
        click('Статус: Купить молоко')
        snap('08-checked','Выполнено: 2 из 3')
        click('Купить молоко')
        snap('08-detail','Статус: Выполнено')
        click('Назад')
        snap('08-back','Выполнено: 2 из 3')
    finally:
        (dest / 'lifecycle.txt').write_bytes(adb('logcat','-d','-v','time','-s','Module3Lifecycle:D'))
        shell('wm','size','reset')
        shell('wm','density','reset')
        shell('settings','put','system','user_rotation',old_angle)
        shell('settings','put','system','accelerometer_rotation',old_rotate)
        shell('cmd','uimode','night',old_night if old_night in ('yes','no','auto') else 'no')
