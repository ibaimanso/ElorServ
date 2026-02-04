package menu.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import menu.modelo.User;
import menu.servicios.StorageService;
import menu.servicios.UserService;
import menu.repositorios.ReunionRepository;
import menu.repositorios.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
    private UserRepository userRepo;

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        User user = userService.getUserById(id);
        user.setPassword(null);
        return user;
    }
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StorageService storageService;

    @PostMapping("/{id}/upload-photo")
    public ResponseEntity<User> uploadPhoto(
            @PathVariable Integer id,
            @RequestParam("photo") MultipartFile photo
    ) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String url = storageService.save(photo);

        user.setArgazkia_url(url);
        userRepository.save(user);

        return ResponseEntity.ok(user);
        
    }
    @GetMapping("/alumnos/{id}")
    public List<User> alumnosProfesor(@PathVariable Integer id){
        return userService.getAlumnosByProfesorId(id);
    }
    @GetMapping("/profesores/curso/{curso}")
    public List<User> profesoresPorCurso(@PathVariable Integer curso){
        return userService.findProfesoresPorCurso(curso);
    }
    @GetMapping("/profesores")
    public List<User> getProfesores(){
        return userService.findProfesores();
    }

}