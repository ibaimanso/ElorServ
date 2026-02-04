package menu.servicios;

import menu.modelo.Reunion;
import menu.repositorios.ReunionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReunionService {

    @Autowired
    private ReunionRepository repo;

    @Autowired
    private EmailService emailService;

    public Reunion crearCompleta(Reunion r){

        r.setEstado("pendiente");
 
        Reunion guardada = repo.save(r);

        String emailAlumno = guardada.getAlumno().getEmail();
        String emailProfesor = guardada.getProfesor().getEmail();

        emailService.enviarReunion(emailAlumno,emailProfesor,guardada);

        return guardada;
    }

    public Reunion actualizar(Reunion r){
        return repo.save(r);
    }

    public void borrar(Integer id){
        repo.deleteById(id);
    }

    public Reunion obtener(Integer id){
        return repo.findById(id).orElse(null);
    }

    public List<Reunion> porProfesor(Integer id){
        return repo.findByProfesorId(id);
    }

    public List<Reunion> porAlumno(Integer id){
        return repo.findByAlumnoId(id);
    }

    public Reunion cambiarEstado(Integer id,String estado){

        Reunion r = obtener(id);
        if(r==null) return null;

        r.setEstado(estado);
        return repo.save(r);
    }
}
