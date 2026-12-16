
-- Ejecutar después de iniciar la aplicación una vez para que Hibernate cree las tablas.
-- Sustituir estos datos de ejemplo por los del alumno que se quiera cargar.
USE cvthy;

INSERT INTO alumnos (
    nombre_alumno,
    apellidos_alumno,
    dni_alumno,
    fecha_nacimiento,
    telefono,
    direccion,
    localidad,
    nacionalidad,
    curso_alumno,
    foto_alumno,
    correo_alumno,
    contrasenia
) VALUES (
    'Alumno',
    'De Prueba',
    '12345678A',
    '2000-01-01',
    '600000000',
    'Calle de ejemplo 1',
    'Sevilla',
    'Española',
    'CSI2',
    NULL,
    'cs26-aejemplo@colegioaltair.net',
    '1234'
);
