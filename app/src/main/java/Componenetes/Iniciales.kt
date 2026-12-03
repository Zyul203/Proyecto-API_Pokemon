package Componenetes

fun obtenerIniciales(nombre: String): String {
    return nombre
        .trim() // 1. Quita espacios extra al inicio y al final
        .split("\\s+".toRegex()) // 2. Separa por uno o más espacios
        .filter { it.isNotEmpty() } // 3. Evita elementos vacíos si el texto está en blanco
        .take(2) // 4. Toma máximo las primeras 2 palabras (ej. "Ash Ketchum" -> "AK")
        .map { it.first().uppercaseChar() } // 5. Extrae la primera letra en mayúscula
        .joinToString("") // 6. Une las letras en un solo String
        .ifEmpty { "?" }
}