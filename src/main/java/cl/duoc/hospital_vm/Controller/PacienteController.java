package cl.duoc.hospital_vm.Controller;


import cl.duoc.hospital_vm.DTO.PacienteDTO;
import cl.duoc.hospital_vm.Model.Paciente;
import cl.duoc.hospital_vm.Repository.PacienteRepository;
import cl.duoc.hospital_vm.Service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/v1/pacientes")
public class PacienteController {

    private PacienteService pacienteService;
    public  PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;

    }

    @PostMapping("/pacientes")
    public PacienteDTO savePaciente (@RequestBody PacienteDTO pacienteDTO) {
        return pacienteService.savePaciente(pacienteDTO);

    }
    @GetMapping ("/pacientes")
    public  List<PacienteDTO> getAllpaciente(){
        return pacienteService.getAllPacientes();
    }
@GetMapping("/pacientes/{id}")
public PacienteDTO getPacienteById(@PathVariable long id){
        return pacienteService.getPacienteById(id);
}
@DeleteMapping ("/pacientes/{id}")
    public String deletePacientes(@PathVariable long id){
        return pacienteService.deletePacientes(id)? "alumno eliminado correctamente": "error al eliminar el alumno";
}
@PutMapping ("/pacientes/{id}")
    public PacienteDTO updatePacientes (@PathVariable long id, @RequestBody PacienteDTO paciente){
        return pacienteService.updatePaciente(id,paciente);
}
}