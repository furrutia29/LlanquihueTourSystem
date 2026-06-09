# Proyecto: Llanquihue Tour System

## Descripción
Prototipo inicial de un sistema orientado a objetos desarrollado en Java para la agencia de turismo "Llanquihue Tour". El sistema busca digitalizar la gestión de personas vinculadas a la empresa mediante el uso de clases, encapsulamiento, herencia y composición, resolviendo la actual desorganización de registros manuales.

## Autores
* Fabián Andrés Urrutia Rojas - Estudiante de Analista Programador, Duoc UC.

## Estructura de Paquetes y Clases
El proyecto está dividido en dos paquetes principales:
* `model/`: Contiene las clases del dominio.
    * `Direccion.java`: Clase que representa la dirección física (aplicación de composición).
    * `Persona.java`: Clase base general.
    * `Empleado.java`: Clase que hereda de `Persona` e incluye atributos específicos laborales.
* `app/`: Contiene el punto de entrada del programa.
    * `Main.java`: Clase principal para ejecutar e instanciar el sistema.

## Instrucciones de Compilación y Ejecución
1. Clonar el repositorio en tu máquina local.
2. Abrir el proyecto utilizando IntelliJ IDEA.
3. Asegurarse de tener configurado el JDK correctamente.
4. Navegar hasta la ruta `src/app/Main.java`.
5. Hacer clic derecho sobre el archivo `Main.java` y seleccionar **Run 'Main.main()'**.
6. Observar la salida de los objetos creados por la consola.