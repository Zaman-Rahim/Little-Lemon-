package com.example.littlelemon.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class MenuItemData(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val image: String,
    val category: String
)

object MenuRepository {
    private const val MENU_URL =
        "https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json"

    val defaultMenuItems = listOf(
        MenuItemData(
            id = 1,
            title = "Greek Salad",
            description = "The famous greek salad of crispy lettuce, peppers, olives, our Chicago.",
            price = "10",
            image = "https://github.com/Meta-Mobile-Developer-PC/Working-With-Data-API/blob/main/images/greekSalad.jpg?raw=true",
            category = "starters"
        ),
        MenuItemData(
            id = 2,
            title = "Lemon Dessert",
            description = "Traditional homemade Lemon Ricotta Cake.",
            price = "10",
            image = "https://github.com/Meta-Mobile-Developer-PC/Working-With-Data-API/blob/main/images/lemonDessert.jpg?raw=true",
            category = "desserts"
        ),
        MenuItemData(
            id = 3,
            title = "Grilled Fish",
            description = "Our Bruschetta is made from grilled bread that has been smeared with garlic and seasoned with salt and olive oil.",
            price = "10",
            image = "https://github.com/Meta-Mobile-Developer-PC/Working-With-Data-API/blob/main/images/grilledFish.jpg?raw=true",
            category = "mains"
        ),
        MenuItemData(
            id = 4,
            title = "Pasta",
            description = "Penne with fried aubergines, cherry tomatoes, tomato sauce, fresh chilli, garlic, basil & salted ricotta cheese.",
            price = "10",
            image = "https://github.com/Meta-Mobile-Developer-PC/Working-With-Data-API/blob/main/images/pasta.jpg?raw=true",
            category = "mains"
        ),
        MenuItemData(
            id = 5,
            title = "Bruschetta",
            description = "Oven-baked bruschetta stuffed with tomatos and herbs.",
            price = "10",
            image = "https://github.com/Meta-Mobile-Developer-PC/Working-With-Data-API/blob/main/images/bruschetta.jpg?raw=true",
            category = "starters"
        )
    )

    suspend fun fetchMenu(): List<MenuItemData> = withContext(Dispatchers.IO) {
        try {
            val connection = URL(MENU_URL).openConnection() as HttpURLConnection
            connection.connectTimeout = 5000
            connection.readTimeout = 5000
            val response = connection.inputStream.bufferedReader().use { it.readText() }
            val json = JSONObject(response)
            val menuArray = json.getJSONArray("menu")
            val items = mutableListOf<MenuItemData>()
            for (i in 0 until menuArray.length()) {
                val obj = menuArray.getJSONObject(i)
                items.add(
                    MenuItemData(
                        id = obj.getInt("id"),
                        title = obj.getString("title"),
                        description = obj.getString("description"),
                        price = obj.getString("price"),
                        image = obj.getString("image"),
                        category = obj.getString("category")
                    )
                )
            }
            if (items.isNotEmpty()) items else defaultMenuItems
        } catch (e: Exception) {
            defaultMenuItems
        }
    }
}
