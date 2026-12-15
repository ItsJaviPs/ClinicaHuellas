# Clínica Huellas

Aplicación de escritorio en JavaFX para gestionar las mascotas de la Clínica Huellas y sus visitas.

Autor: Javier Peña Serrano (2º DAM)

## Requisitos

- JDK 17 o superior
- Maven (o el que trae IntelliJ)

## Cómo ejecutarla

Desde la carpeta del proyecto:

```
mvn clean javafx:run
```

En IntelliJ: abrir el proyecto como proyecto Maven y ejecutar la clase `App`, o lanzar el objetivo `javafx:run` desde la pestaña de Maven.

## Estructura

```
src/main/java/cesur/dam/huellas
   App.java              arranca la aplicación y abre las ventanas
   controllers/          un controlador por cada ventana
   models/               Mascota y Visita
   dao/                  MascotaDAO, capa de datos en memoria

src/main/resources/cesur/dam/huellas
   principal.fxml        ventana principal
   alta.fxml             ventana de alta de mascota
   ficha.fxml            ventana de ficha de mascota
   estilos.css           manual de estilo
   logo.png              logo de la clínica
```

## Datos

No hay persistencia: los datos viven en memoria mientras la aplicación está abierta. Al arrancar se cargan 6 mascotas de ejemplo de 4 especies, algunas con visitas. Los cambios se pierden al cerrar.
