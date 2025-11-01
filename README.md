## Se deockerizó el proyecto como se indicó en el documento de guía de acuerdo a lo solicitado.
backend Spring Boot 3.5, Java 21, autenticación JWT, base de datos H2 en memoria

---
### Descomprimir el proyecto
### Compilar el JAR con Maven

1.- Abrir una nueva terminal en la raíz, se ejecuta.
```
mvn clean package -DskipTests
```
2.- Contruir la imagen de Docker.
```
docker build -t consumopokeapi:latest .
```

3.- Ejecutar o levantar el contenedor.
```
docker run -p 8080:8080 consumopokeapi:latest
```

---
Por ultimo queda probar los Endpoints en Postman