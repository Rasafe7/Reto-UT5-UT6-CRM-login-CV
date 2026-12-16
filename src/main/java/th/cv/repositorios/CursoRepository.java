package th.cv.repositorios;

import th.cv.entidades.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para consultar y guardar cursos y certificados.
 */
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
