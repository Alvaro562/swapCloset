package es.safareyes.safareyes.modelos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "valoracion")
@Getter
@Setter
@NoArgsConstructor
public class Valoracion {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud")
    private Solicitud solicitud;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_valoracion")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_autor")
    private Perfil autor;

    @ManyToOne
    @JoinColumn(name = "id_valorado")
    private Perfil valorado;

    @Column(name = "puntuacion")
    private Integer puntuacion;

    @Column(name = "comentario", columnDefinition = "text")
    private String comentario;

    @Column(name = "fecha")
    private LocalDateTime fecha;
    public Valoracion(Integer id, Perfil autor, Perfil valorado, Integer puntuacion, String comentario, LocalDateTime fecha) {
        this.id = id;
        this.autor = autor;
        this.valorado = valorado;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
    }
}
