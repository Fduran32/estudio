package cl.duoc.hospital_vm.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@Table(name = "paciente")
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Paciente {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (unique = true, length = 13, nullable = false)
    private String run;
    @Column (name="nombre",nullable = false,length = 100)
    private String nombre;
    @Column (name="apellido",nullable = false,length = 100)
    private String apellido;
    @Column (nullable = false)
    private Date fechaNacimiento;
    @Column (name = "correo",nullable = false, length = 100)
    private String correo;


}
