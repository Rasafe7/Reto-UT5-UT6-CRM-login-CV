package th.cv.entidades;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/**
 * Entidad JPA que representa a la persona propietaria del currículum.
 *
 * Guarda sus datos personales y las credenciales que se utilizarán para
 * iniciar sesión en la aplicación.
 */
@Entity
@Table(name = "alumnos")
public class Alumno {

    /** Identificador único del alumno, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alumno")
    private Long idAlumno;

    /** Nombre del alumno. */
    @Column(name = "nombre_alumno", nullable = false, length = 100)
    private String nombre;

    /** Apellidos del alumno. */
    @Column(name = "apellidos_alumno", nullable = false, length = 150)
    private String apellidos;

    /** Documento de identidad del alumno. */
    @Column(name = "dni_alumno", nullable = false, unique = true, length = 20)
    private String dni;

    /** Fecha de nacimiento del alumno. */
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    /** Teléfono de contacto del alumno. */
    @Column(name = "telefono", length = 20)
    private String telefono;

    /** Dirección postal del alumno. */
    @Column(name = "direccion", length = 150)
    private String direccion;

    /** Localidad de residencia del alumno. */
    @Column(name = "localidad", length = 100)
    private String localidad;

    /** Nacionalidad del alumno. */
    @Column(name = "nacionalidad", length = 60)
    private String nacionalidad;

    /** Clase a la que pertenece el alumno, por ejemplo CSI2. */
    @Column(name = "curso_alumno", length = 30)
    private String curso;

    /** Ruta de la fotografía del alumno dentro de los recursos estáticos. */
    @Column(name = "foto_alumno", length = 255)
    private String foto;

    /** Correo electrónico utilizado como nombre de usuario para el acceso. */
    @Column(name = "correo_alumno", nullable = false, unique = true, length = 100)
    private String correo;

    /** Contraseña de acceso del alumno. */
    @Column(name = "contrasenia", nullable = false, length = 255)
    private String contrasenia;

    /** Currículum asociado al alumno. */
    @OneToOne(mappedBy = "alumno", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Alumno() {
    }

    /**
     * Crea un alumno con sus datos personales y credenciales.
     *
     * @param nombre nombre del alumno
     * @param apellidos apellidos del alumno
     * @param dni documento de identidad
     * @param correo correo utilizado para iniciar sesión
     * @param contrasenia contraseña de acceso
     */
    public Alumno(String nombre, String apellidos, String dni, String correo, String contrasenia) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.correo = correo;
        this.contrasenia = contrasenia;
    }

    /** @return identificador del alumno */
    public Long getIdAlumno() {
        return idAlumno;
    }

    /** @param idAlumno identificador del alumno */
    public void setIdAlumno(Long idAlumno) {
        this.idAlumno = idAlumno;
    }

    /** @return nombre del alumno */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre del alumno */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return apellidos del alumno */
    public String getApellidos() {
        return apellidos;
    }

    /** @param apellidos apellidos del alumno */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /** @return documento de identidad */
    public String getDni() {
        return dni;
    }

    /** @param dni documento de identidad */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /** @return fecha de nacimiento del alumno */
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /** @param fechaNacimiento fecha de nacimiento del alumno */
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /** @return teléfono de contacto */
    public String getTelefono() {
        return telefono;
    }

    /** @param telefono teléfono de contacto */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /** @return dirección postal */
    public String getDireccion() {
        return direccion;
    }

    /** @param direccion dirección postal */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /** @return localidad de residencia */
    public String getLocalidad() {
        return localidad;
    }

    /** @param localidad localidad de residencia */
    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    /** @return nacionalidad */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /** @param nacionalidad nacionalidad */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /** @return clase a la que pertenece el alumno */
    public String getCurso() {
        return curso;
    }

    /** @param curso clase a la que pertenece el alumno */
    public void setCurso(String curso) {
        this.curso = curso;
    }

    /** @return ruta de la fotografía del alumno */
    public String getFoto() {
        return foto;
    }

    /** @param foto ruta de la fotografía del alumno */
    public void setFoto(String foto) {
        this.foto = foto;
    }

    /** @return correo electrónico de acceso */
    public String getCorreo() {
        return correo;
    }

    /** @param correo correo electrónico de acceso */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /** @return contraseña de acceso */
    public String getContrasenia() {
        return contrasenia;
    }

    /** @param contrasenia contraseña de acceso */
    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    /** @return currículum asociado al alumno */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum asociado al alumno */
    public void setCurriculum(Curriculum curriculum) {
        if (this.curriculum == curriculum) {
            return;
        }

        Curriculum curriculumAnterior = this.curriculum;
        this.curriculum = curriculum;

        if (curriculumAnterior != null && curriculumAnterior.getAlumno() == this) {
            curriculumAnterior.setAlumno(null);
        }
        if (curriculum != null && curriculum.getAlumno() != this) {
            curriculum.setAlumno(this);
        }
    }
}
