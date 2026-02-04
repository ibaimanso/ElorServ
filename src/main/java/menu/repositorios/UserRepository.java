package menu.repositorios;

import menu.modelo.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	User findByUsername(String username);

	User findByEmail(String email);

	Optional<User> findById(Integer id);

	@Query("SELECT u FROM User u WHERE u.tipo.id = 3")
	List<User> findProfesores();

	@Query("""
			SELECT DISTINCT u
			FROM User u, Matriculacion m, Horario h
			WHERE u = m.alumno
			AND m.curso = h.curso
			AND m.ciclo = h.ciclo
			AND h.profesor.id = :profesorId
			""")
	List<User> alumnosProfesor(@Param("profesorId") Integer profesorId);

	@Query("""
			select distinct h.profesor
			from Horario h
			where h.curso = :curso
			""")
	List<User> findProfesoresPorCurso(@Param("curso") Integer curso);

	
	@Query("SELECT u FROM User u WHERE u.tipo.id = :tipoId")
	List<User> findByTipoId(@Param("tipoId") Integer tipoId);
	

}
