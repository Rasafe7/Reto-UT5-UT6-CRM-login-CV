package th.cv.repositorios;

import th.cv.entidades.Formacion;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para consultar y guardar formaciones académicas.
 */
public interface FormacionRepository extends JpaRepository<Formacion, Long> {
}
