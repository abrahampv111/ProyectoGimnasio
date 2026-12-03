-- ============================================================================
-- Proyecto Integrador: ProyectoGimnasio
-- Materia: Diseño de Bases de Datos (UADY - LIS Modalidad Virtual)
-- Equipo #3: Alejandro Abraham Palomo Vazquez, David Ramos Hernandez
-- Descripcion: Script DDL completo en Tercera Forma Normal (3FN).
--              Define 3 tablas de catalogo y 5 tablas principales con sus
--              llaves primarias (PK) y foraneas (FK).
-- ============================================================================

DROP DATABASE IF EXISTS ProyectoGimnasio;
CREATE DATABASE ProyectoGimnasio;
USE ProyectoGimnasio;

-- ----------------------------------------------------------------------------
-- Tablas de catalogo (extraidas durante la normalizacion a 3FN)
-- ----------------------------------------------------------------------------

-- Catalogo de especialidades de los instructores
CREATE TABLE ESPECIALIDAD (
    id_especialidad INT NOT NULL PRIMARY KEY,
    nombre_especialidad VARCHAR(50) NOT NULL
);

-- Catalogo de niveles de dificultad de las rutinas
CREATE TABLE NIVEL (
    id_nivel INT NOT NULL PRIMARY KEY,
    nombre_nivel VARCHAR(50) NOT NULL
);

-- Catalogo de estados operativos de las maquinas
CREATE TABLE ESTADO_MAQUINA (
    id_estado INT NOT NULL PRIMARY KEY,
    descripcion_estado VARCHAR(50) NOT NULL
);

-- ----------------------------------------------------------------------------
-- Tablas principales y relaciones
-- ----------------------------------------------------------------------------

-- Instructores del gimnasio asociados a una especialidad
CREATE TABLE INSTRUCTOR (
    id_instructor INT NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_especialidad INT NOT NULL,
    FOREIGN KEY (id_especialidad) REFERENCES ESPECIALIDAD(id_especialidad)
);

-- Rutinas de entrenamiento vinculadas a un nivel y un instructor responsable
CREATE TABLE RUTINA (
    id_rutina INT NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_nivel INT NOT NULL,
    id_instructor INT NOT NULL,
    FOREIGN KEY (id_nivel) REFERENCES NIVEL(id_nivel),
    FOREIGN KEY (id_instructor) REFERENCES INSTRUCTOR(id_instructor)
);

-- Maquinas del gimnasio vinculadas a su estado actual y al instructor a cargo
CREATE TABLE MAQUINA (
    id_maquina INT NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_estado INT NOT NULL,
    id_instructor INT NOT NULL,
    FOREIGN KEY (id_estado) REFERENCES ESTADO_MAQUINA(id_estado),
    FOREIGN KEY (id_instructor) REFERENCES INSTRUCTOR(id_instructor)
);

-- Miembros inscritos con la rutina asignada
CREATE TABLE MIEMBRO (
    id_miembro INT NOT NULL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    fecha_inscripcion DATE NOT NULL,
    id_rutina INT NOT NULL,
    FOREIGN KEY (id_rutina) REFERENCES RUTINA(id_rutina)
);

-- Historial de pagos realizados por cada miembro
CREATE TABLE PAGO (
    id_pago INT NOT NULL PRIMARY KEY,
    monto DECIMAL(10,2) NOT NULL,
    fecha_pago DATE NOT NULL,
    id_miembro INT NOT NULL,
    FOREIGN KEY (id_miembro) REFERENCES MIEMBRO(id_miembro)
);