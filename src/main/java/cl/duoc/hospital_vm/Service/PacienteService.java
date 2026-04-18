package cl.duoc.hospital_vm.Service;


import cl.duoc.hospital_vm.DTO.PacienteDTO;
import cl.duoc.hospital_vm.Model.Paciente;
import cl.duoc.hospital_vm.Repository.PacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.IllegalFormatCodePointException;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class PacienteService {
    private final PacienteRepository pacienteRepository;
    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteDTO savePaciente(PacienteDTO pacienteDTO) {

        Paciente entity = Paciente.builder()
                .run(pacienteDTO.getRun())
                .nombre(pacienteDTO.getNombre())
                .apellido(pacienteDTO.getApellido())
                .fechaNacimiento(pacienteDTO.getFechaNacimiento())
                .correo(pacienteDTO.getCorreo())
                .build();

        Paciente saved = pacienteRepository.save(entity);
        PacienteDTO response = new PacienteDTO();

        response.setId(saved.getId());
        response.setRun(saved.getRun());
        response.setNombre(saved.getNombre());
        response.setApellido(saved.getApellido());
        response.setFechaNacimiento(saved.getFechaNacimiento());
        response.setCorreo(saved.getCorreo());
        return response;
    }
    public List<PacienteDTO> getAllPacientes() {
        List<Paciente> pacientesList = pacienteRepository.findAll();
        return pacientesList.stream().map(paciente -> PacienteDTO.builder()
                .id (paciente.getId())
                .run(paciente.getRun())
                .nombre(paciente.getNombre())
                .apellido(paciente.getApellido())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .correo(paciente.getCorreo())
                .build()).collect(Collectors.toList());
    }
    public PacienteDTO getPacienteById(Long id) {
        Paciente paciente =  pacienteRepository.findById(id).orElseThrow(()-> new RuntimeException("Paciente no encontrado"));
        return PacienteDTO.builder()
                .id (paciente.getId())
                .run(paciente.getRun())
                .nombre(paciente.getNombre())
                .apellido(paciente.getApellido())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .correo(paciente.getCorreo())
                .build();

    }

    public boolean deletePacientes(long id) {
        if (pacienteRepository.existsById(id)){
            pacienteRepository.deleteById(id);
            return true;
        }
            return false;

    }

    public PacienteDTO updatePaciente(Long id, PacienteDTO pacienteDTO) {
        Paciente paciente = pacienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        paciente.setRun(pacienteDTO.getRun());
        paciente.setNombre(pacienteDTO.getNombre());
        paciente.setApellido(pacienteDTO.getApellido());
        paciente.setFechaNacimiento(pacienteDTO.getFechaNacimiento());
        paciente.setCorreo(pacienteDTO.getCorreo());

        Paciente updated = pacienteRepository.save(paciente);

        return PacienteDTO.builder()
                .id(updated.getId())
                .run(updated.getRun())
                .nombre(updated.getNombre())
                .apellido(updated.getApellido())
                .fechaNacimiento(updated.getFechaNacimiento())
                .correo(updated.getCorreo())
                .build();

}
}
