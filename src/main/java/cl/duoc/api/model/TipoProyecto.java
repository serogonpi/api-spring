package cl.duoc.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipos_proyecto")
@Data
@NoArgsConstructor
public class TipoProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    public TipoProyecto(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
}