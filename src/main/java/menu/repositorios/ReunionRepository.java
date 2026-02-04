package menu.repositorios;

import menu.modelo.Reunion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReunionRepository extends JpaRepository<Reunion, Integer> {

    List<Reunion> findByProfesorId(Integer id);

    List<Reunion> findByAlumnoId(Integer id);

}
