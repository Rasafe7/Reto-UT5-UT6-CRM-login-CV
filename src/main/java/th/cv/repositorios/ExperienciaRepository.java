package th.cv.repositorios;

import th.cv.entidades.Experiencia;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para consultar y guardar experiencias laborales.
 */
public interface ExperienciaRepository extends JpaRepository<Experiencia, Long> {
}
