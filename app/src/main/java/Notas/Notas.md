Dudas

###ReComponents
#SubcomposeAsyncImage#: Es un componente Composable de la librería Coil.
Una imagen cargada de forma asíncrona significa que la app la descarga o lee en segundo plano, sin congelar la pantalla mientras esperas

Carga síncrona (bloqueante — la que debes evitar)
• La app le pide la foto al servidor y se detiene por completo hasta que termina de descargarse.
• Mientras tanto, el usuario no puede tocar botones, hacer scroll ni interactuar con nada. La pantalla parece "trabada".

Carga asíncrona (en segundo plano)
• La app inicia la descarga de la foto en un hilo separado (en segundo plano).
• La pantalla sigue funcionando con normalidad: puedes seguir navegando y viendo el resto del contenido (o un ícono temporal de "cargando").
• En cuanto la imagen termina de descargarse, aparece automáticamente en su lugar.


#TrainerAvatar
val iniciales = nombre
Toma el texto original recibido en el parámetro nombre (ej. "  Ash   Ketchum  ").

.split("\\s+".toRegex())
Corta el texto en una lista de palabras usando una expresión regular (\s+) que detecta uno o más espacios seguidos (así no importa si el usuario puso dos espacios entre su nombre y apellido).Resultado parcial: ["Ash", "Ketchum"]

.filter { it.isNotEmpty() }
Filtra y descarta cualquier elemento vacío de la lista por seguridad (por ejemplo, si el usuario solo escribió espacios).Resultado parcial: ["Ash", "Ketchum"]

.take(2)
Toma como máximo las primeras 2 palabras de la lista, para que si alguien tiene 4 nombres ("Ash Ketchum de Pueblo Paleta"), el avatar no se desborde con 5 letras.Resultado parcial: ["Ash", "Ketchum"]

.joinToString("") { it.first().uppercase() }
De cada una de esas palabras toma su primera letra (it.first()), la convierte a mayúscula (.uppercase()) y las pega todas juntas sin separador ("").Resultado parcial: "AK"

.ifEmpty { "?" }
Si después de todo el proceso la cadena quedó vacía (porque el nombre venía en blanco ""), devuelve "?" como respaldo para que el círculo nunca se vea vacío.


imeAction configura el botón principal de acción en el teclado en pantalla (como "Siguiente", "Buscar", "Enviar" o "Listo") e indica qué acción espera el usuario al pulsarlo