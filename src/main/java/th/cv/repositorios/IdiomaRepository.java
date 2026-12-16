package th.cv.repositorios;

import th.cv.entidades.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para consultar y guardar idiomas.
 */
public interface IdiomaRepository extends JpaRepository<Idioma, Long> {
}
