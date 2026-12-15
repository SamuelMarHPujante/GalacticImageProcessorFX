# Galactic Image Processor FX — proyecto inicial

1. Descomprime el ZIP y abre la carpeta con `pom.xml` en IntelliJ como proyecto Maven.
2. Selecciona **JDK 21**. Ejecuta el objetivo Maven `javafx:run`. Desde terminal puedes usar `mvn clean javafx:run` o el wrapper incluido: `./mvnw clean javafx:run` (macOS/Linux) y `.\mvnw.cmd clean javafx:run` (PowerShell).
3. Al arrancar aparece la interfaz. **Choose folder** aún no abre el selector: los métodos del controlador contienen solo comentarios TODO. **Start processing** y **Open report** empiezan desactivados.

## Qué se entrega y qué tienes que añadir

- `galactic-view.fxml` y `galactic.css`: tabla amplia a la izquierda (modo, fichero y tiempo) y cinco barras compactas a la derecha.
- `GalacticApp.java`: arranque funcional de la ventana.
- `GalacticController.java`: campos FXML y métodos vacíos con los TODO del enunciado.
- `ResultRow.java`: record para la tabla; no sustituye al `ImageResult` del proyecto anterior.

Añade **tu propia implementación** de la práctica anterior, no el código de otro alumno. No se suministran filtros, imágenes ni solución. Si tus clases están en el paquete por defecto, muévelas a un paquete con nombre, por ejemplo `galactic.core` en `src/main/java/galactic/core`, y actualiza las declaraciones `package` e imports. El controlador `galactic.fx` no puede importar clases del paquete por defecto. Si los modos están dentro de `GalacticConsole`, extrae su lógica reutilizable en lugar de llamar a `GalacticConsole.main()` desde la ventana.

Los archivos de prueba son los de tu práctica anterior. Selecciona la carpeta que contiene las imágenes y sus metadatos. Sigue los TODO del **1 al 5** y las pruebas del enunciado.
