package th.cv.repositorios;

import th.cv.entidades.Aptitud;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para consultar y guardar aptitudes profesionales.
 */
public interface AptitudRepository extends JpaRepository<Aptitud, Long> {
}
