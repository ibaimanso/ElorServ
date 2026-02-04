package menu.controlador;

import menu.modelo.Reunion;
import menu.modelo.User;
import menu.repositorios.UserRepository;
import menu.servicios.EmailService;
import menu.servicios.ReunionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/reuniones")
@CrossOrigin
public class ReunionController {

    @Autowired
    private ReunionService service;
    @Autowired
    private EmailService emailService;
    @PostMapping("/crear")
    public Reunion crear(@RequestBody Reunion r){
        return service.crearCompleta(r);
    }

    @PutMapping("/{id}/estado/{estado}")
    public Reunion cambiarEstado(@PathVariable Integer id,@PathVariable String estado){
        return service.cambiarEstado(id,estado);
    }

    @GetMapping("/{id}")
    public Reunion obtener(@PathVariable Integer id){
        return service.obtener(id);
    }

    @GetMapping("/profesor/{id}")
    public List<Reunion> porProfesor(@PathVariable Integer id){
        return service.porProfesor(id);
    }

    @GetMapping("/alumno/{id}")
    public List<Reunion> porAlumno(@PathVariable Integer id){
        return service.porAlumno(id);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Integer id){
        service.borrar(id);
    }
    
    @PostMapping("/enviarCorreo")
    public String enviarCorreo(@RequestBody Map<String, String> payload) {
        String emailAlumno = payload.get("emailAlumno");
        String emailProfesor = payload.get("emailProfesor");
        String cuerpoAlumno = payload.get("cuerpoAlumno");
        String cuerpoProfesor = payload.get("cuerpoProfesor");
        String asunto = payload.get("asunto");

        emailService.enviarCorreo(emailAlumno, emailProfesor, cuerpoAlumno, cuerpoProfesor, asunto);

        return "Correo enviado";
    }
}
