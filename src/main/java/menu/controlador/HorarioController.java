package menu.controlador;

import menu.dto.HorarioDTO;
import menu.modelo.User;
import menu.servicios.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/horarios")
@CrossOrigin
public class HorarioController {

    @Autowired
    private HorarioService service;

    @GetMapping("/profesor/{id}")
    public List<HorarioDTO> profesor(@PathVariable Integer id){
        return service.horarioProfesor(id);
    }

    @GetMapping("/alumno/{id}")
    public List<HorarioDTO> alumno(@PathVariable Integer id){
        return service.horarioAlumno(id);
    }
    @GetMapping("/profesores")
    public List<User> profesoresPorCicloCurso(
            @RequestParam Integer cicloId,
            @RequestParam Integer curso
    ){
        return service.profesoresPorCicloCurso(cicloId, curso);
    }
    @GetMapping("/cursos/{cicloId}")
    public List<Integer> cursosPorCiclo(@PathVariable Integer cicloId){
        return service.cursosPorCiclo(cicloId);
    }
}
