
# Check-in Aula

Aplicación simple para registrar asistencia con modo consola y GUI.

## Compilar
mkdir -p out
javac -d out $(find src -name "*.java")

## Ejecutar
# Modo consola
java -cp out edu.cerp.checkin.App

# Modo GUI
java -cp out edu.cerp.checkin.App --gui
