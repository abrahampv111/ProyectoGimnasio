# ProyectoGimnasio

Aplicacion de consola en Java conectada a MySQL mediante JDBC para administrar las tablas relacionadas `ESPECIALIDAD` e `INSTRUCTOR` de la base de datos normalizada en 3FN `ProyectoGimnasio`.

**Equipo #3**
- Alejandro Abraham Palomo Vazquez
- David Ramos Hernandez

## Estructura del proyecto

- `src/ConexionDB.java`: configuracion de la conexion JDBC a MySQL.
- `src/AppGimnasio.java`: menu CRUD (crear, consultar, actualizar y eliminar) para `ESPECIALIDAD` e `INSTRUCTOR`, incluyendo consulta `INNER JOIN`.
- `sql/proyecto_gimnasio.sql`: script DDL completo y documentado con las 8 tablas en 3FN.
- `docker-compose.yml`: configuracion para levantar el contenedor de MySQL 8.0 e inicializar el esquema.

## Requisitos

- Docker Desktop (o Docker Engine con Compose)
- Java JDK 17 o superior
- Driver JDBC de MySQL (`mysql-connector-j`, colocado en la carpeta `lib/`)

## Configuracion y ejecucion

1. **Levantar la base de datos con Docker:**
   ```bash
   docker compose up -d
   ```
   Esto crea el contenedor `mysql-gym` en el puerto `3306` y ejecuta automaticamente `sql/proyecto_gimnasio.sql` al iniciar por primera vez.

2. **Descargar el conector JDBC:**
   Coloca el archivo `mysql-connector-j-*.jar` dentro de una carpeta `lib/` en la raiz del proyecto.

3. **Compilar y ejecutar la aplicacion:**
   - **Desde VS Code:** abre `src/AppGimnasio.java` y presiona **Run**.
   - **Desde terminal (Windows PowerShell):**
     ```powershell
     mkdir bin -Force
     javac -cp "lib/*" -d bin src/*.java
     java -cp "bin;lib/*" AppGimnasio
     ```

## Operaciones implementadas

- **ESPECIALIDAD:** registrar, consultar, actualizar y eliminar (protegido contra eliminacion si existen instructores asignados).
- **INSTRUCTOR:** registrar, consultar junto con su especialidad mediante `INNER JOIN`, actualizar y eliminar.