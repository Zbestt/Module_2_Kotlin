# Модуль 3. Kotlin и Jetpack Compose

В одном Android-приложении собраны практические задания 1–8. На главном экране выберите карточку нужного примера. Первый пункт объединяет список и тему. Для просмотра списка из трёх задач откройте TodoList.

## Исходники и тесты

Ветка `module-3` содержит третью практическую часть курса. Чтобы открыть именно её, скачайте [ZIP с проектом](https://github.com/Zbestt/Module_2_Kotlin/archive/refs/heads/module-3.zip) или выполните команду

    git clone --branch module-3 --single-branch https://github.com/Zbestt/Module_2_Kotlin.git Module_3_Kotlin

[Приложение](app/src/main/java/com/example/todolist) · [Модульные тесты](app/src/test/java/com/example/todolist) · [UI-тесты](app/src/androidTest/java/com/example/todolist) · [Запуски сборки](https://github.com/Zbestt/Module_2_Kotlin/actions?query=branch%3Amodule-3)

## Запуск

Распакуйте проект, откройте в Android Studio каталог с settings.gradle.kts и дождитесь синхронизации Gradle. Для сборки нужны JDK 17, Android SDK Platform 35, доступ к Google Maven, Maven Central и Gradle. В проект включён Gradle Wrapper 8.9. Конфигурация app рассчитана на Android 7.0 (API 24) и выше.

В терминале macOS или Linux из корня проекта выполните команды ниже. Если архиватор убрал право запуска у скрипта, сначала выполните chmod +x gradlew. В Windows используйте gradlew.bat.

    ./gradlew :app:assembleDebug
    ./gradlew :app:testDebugUnitTest
    ./gradlew :app:connectedDebugAndroidTest

Последняя команда требует запущенного эмулятора или устройства с включённой отладкой. Сборка создаёт app/build/outputs/apk/debug/app-debug.apk. Отчёты Gradle появятся в app/build/reports. Файл .github/workflows/android.yml задаёт проверку на GitHub Actions при публикации проекта.

## Проверка заданий

1. HomeScreen.kt содержит модель PracticeCard и LazyColumn. Прокрутите экран до нижней карточки и вернитесь к началу.
2. В presentation/ui/theme лежат Color.kt, Type.kt, Shape.kt и Theme.kt. Поменяйте системную тему. Палитры заданы вручную без экспорта из Material Theme Builder. Noto Sans добавлен из локального набора проекта. Лицензия приведена в FONT-LICENSE.txt.
3. Откройте Logcat с фильтром tag:Module3Lifecycle. Сверните приложение, вернитесь и поверните экран. При первом запуске ожидаются onCreate, onStart, onResume. При пересоздании проверьте вызовы onPause, onStop, onDestroy и повторное создание.
4. На экране счётчика нажмите «Увеличить» трижды и поверните устройство. Значение должно остаться равным 3.
5. Нажмите «Перейти в Details», затем «Назад». Должен снова появиться экран «Практические задания».
6. В адаптивном макете выберите «Проверка». На ширине 390 dp описание располагается под списком, при 720 и 960 dp — справа от списка. Для предварительного просмотра откройте Previews.kt в режиме Split или Design.
7. В TodoList нажмите флажок первой задачи. Количество выполненных должно измениться с 1 до 2. Откройте карточку «Купить молоко», проверьте статус и вернитесь. Изменения хранятся в памяти до уничтожения модели. При новом запуске процесса данные читаются из app/src/main/assets/todos.json.
8. В app/src/test находятся семь JUnit-тестов. В app/src/androidTest расположены пять тестов Compose, включая три обязательных сценария TodoList.

## Устройство приложения

Код находится в app/src/main/java/com/example/todolist. Каталог domain содержит модель, интерфейс репозитория и операции чтения и смены статуса. В data находятся источник JSON, DTO, парсер и кэширующий репозиторий. Слой presentation включает ViewModel и экраны. ModuleNavHost связывает маршруты и создаёт зависимости. Для карточки передаётся только целочисленный id.

## Результаты сборки и демонстрации

После успешного выполнения workflow Android откройте Actions, выберите запуск и скачайте артефакт android-results. В нём находятся APK, отчёты Gradle, снимки экранов и файл lifecycle.txt с сообщениями Module3Lifecycle. Снимки получаются командой adb exec-out screencap на демонстрационном эмуляторе API 34.

Для повторения сценария используйте чистый эмулятор Pixel 6 с API 34. После сборки выполните bash scripts/verify.sh. Скрипт временно меняет ориентацию, системную тему, разрешение и плотность эмулятора. После демонстрации он возвращает параметры дисплея к стандартным. На личных устройствах запуск заблокирован.

В verification/junit.txt сохранён вывод отдельного локального запуска JUnitCore для семи тестов на JVM. В тестах используется файл src/main/assets/todos.json приложения.
