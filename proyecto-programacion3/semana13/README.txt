PROYECTO PROGRAMACION III - SEMANA 13
Universidad Pedagogica de El Salvador
Tema: Manejo de excepciones en Java

ESTRUCTURA
semana13/
  ejemplos/   9 programas independientes
  ejercicios/ 6 programas independientes

REQUISITOS
- JDK instalado (se recomienda JDK 21, si es el solicitado en el curso).
- Cada archivo contiene su propia clase main y se ejecuta por separado.
- No compilar todos los archivos juntos en una misma carpeta de salida si luego se ejecutan clases con nombres repetidos en otras semanas.

COMPILAR Y EJECUTAR
Desde la terminal, entra a la carpeta del archivo que deseas probar.
Ejemplo para Caja.java:
  javac Caja.java
  java Caja

En VS Code, IntelliJ o NetBeans también puedes abrir el archivo y ejecutar su método main.

IMPORTANTE SOBRE LOS EJEMPLOS
Inventario.java y Pedido.java provocan intencionalmente ArithmeticException sin capturarla.
PromedioMal.java también provoca intencionalmente una excepción al procesar el grupo vacío.
Esto reproduce el comportamiento que explica la guía. No significa que el código esté incompleto.

EVIDENCIAS
Ejecuta cada archivo y toma una captura donde se vea el nombre del programa y la salida de consola.
Para los programas que se detienen por una excepción, captura también la traza.
No olvides agregar el enlace del repositorio de GitHub en la portada del documento final.
