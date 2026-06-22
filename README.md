# Practica01 - CRUD de Suculentas

Aplicacion Spring Boot (Thymeleaf + Bootstrap + JPA/Hibernate + MySQL + Firebase Storage) que administra un catalogo de suculentas, segun el enunciado de la Practica Individual #1.

## Requisitos previos

- JDK 17+
- Maven
- MySQL Server + MySQL Workbench

## 1. Base de datos

Ejecutar el script `sql/practica01.sql` en MySQL Workbench (o por linea de comandos). Crea:

- La base de datos `practica`.
- La tabla `suculenta`.
- El usuario `usuario_practica` (clave `la_Clave`) con permisos sobre `practica`.
- Registros de prueba.

```
mysql -u root -p < sql/practica01.sql
```

## 2. Configuracion

La conexion, el puerto y la bitacora ya estan configurados en `src/main/resources/application.properties`:

- `spring.datasource.url=jdbc:mysql://localhost:3306/practica`
- `spring.datasource.username=usuario_practica` / `spring.datasource.password=la_Clave`
- `server.port=91`
- `logging.level.root=TRACE` y `logging.pattern.dateformat=dd HH:mm` (dia, hora, minuto)

Las imagenes se suben a Firebase Storage (carpeta `practica01/suculenta` del bucket configurado en `firebase.bucket.name`).

**Nota:** el archivo de credenciales de Firebase (`src/main/resources/firebase/*.json`) no se sube al repositorio Git (ver `.gitignore`) para no exponer la clave privada. El `.zip` de entrega para Moodle si debe incluirlo, ya que sin el la subida de imagenes no funciona.

## 3. Ejecucion

```
mvn spring-boot:run
```

La aplicacion queda disponible en `http://localhost:91/`.

- `/` : catalogo publico de suculentas activas.
- `/suculenta/listado` : administracion (crear, editar, eliminar suculentas).

## 4. Empaquetado para entrega

Comprimir el proyecto en `.zip` excluyendo la carpeta `target/`.
