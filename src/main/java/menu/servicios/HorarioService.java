package menu.servicios;

import menu.dto.HorarioDTO;
import menu.modelo.User;
import menu.repositorios.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository repo;

    public List<HorarioDTO> horarioProfesor(Integer id){
        return repo.horarioProfesor(id);
    }

    public List<HorarioDTO> horarioAlumno(Integer id){
        return repo.horarioAlumno(id);
    }
    
    public List<User> profesoresPorCicloCurso(Integer cicloId, Integer curso){
        return repo.findProfesoresByCicloCurso(cicloId, curso);
    }
    public List<Integer> cursosPorCiclo(Integer cicloId){
        return repo.findCursosByCiclo(cicloId);
    }

}
