# Check-in Aula - Version con Persistencia (CSV) - Entrega lista

Autor: Vanessa Ingold
Entrega individual: jueves 13 de noviembre de 2025 – 11:00 (GMT-3, Uruguay)

Este proyecto compila por consola y admite --gui. Implementa persistencia simple con CSV (data/inscripciones.csv).

## Como ejecutar
- Consola: java edu.cerp.checkin.App
- GUI: java edu.cerp.checkin.App --gui

Compilar apuntando a la carpeta src como classpath. Ejemplo (JDK instalado):
javac -d out $(find src -name "*.java") && java -cp out edu.cerp.checkin.App
java -cp out edu.cerp.checkin.App --gui

## Persistencia elegida y por que
Se eligio CSV porque es simple, no requiere librerias externas y puede abrirse en Excel/Google Sheets.
La clase persistencia/ArchivoManager gestiona cargarTodo(), agregar(...) y guardarTodo(...).
SesionService inicia cargando el CSV y persiste automaticamente al agregar una inscripcion, tanto en consola como en GUI.

## Estructura
src/
  edu/cerp/checkin/
    model/Inscripcion.java
    logic/SesionService.java
    persistencia/ArchivoManager.java
    persistencia/PersistenciaException.java
    console/MainConsole.java
    ui/MainWindow.java
    App.java
data/
  .gitkeep
captures/
  captura_persistencia.png
