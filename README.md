# Library API

API REST para gestión de librería construida con Spring Boot 3.5.7 y Java 21.

## 🚀 Características

- **CRUD de libros**: Gestión completa de libros
- **Búsqueda avanzada**: Por nombre, autor o ISBN
- **Sistema de compra**: Gestión de stock automática
- **Paginación**: Soporte para grandes volúmenes de datos
- **Manejo de errores**: Respuestas HTTP apropiadas (404, 400, etc.)
- **Base de datos H2**: En memoria para desarrollo rápido

## 📋 Requisitos

### Para ejecución local:
- Java 21
- Maven 3.6+

### Para ejecución con Docker:
- Docker 20.10+
- Docker Compose 2.0+ (opcional)

## 🔧 Instalación y Ejecución

### Opción 1: Ejecución Local con Maven

```bash
# Clonar el repositorio (si aplica)
git clone <repository-url>
cd library-api

# Compilar el proyecto
./mvnw clean install

# Ejecutar la aplicación
./mvnw spring-boot:run
```

### Opción 2: Ejecución con Docker

```bash
# Construir y ejecutar con Docker Compose
docker-compose up --build

# O ejecutar en segundo plano
docker-compose up -d --build

# Ver logs
docker-compose logs -f

# Detener la aplicación
docker-compose down
```

### Opción 3: Docker sin Compose

```bash
# Construir la imagen
docker build -t library-api:latest .

# Ejecutar el contenedor
docker run -d -p 8000:8000 --name library-api library-api:latest

# Ver logs
docker logs -f library-api

# Detener y eliminar el contenedor
docker stop library-api
docker rm library-api
```

### Opción 4: Usando Makefile (Recomendado)

```bash
# Ver todos los comandos disponibles
make help

# Ejecutar localmente
make run

# Ejecutar con Docker
make docker

# Ejecutar con Docker Compose
make docker-compose

# Ver logs
make logs

# Verificar salud de la API
make health
```

La API estará disponible en: `http://localhost:8000`

## 📚 Endpoints

### Root & Health

#### GET `/`
Mensaje de bienvenida y información de la API.

**Respuesta:**
```json
{
  "message": "Welcome to Library API",
  "version": "1.0.0",
  "description": "API REST para gestión de librería",
  "endpoints": {
    "health": "/health",
    "books": "/books",
    "search": "/books/search"
  }
}
```

#### GET `/health`
Verificar el estado de la API.

**Respuesta:**
```json
{
  "status": "UP",
  "message": "Library API is running"
}
```

### Books

#### GET `/books`
Obtener todos los libros con paginación.

**Parámetros de consulta:**
- `skip` (opcional, default: 0): Número de registros a omitir
- `limit` (opcional, default: 100): Número máximo de registros a devolver

**Ejemplo:**
```
GET http://localhost:8000/books?skip=0&limit=10
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "name": "Harry Potter and the Philosopher's Stone",
    "author": "J.K. Rowling",
    "isbn": "9780439708180",
    "stock": 15,
    "price": 19.99
  }
]
```

#### GET `/books/{id}`
Obtener un libro específico por ID.

**Ejemplo:**
```
GET http://localhost:8000/books/1
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "name": "Harry Potter and the Philosopher's Stone",
  "author": "J.K. Rowling",
  "isbn": "9780439708180",
  "stock": 15,
  "price": 19.99
}
```

**Respuesta (404 Not Found):**
```json
{
  "timestamp": "2025-10-27T02:25:15",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 99999",
  "path": "/books/99999"
}
```

#### GET `/books/search`
Buscar libros por nombre, autor o ISBN.

**Parámetros de consulta:**
- `name` (opcional): Búsqueda parcial por nombre (case-insensitive)
- `author` (opcional): Búsqueda parcial por autor (case-insensitive)
- `isbn` (opcional): Búsqueda exacta por ISBN

**Ejemplos:**
```
GET http://localhost:8000/books/search?name=Harry Potter
GET http://localhost:8000/books/search?author=Rowling
GET http://localhost:8000/books/search?isbn=9780439708180
GET http://localhost:8000/books/search?name=Harry&author=Rowling
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "name": "Harry Potter and the Philosopher's Stone",
    "author": "J.K. Rowling",
    "isbn": "9780439708180",
    "stock": 15,
    "price": 19.99
  }
]
```

#### POST `/books/{id}/buy`
Comprar un libro (disminuye el stock en 1).

**Ejemplo:**
```
POST http://localhost:8000/books/1/buy
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "name": "Harry Potter and the Philosopher's Stone",
  "author": "J.K. Rowling",
  "isbn": "9780439708180",
  "stock": 14,
  "price": 19.99
}
```

**Respuesta (400 Bad Request - Sin stock):**
```json
{
  "timestamp": "2025-10-27T02:25:15",
  "status": 400,
  "error": "Bad Request",
  "message": "Book with id 13 is out of stock",
  "path": "/books/13/buy"
}
```

**Respuesta (404 Not Found):**
```json
{
  "timestamp": "2025-10-27T02:25:15",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 99999",
  "path": "/books/99999/buy"
}
```

## 🗄️ Base de Datos

La API utiliza H2 Database en memoria. Los datos se inicializan automáticamente al iniciar la aplicación con libros de ejemplo.

### Acceso a la consola H2

- URL: `http://localhost:8000/h2-console`
- JDBC URL: `jdbc:h2:mem:librarydb`
- Username: `sa`
- Password: (vacío)

## 📦 Libros de Ejemplo

La aplicación se inicializa con los siguientes libros:

1. Harry Potter and the Philosopher's Stone - J.K. Rowling
2. Harry Potter and the Chamber of Secrets - J.K. Rowling
3. Harry Potter and the Prisoner of Azkaban - J.K. Rowling
4. The Fellowship of the Ring - J.R.R. Tolkien
5. The Two Towers - J.R.R. Tolkien
6. The Return of the King - J.R.R. Tolkien
7. 1984 - George Orwell
8. To Kill a Mockingbird - Harper Lee
9. The Great Gatsby - F. Scott Fitzgerald
10. Pride and Prejudice - Jane Austen
11. The Hunger Games - Suzanne Collins
12. The Da Vinci Code - Dan Brown
13. Out of Stock Book - Test Author (stock: 0, para probar errores)

## 🧪 Pruebas con Postman

Puedes importar la colección de Postman incluida en el proyecto para probar todos los endpoints.

### Variables de entorno sugeridas:
- `base_url`: `http://localhost:8000`
- `book_id`: `1`

## 🏗️ Estructura del Proyecto

```
library-api/
├── src/main/java/com/github/typicalmoods/library_api/
│   ├── config/
│   │   └── DataInitializer.java          # Inicialización de datos
│   ├── controller/
│   │   ├── BookController.java           # Endpoints de libros
│   │   ├── RootController.java           # Endpoints raíz y health
│   │   └── GlobalExceptionHandler.java   # Manejo global de errores
│   ├── dto/
│   │   ├── BookResponse.java             # DTO de respuesta de libro
│   │   ├── ErrorResponse.java            # DTO de respuesta de error
│   │   └── MessageResponse.java          # DTO de mensajes
│   ├── exception/
│   │   ├── BookNotFoundException.java    # Excepción libro no encontrado
│   │   └── OutOfStockException.java      # Excepción sin stock
│   ├── model/
│   │   └── Book.java                     # Entidad Book
│   ├── repository/
│   │   └── BookRepository.java           # Repositorio JPA
│   ├── service/
│   │   └── BookService.java              # Lógica de negocio
│   └── LibraryApiApplication.java        # Clase principal
├── src/main/resources/
│   └── application.yml                   # Configuración de la aplicación
├── Dockerfile                            # Configuración de Docker
├── docker-compose.yml                    # Orquestación de contenedores
├── .dockerignore                         # Archivos excluidos del build
├── Makefile                              # Comandos útiles automatizados
├── pom.xml                               # Dependencias Maven
├── requirements.txt                      # Documentación de dependencias
├── API_EXAMPLES.md                       # Ejemplos de uso de la API
└── README.md                             # Este archivo
```

## 🛠️ Tecnologías

- **Spring Boot 3.5.7**: Framework principal
- **Spring Data JPA**: Persistencia de datos
- **H2 Database**: Base de datos en memoria
- **Maven**: Gestión de dependencias
- **Java 21**: Lenguaje de programación
- **Docker**: Containerización

## 🐳 Docker

### Características del Dockerfile

- **Multi-stage build**: Optimiza el tamaño de la imagen final
- **Alpine Linux**: Imagen base ligera
- **Non-root user**: Ejecución segura del contenedor
- **Health check**: Monitoreo automático del estado de la aplicación
- **Optimización de capas**: Cacheo eficiente de dependencias Maven

### Características del docker-compose.yml

- **Auto-restart**: Reinicio automático en caso de fallo
- **Health checks**: Verificación periódica del estado
- **Network isolation**: Red dedicada para la aplicación
- **Resource limits**: Control de memoria JVM
- **Port mapping**: Exposición del puerto 8000

### Comandos útiles de Docker

```bash
# Ver contenedores en ejecución
docker ps

# Ver logs en tiempo real
docker-compose logs -f library-api

# Reiniciar el servicio
docker-compose restart

# Reconstruir sin caché
docker-compose build --no-cache

# Limpiar recursos
docker-compose down -v
docker system prune -a
```

## 📝 Notas

- La base de datos se reinicia cada vez que se detiene la aplicación (configuración `ddl-auto: create-drop`)
- El puerto por defecto es 8000 (configurable en `application.yml`)
- Los logs SQL están habilitados para desarrollo

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor, abre un issue o pull request.

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.
