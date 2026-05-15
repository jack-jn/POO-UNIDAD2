package pe.edu.upeu.model;

import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import pe.edu.upeu.enums.EstadoPago;
@NoArgsConstructor
@Getter
@Setter
@ToString
@AllArgsConstructor
@MappedEntity(value = "Predio")
public class Predio {
    @Id
    @MappedProperty("claveCatastral")
    @NotBlank(message = "El campo Catastral es obligatorio")
    @Size(min = 10, max = 20, message = "La clave catastral debe tener entre 10 a 20 caracteres incluyendo letras")
    private String claveCatastral;
    @MappedProperty("propietario")
    private String propietario;
    @MappedProperty("direccion")
    private String direccion;
    @MappedProperty("montoAdeudado")
    private double montoAdeudado;
    @MappedProperty("aniosDeuda")
    private int aniosDeuda;
    @MappedProperty("estadoPago")
    private EstadoPago estadoPago;
}
