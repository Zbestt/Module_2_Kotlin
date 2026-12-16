package com.example.firstapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random
import com.example.firstapplication.ui.theme.FirstApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Перезапись жизненного цикла onCreate
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Заполнение экрана по всей поверхности
        setContent { // Заполнение контентом
            FirstApplicationTheme { // Имплементация кастомной цветовой схемы
                // Метод расположения контента на экране
                Scaffold(modifier = Modifier) { innerPadding ->//.fillMaxSize()) { innerPadding ->

                    ShoppingCartScreen(modifier = Modifier.padding(innerPadding))
                }

            }
        }
    }
}

// ЗАДАНИЕ 1
@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(all = 16.dp)) {
        if (name == null) {
            Text(
                text = "Имя не задано"
            )
        } else {
            Text(
                text = "Привет, $name !"
            )
        }
    }
}


// ЗАДАНИЕ 2: Три макета предпросмотра (@Preview)
// ==========================================

// 1. Портретная ориентация
@Preview(
    name = "portrait",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=200dp,height=406dp"
)
@Composable
fun HelloPreviewPortrait() {
    Hello(name = "Башыр")
}

// 2. Альбомная ориентация (landscape)
@Preview(
    name = "landscape",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=400dp,height=200dp"
)
@Composable
fun HelloPreviewLandscape() {
    Hello(name = "Башыр")
}

// 3. Круглый дисплей (round) размером 200dp x 200dp с жёлтым фоном
@Preview(
    name = "round",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=200dp,height=200dp,isRound=true",
    backgroundColor = 0xFFFFFF00
)
@Composable
fun HelloPreviewRound() {
    Hello(name = "Башыр")
}


// ЗАДАНИЕ 3: Варианты отображения длинного текста
// (Строку long_text необходимо добавить в res/values/strings.xml)
// ==========================================
@Composable
fun Ex3() {
    Column(modifier = Modifier.padding(16.dp)) {
        // Вариант 1: Зеленый цвет, размер 16.sp, курсив, по центру
        Text(
            text = stringResource(id = R.string.long_text),
            color = Color.Green,
            fontSize = 16.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Вариант 2: Одна строка, в конце многоточие (...) при нехватке места
        Text(
            text = stringResource(id = R.string.long_text),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Вариант 3: Отступ сверху 48.sp, размер 24.sp, черный текст, зеленый фон, подчеркивание
        Text(
            text = stringResource(id = R.string.long_text),
            fontSize = 24.sp,
            color = Color.Black,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .padding(top = 48.dp)
                .background(Color.Green)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Ex3Preview() {
    Ex3()
}

// ЗАДАНИЕ 4: Кастомная кнопка (Surface + Text)
// ==========================================
@Composable
fun ButtonTask(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 50.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Surface(
            shape = RoundedCornerShape(size = 16.dp),
            border = BorderStroke(width = 2.dp, color = Color.Gray),
            color = Color.LightGray,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Нажми на меня",
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(all = 16.dp)
            )
        }
    }
}

@Preview(name = "ButtonPreview - portrait", showBackground = true, showSystemUi = true)
@Composable
fun ButtonTaskPreview() {
    ButtonTask()
}


// ЗАДАНИЕ 5: Серый контейнер с круглым компонентом инициалов
// ==========================================
@Composable
fun InitialsTask(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .padding(vertical = 16.dp)
                .fillMaxHeight() // Занимает всю доступную высоту контейнера
                .aspectRatio(1f)   // Делает ширину равной высоте (образуя квадрат, который обрежется в круг)
                .clip(CircleShape)
                .background(Color(0xFFFF9800)), // Оранжевый цвет круга
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "АБ",
                color = Color.Black
            )
        }
    }
}

@Preview(name = "Task1Preview - portrait", showBackground = true, showSystemUi = true)
@Composable
fun InitialsTaskPreview() {
    InitialsTask()
}


// ЗАДАНИЕ 6: Работа с векторным изображением (circle.xml)
// ==========================================

// 1. Круг в правом верхнем углу (чёрный фон 240x120)
@Composable
fun CircleTopRight(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle",
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

// 2. Растянутый фиолетовый круг по центру (синий фон 240x120)
@Composable
fun CircleCenterStretched(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue)
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle",
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF9C2780)) // Фиолетовый оттенок
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Task6Preview() {
    Column(modifier = Modifier.padding(16.dp)) {
        CircleTopRight()
        Spacer(modifier = Modifier.height(16.dp))
        CircleCenterStretched()
    }
}


// ==========================================
// ЗАДАНИЕ 7: Карточки контактов через Column и Row (с новыми данными)
// ==========================================
@Composable
fun ContactCard(
    name: String,
    middleName: String,
    surname: String,
    phone: String,
    address: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(16.dp)
    ) {
        Text(text = name, color = Color.Black)
        Text(text = middleName, color = Color.Black)
        Text(text = surname, color = Color.Black)
        Text(text = phone, color = Color.Black)
        Text(text = address, color = Color.Black)
    }
}

@Composable
fun ContactColumn(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ContactCard(
            name = "Имя: Александр",
            middleName = "Отчество: Сергеевич",
            surname = "Фамилия: Пушкин",
            phone = "Мобильный телефон: +7 495 183 71 99",
            address = "Адрес: г. Санкт-Петербург, набережная Мойки, д. 12"
        )
        ContactCard(
            name = "Имя: Михаил",
            middleName = "Отчество: Юрьевич",
            surname = "Фамилия: Лермонтов",
            phone = "Мобильный телефон: +7 495 222 33 44",
            address = "Адрес: г. Москва, ул. Малая Молчановка, д. 2"
        )
        ContactCard(
            name = "Имя: Сергей",
            middleName = "Отчество: Александрович",
            surname = "Фамилия: Есенин",
            phone = "Мобильный телефон: +7 495 555 66 77",
            address = "Адрес: Рязанская область, с. Константиново"
        )
    }
}

@Composable
fun ContactRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "Имя: Александр", color = Color.Black)
            Text(text = "Отчество: Сергеевич", color = Color.Black)
            Text(text = "Фамилия: Пушкин", color = Color.Black)
            Text(text = "Мобильный телефон: +7 495 183 71 99", color = Color.Black)
            Text(text = "Адрес: г. Санкт-Петербург, набережная Мойки, д. 12", color = Color.Black)
        }
        Image(
            painter = painterResource(id = android.R.drawable.star_on),
            contentDescription = "Star",
            modifier = Modifier.size(32.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContactPreview() {
    //ContactColumn()
    ContactRow()
}


// ЗАДАНИЕ 8: Трекер воды со счётом дней и нормы
// ==========================================
@Composable
fun WaterTracker(modifier: Modifier = Modifier) {
    var waterCount by remember { mutableIntStateOf(0) }
    var daysStreak by remember { mutableIntStateOf(0) }

    val primaryColor = Color(0xFF3F51B5)
    val secondaryColor = Color(0xFF455A64)
    val buttonTextColor = Color.White

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка добавления воды (+250 мл)
        Button(
            onClick = { waterCount += 250 },
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопка завершения дня
        Button(
            onClick = {
                if (waterCount >= 1500) {
                    daysStreak += 1
                } else {
                    daysStreak = 0
                }
                waterCount = 0
            },
            colors = ButtonDefaults.buttonColors(containerColor = secondaryColor)
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Вывод количества дней подряд с нормой $\ge 1500$ мл
        Text(
            text = "Дней подряд с нормой 1500 мл: $daysStreak",
            fontSize = 18.sp,
            color = primaryColor
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    WaterTracker()
}


// ==========================================
// ЗАДАНИЕ 10: Корзина интернет-магазина с исправленной логикой
// ==========================================

// Модели данных
data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

@Composable
fun ShoppingCartScreen(modifier: Modifier = Modifier) {
    // Начальное состояние корзины
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }


    // Считаем сумму и количество динамически через состояния (без глобальных переменных)
    val totalSum = products.sumOf { it.price }
    val productSize = products.size

    // Показываем Toast один раз при изменении суммы, если она стала больше 500
    val context = LocalContext.current
    LaunchedEffect(key1 = totalSum){
        if (totalSum > 500) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }



    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Выводим список товаров
        for (product in products) {
            Text(text = "${product.name} - ${product.price} рублей")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Выводим общую сумму
        Text(
            text = "Товаров на сумму: $totalSum рублей",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Блок добавления товара
        AddProductSection {
            val newProduct = Product(
                id = products.size,
                name = "Товар #${products.size + 1}",
                price = Random.nextInt(100, 500)
            )
            // Создаем новый список для корректной рекомпозиции
            products = products + newProduct
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Блок удаления товара (показывается только если товары есть)
        RemoveProductSection(hasProducts = productSize > 0) {
            products = products.dropLast(1) // удаляем последний товар
        }
    }
}

@Composable
fun AddProductSection(onAdd: () -> Unit) {
    Button(onClick = onAdd) {
        Text(text = "Добавить товар")
    }
}

@Composable
fun RemoveProductSection(hasProducts: Boolean, onRemove: () -> Unit) {
    if (hasProducts) {
        Button(onClick = onRemove) {
            Text(text = "Удалить товар")
        }
    }
}

// Превью для проверки Задания 10 в Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ShoppingCartPreview() {
    ShoppingCartScreen()
}





