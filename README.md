# Chess Application

Aplicación de ajedrez desarrollada en Java con interfaz web.

## Estructura del Proyecto

```
chess-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── chess/
│   │   │           └── app/
│   │   │               └── ChessApplication.java
│   │   └── resources/
│   │       └── static/
│   │           ├── html/
│   │           │   └── Chess.html
│   │           ├── css/
│   │           │   └── styleChess.css
│   │           ├── js/
│   │           │   └── main.js
│   │           └── images/
│   │               └── (imágenes del juego)
│   └── test/
│       └── java/
│           └── com/
│               └── chess/
│                   └── app/
├── pom.xml
├── .gitignore
└── README.md
```

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## Instalación

1. Clonar el repositorio
2. Navegar al directorio del proyecto
3. Ejecutar Maven:

```bash
mvn clean install
```

## Ejecución

Para ejecutar la aplicación:

```bash
mvn exec:java -Dexec.mainClass="com.chess.app.ChessApplication"
```

O después de compilar:

```bash
java -jar target/chess-app-1.0.0.jar
```

## Desarrollo

### Compilar el proyecto

```bash
mvn compile
```

### Ejecutar tests

```bash
mvn test
```

### Limpiar y compilar

```bash
mvn clean package
```

## Estructura de Paquetes

- `com.chess.app` - Paquete principal de la aplicación
- `src/main/resources/static` - Recursos web estáticos (HTML, CSS, JS, imágenes)

## Tecnologías

- Java 11
- Maven
- JUnit 5 (para tests)

## Autor

Chess Team

## Versión

1.0.0
