package com.lorotradepirata.app.ml

object SignDictionary {
    val englishToSpanish = mapOf(
        "hello" to "Hola", "goodbye" to "Adiós", "good" to "Bueno",
        "morning" to "Mañana", "night" to "Noche", "i" to "Yo",
        "you" to "Tú", "he" to "Él", "she" to "Ella", "we" to "Nosotros",
        "my" to "Mi", "your" to "Tu", "be" to "Ser", "have" to "Tener",
        "need" to "Necesitar", "want" to "Querer", "go" to "Ir",
        "come" to "Venir", "eat" to "Comer", "drink" to "Beber",
        "work" to "Trabajar", "house" to "Casa", "school" to "Escuela",
        "hospital" to "Hospital", "store" to "Tienda", "office" to "Oficina",
        "mother" to "Madre", "father" to "Padre", "brother" to "Hermano",
        "sister" to "Hermana", "teacher" to "Maestro", "doctor" to "Doctor",
        "friend" to "Amigo", "water" to "Agua", "food" to "Comida",
        "help" to "Ayuda", "money" to "Dinero", "phone" to "Teléfono",
        "computer" to "Computadora", "medicine" to "Medicina", "yes" to "Sí",
        "no" to "No", "thank you" to "Gracias", "please" to "Por favor",
        "bad" to "Malo", "sorry" to "Lo siento", "understand" to "Entender"
    )

    fun translate(englishWord: String): String =
        englishToSpanish[englishWord.lowercase()] ?: englishWord

    val labels: List<String> = englishToSpanish.keys.toList()
}
