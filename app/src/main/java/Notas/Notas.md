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