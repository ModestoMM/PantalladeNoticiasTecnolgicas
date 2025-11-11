package com.example.pantalladenoticiastecnolgicas.data.model

/**
 * {
 * "status": "ok",
 * "totalResults": 7283,
 * -"articles": [
 * -{
 * -"source": {
 * "id": null,
 * "name": "Electrek"
 * },
 * "author": "Reinette LeJeune",
 * "title": "Segway early Black Friday takes hundreds off EVs from $150, exclusive $1,082 savings on refurbished Anker SOLIX units, Jackery, more",
 * "description": "If you didn’t know, today is Singles’ Day, and as such, our Green Deals edition has some great opportunities to celebrate and treat yourself with, starting at Segway’s early Black Friday Sale with up to 30% discounts on several e-scooters and e-bikes starting…",
 * "url": "http://electrek.co/2025/11/11/segway-early-black-friday-exclusive-anker-solix-jackery-more/",
 * "urlToImage": "https://i0.wp.com/electrek.co/wp-content/uploads/sites/3/2025/11/Segway-e-bikes-group-FI.jpg?resize=1200%2C628&quality=82&strip=all&ssl=1",
 * "publishedAt": "2025-11-11T19:00:00Z",
 * "content": "If you didn’t know, today is Singles’ Day, and as such, our Green Deals edition has some great opportunities to celebrate and treat yourself with, starting at Segway’s early Black Friday Sale with up… [+11917 chars]"
 * },
 * ]
 * }
 * Crea un data class en Kotlin que modele la estructura de un artículo de noticia según el JSON proporcionado.
 */
data class Article(
    val source: Source,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
)

//Crea el Source data class
data class Source(
    val id: String?,
    val name: String
)