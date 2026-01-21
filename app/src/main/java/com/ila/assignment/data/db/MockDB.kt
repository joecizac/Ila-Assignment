package com.ila.assignment.data.db

import com.ila.assignment.R
import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.CategoryType

class MockDB {

    val categories = listOf(
        Category(CategoryType.FRUITS, "Fruits", "Fresh and juicy", R.drawable.img_fruits),
        Category(
            CategoryType.VEGETABLES,
            "Vegetables",
            "Green and healthy",
            R.drawable.img_vegetables
        ),
        Category(CategoryType.CARS, "Cars", "Fast and furious", R.drawable.img_cars),
        Category(CategoryType.CITIES, "Cities", "Urban lifestyle", R.drawable.img_cities),
        Category(CategoryType.ANIMALS, "Animals", "Wild and free", R.drawable.img_animals)
    )

    val categoryItems = mapOf(
        CategoryType.FRUITS.name to listOf(
            CategoryItem(11, "Apple", "Red and sweet", R.drawable.ic_fruits),
            CategoryItem(12, "Banana", "Yellow and long", R.drawable.ic_fruits),
            CategoryItem(13, "Orange", "Citrus fruit", R.drawable.ic_fruits),
            CategoryItem(14, "Blueberry", "Small and blue", R.drawable.ic_fruits),
            CategoryItem(15, "Grape", "Wine maker", R.drawable.ic_fruits),
            CategoryItem(16, "Mango", "King of fruits", R.drawable.ic_fruits),
            CategoryItem(17, "Pineapple", "Tropical delight", R.drawable.ic_fruits),
            CategoryItem(18, "Strawberry", "Berry good", R.drawable.ic_fruits),
            CategoryItem(19, "Watermelon", "Summer treat", R.drawable.ic_fruits),
            CategoryItem(110, "Kiwi", "Fuzzy skin", R.drawable.ic_fruits),
            CategoryItem(111, "Peach", "Fuzzy and sweet", R.drawable.ic_fruits),
            CategoryItem(112, "Pear", "Crunchy and sweet", R.drawable.ic_fruits),
            CategoryItem(113, "Cherry", "Small and red", R.drawable.ic_fruits),
            CategoryItem(114, "Apricot", "Orange and soft", R.drawable.ic_fruits),
            CategoryItem(115, "Pomegranate", "Many red seeds", R.drawable.ic_fruits),
            CategoryItem(116, "Fig", "Sweet and chewy", R.drawable.ic_fruits),
            CategoryItem(117, "Dragonfruit", "Exotic look", R.drawable.ic_fruits),
            CategoryItem(118, "Lychee", "Sweet white flesh", R.drawable.ic_fruits),
            CategoryItem(119, "Papaya", "Orange tropical fruit", R.drawable.ic_fruits),
            CategoryItem(120, "Guava", "Green with pink inside", R.drawable.ic_fruits)
        ),
        CategoryType.VEGETABLES.name to listOf(
            CategoryItem(21, "Carrot", "Rabbit food", R.drawable.ic_vegetables),
            CategoryItem(22, "Broccoli", "Mini trees", R.drawable.ic_vegetables),
            CategoryItem(23, "Spinach", "Popeye's favorite", R.drawable.ic_vegetables),
            CategoryItem(24, "Potato", "Versatile tuber", R.drawable.ic_vegetables),
            CategoryItem(25, "Tomato", "Is it a fruit?", R.drawable.ic_vegetables),
            CategoryItem(26, "Cucumber", "Cool as a...", R.drawable.ic_vegetables),
            CategoryItem(27, "Onion", "Makes you cry", R.drawable.ic_vegetables),
            CategoryItem(28, "Garlic", "Vampire repellent", R.drawable.ic_vegetables),
            CategoryItem(29, "Pepper", "Spicy or sweet", R.drawable.ic_vegetables),
            CategoryItem(210, "Corn", "Yellow kernels", R.drawable.ic_vegetables),
            CategoryItem(211, "Eggplant", "Purple and glossy", R.drawable.ic_vegetables),
            CategoryItem(212, "Zucchini", "Green summer squash", R.drawable.ic_vegetables),
            CategoryItem(213, "Asparagus", "Green spears", R.drawable.ic_vegetables),
            CategoryItem(214, "Cauliflower", "White head", R.drawable.ic_vegetables),
            CategoryItem(215, "Cabbage", "Layered leaves", R.drawable.ic_vegetables),
            CategoryItem(216, "Kale", "Superfood green", R.drawable.ic_vegetables),
            CategoryItem(217, "Radish", "Small and peppery", R.drawable.ic_vegetables),
            CategoryItem(218, "Beetroot", "Deep purple root", R.drawable.ic_vegetables),
            CategoryItem(219, "Celery", "Crunchy stalks", R.drawable.ic_vegetables),
            CategoryItem(220, "Pea", "Small green spheres", R.drawable.ic_vegetables)
        ),
        CategoryType.CARS.name to listOf(
            CategoryItem(31, "Tesla", "Electric future", R.drawable.ic_cars),
            CategoryItem(32, "Ford", "American muscle", R.drawable.ic_cars),
            CategoryItem(33, "Ferrari", "Italian stallion", R.drawable.ic_cars),
            CategoryItem(34, "Toyota", "Reliable ride", R.drawable.ic_cars),
            CategoryItem(35, "Honda", "Civic duty", R.drawable.ic_cars),
            CategoryItem(36, "BMW", "Ultimate driving machine", R.drawable.ic_cars),
            CategoryItem(37, "Mercedes", "Luxury standard", R.drawable.ic_cars),
            CategoryItem(38, "Audi", "Four rings", R.drawable.ic_cars),
            CategoryItem(39, "Porsche", "There is no substitute", R.drawable.ic_cars),
            CategoryItem(310, "Lamborghini", "Raging bull", R.drawable.ic_cars),
            CategoryItem(311, "Volvo", "Swedish safety", R.drawable.ic_cars),
            CategoryItem(312, "Jaguar", "British elegance", R.drawable.ic_cars),
            CategoryItem(313, "Mazda", "Driving matters", R.drawable.ic_cars),
            CategoryItem(314, "Nissan", "Innovation that excites", R.drawable.ic_cars),
            CategoryItem(315, "Hyundai", "New thinking", R.drawable.ic_cars),
            CategoryItem(316, "Kia", "The power to surprise", R.drawable.ic_cars),
            CategoryItem(317, "Lexus", "Relentless pursuit", R.drawable.ic_cars),
            CategoryItem(318, "Chevrolet", "Find new roads", R.drawable.ic_cars),
            CategoryItem(319, "Jeep", "Go anywhere", R.drawable.ic_cars),
            CategoryItem(320, "Subaru", "Confidence in motion", R.drawable.ic_cars)
        ),
        CategoryType.CITIES.name to listOf(
            CategoryItem(41, "New York", "The Big Apple", R.drawable.ic_cities),
            CategoryItem(42, "London", "The Big Smoke", R.drawable.ic_cities),
            CategoryItem(43, "Tokyo", "Neon lights", R.drawable.ic_cities),
            CategoryItem(44, "Paris", "City of Love", R.drawable.ic_cities),
            CategoryItem(45, "Dubai", "Desert jewel", R.drawable.ic_cities),
            CategoryItem(46, "Singapore", "Lion City", R.drawable.ic_cities),
            CategoryItem(47, "Berlin", "Grey city", R.drawable.ic_cities),
            CategoryItem(48, "Sydney", "Harbour city", R.drawable.ic_cities),
            CategoryItem(49, "Rome", "Eternal city", R.drawable.ic_cities),
            CategoryItem(410, "Toronto", "The 6ix", R.drawable.ic_cities),
            CategoryItem(411, "Madrid", "Heart of Spain", R.drawable.ic_cities),
            CategoryItem(412, "Mumbai", "City of Dreams", R.drawable.ic_cities),
            CategoryItem(413, "Seoul", "Modern tech hub", R.drawable.ic_cities),
            CategoryItem(414, "Amsterdam", "Canal city", R.drawable.ic_cities),
            CategoryItem(415, "Vienna", "City of Music", R.drawable.ic_cities),
            CategoryItem(416, "Prague", "City of a hundred spires", R.drawable.ic_cities),
            CategoryItem(417, "Barcelona", "Gaudí's city", R.drawable.ic_cities),
            CategoryItem(418, "Istanbul", "Bridge between continents", R.drawable.ic_cities),
            CategoryItem(419, "Rio de Janeiro", "Marvelous city", R.drawable.ic_cities),
            CategoryItem(420, "Cape Town", "Mother City", R.drawable.ic_cities)
        ),
        CategoryType.ANIMALS.name to listOf(
            CategoryItem(51, "Lion", "King of the jungle", R.drawable.ic_animals),
            CategoryItem(52, "Tiger", "Striped hunter", R.drawable.ic_animals),
            CategoryItem(53, "Elephant", "Gentle giant", R.drawable.ic_animals),
            CategoryItem(54, "Giraffe", "Long neck", R.drawable.ic_animals),
            CategoryItem(55, "Zebra", "Black and white", R.drawable.ic_animals),
            CategoryItem(56, "Monkey", "Cheeky chappy", R.drawable.ic_animals),
            CategoryItem(57, "Bear", "Winter sleeper", R.drawable.ic_animals),
            CategoryItem(58, "Wolf", "Pack leader", R.drawable.ic_animals),
            CategoryItem(59, "Fox", "Cunning creature", R.drawable.ic_animals),
            CategoryItem(510, "Panda", "Bamboo eater", R.drawable.ic_animals),
            CategoryItem(511, "Penguin", "Waddling bird", R.drawable.ic_animals),
            CategoryItem(512, "Kangaroo", "Aussie jumper", R.drawable.ic_animals),
            CategoryItem(513, "Koala", "Eucalyptus eater", R.drawable.ic_animals),
            CategoryItem(514, "Dolphin", "Smart sea friend", R.drawable.ic_animals),
            CategoryItem(515, "Whale", "Ocean giant", R.drawable.ic_animals),
            CategoryItem(516, "Shark", "Apex predator", R.drawable.ic_animals),
            CategoryItem(517, "Eagle", "Sky king", R.drawable.ic_animals),
            CategoryItem(518, "Owl", "Wise night bird", R.drawable.ic_animals),
            CategoryItem(519, "Snake", "Slithering crawler", R.drawable.ic_animals),
            CategoryItem(520, "Crocodile", "Snap happy", R.drawable.ic_animals)
        )
    )
}