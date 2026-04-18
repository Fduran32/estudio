package cl.duoc.hospital_vm.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class PacienteDTO {

    private Long id;
    private String run;
    private String nombre;
    private String apellido;
    private Date fechaNacimiento;
    private String correo;
}
