package cl.duoc.hospital_vm.Repository;


import cl.duoc.hospital_vm.Model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository



public interface PacienteRepository extends JpaRepository <Paciente, Long>{

   List<Paciente> findByApellido(String apellido);
   Paciente findByCorreo(String correo);
   List<Paciente> findByNombreAndApellido(String nombre, String apellido);
   



}


