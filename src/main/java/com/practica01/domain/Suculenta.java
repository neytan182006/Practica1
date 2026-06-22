package com.practica01.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

@Data
@Entity
@Table(name = "suculenta")
public class Suculenta implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_suculenta")
    private Integer idSuculenta;

    @Column(name = "nombre_comun", nullable = false, length = 80)
    @NotBlank(message = "El nombre común no puede estar vacío.")
    @Size(max = 80, message = "El nombre común no puede tener más de 80 caracteres.")
    private String nombreComun;

    @Column(name = "nombre_cientifico", length = 120)
    @Size(max = 120, message = "El nombre científico no puede tener más de 120 caracteres.")
    private String nombreCientifico;

    @Column(name = "familia", length = 60)
    @Size(max = 60, message = "La familia no puede tener más de 60 caracteres.")
    private String familia;

    @Column(name = "color_principal", length = 40)
    @Size(max = 40, message = "El color principal no puede tener más de 40 caracteres.")
    private String colorPrincipal;

    @Column(name = "altura_cm")
    @NotNull(message = "La altura no puede estar vacía.")
    @Min(value = 0, message = "La altura debe ser un número mayor o igual a 0.")
    private Integer alturaCm;

    @Column(name = "precio_estimado", precision = 10, scale = 2)
    @NotNull(message = "El precio estimado no puede estar vacío.")
    @DecimalMin(value = "0.01", inclusive = true, message = "El precio estimado debe ser mayor a 0.")
    private BigDecimal precioEstimado;

    @Column(name = "nivel_riego", length = 20)
    @Size(max = 20, message = "El nivel de riego no puede tener más de 20 caracteres.")
    private String nivelRiego;

    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;

    private boolean activo;
}
