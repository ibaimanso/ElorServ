package menu.repositorios;

import menu.dto.HorarioDTO;
import menu.modelo.Horario;
import menu.modelo.User;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HorarioRepository extends JpaRepository<Horario,Integer> {
	
	
	@Query("""
		    SELECT DISTINCT h.curso
		    FROM Horario h
		    WHERE h.ciclo.id = :cicloId
		    ORDER BY h.curso
		""")
		List<Integer> findCursosByCiclo(@Param("cicloId") Integer cicloId);

	@Query("""
	        select distinct h.profesor
	        from Horario h
	        where h.ciclo.id = :cicloId
	        and h.curso = :curso
	    """)
	    List<User> findProfesoresByCicloCurso(
	        @Param("cicloId") Integer cicloId,
	        @Param("curso") Integer curso
	    );
	
	
	
	


    // profesores que imparten un curso
    @Query("""
    select distinct h.profesor
    from Horario h
    where h.curso = :curso
    """)
    List<User> findProfesoresByCurso(@Param("curso") Integer curso);
    // ================= PROFESOR =================

    @Query(value = """
    SELECT
      CASE UPPER(h.dia)
        WHEN 'LUNES' THEN 'L'
        WHEN 'MARTES' THEN 'M'
        WHEN 'MIERCOLES' THEN 'X'
        WHEN 'MIÉRCOLES' THEN 'X'
        WHEN 'JUEVES' THEN 'J'
        WHEN 'VIERNES' THEN 'V'
        ELSE h.dia
      END AS dia,
      h.hora AS hora,
      MIN(m.nombre) AS texto,
      'MODULO' AS tipo,
      NULL AS estado
    FROM horarios h
    JOIN modulos m ON m.id = h.modulo_id
    WHERE h.profe_id = :id
    GROUP BY h.dia,h.hora

    UNION ALL

    SELECT
      ELT(WEEKDAY(r.fecha)+1,'L','M','X','J','V'),
      CASE HOUR(r.fecha)
         WHEN 8 THEN 1
         WHEN 9 THEN 2
         WHEN 10 THEN 3
         WHEN 11 THEN 4
         WHEN 12 THEN 5
         WHEN 13 THEN 6
      END,
      COALESCE(r.titulo,'Reunión'),
      'REUNION',
      r.estado
    FROM reuniones r
    WHERE r.profesor_id = :id
    """, nativeQuery = true)
    List<HorarioDTO> horarioProfesor(@Param("id") Integer id);



    // ================= ALUMNO =================

    @Query(value = """
    SELECT
      CASE UPPER(h.dia)
        WHEN 'LUNES' THEN 'L'
        WHEN 'MARTES' THEN 'M'
        WHEN 'MIERCOLES' THEN 'X'
        WHEN 'MIÉRCOLES' THEN 'X'
        WHEN 'JUEVES' THEN 'J'
        WHEN 'VIERNES' THEN 'V'
        ELSE h.dia
      END AS dia,
      h.hora AS hora,
      m.nombre AS texto,
      'MODULO' AS tipo,
      NULL AS estado
    FROM horarios h
    JOIN modulos m ON m.id = h.modulo_id
    JOIN matriculaciones mat
      ON mat.ciclo_id = h.ciclo_id
     AND mat.curso = h.curso_id
    WHERE mat.alum_id = :id
      AND m.nombre NOT IN ('Tutoria','Guardia')

    UNION ALL

    SELECT
      ELT(WEEKDAY(r.fecha)+1,'L','M','X','J','V'),
      CASE HOUR(r.fecha)
         WHEN 8 THEN 1
         WHEN 9 THEN 2
         WHEN 10 THEN 3
         WHEN 11 THEN 4
         WHEN 12 THEN 5
         WHEN 13 THEN 6
      END,
      COALESCE(r.titulo,'Reunión'),
      'REUNION',
      r.estado
    FROM reuniones r
    WHERE r.alumno_id = :id
    """, nativeQuery = true)
    List<HorarioDTO> horarioAlumno(@Param("id") Integer id);
}
