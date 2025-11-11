package com.uap.cpeyfp.model.entity;

import com.uap.cpeyfp.enums.Sexo;
import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Entity
@Setter
@Table(name = "persona")
public class Persona extends AuditoriaRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPersona;

    private String nombre;

    private String paterno;

    private String materno;

    private String ci;

    private String correo;

    private String telefono;

    private String direccion;

    private String digital;

    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    private String password;

    private String aux;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    private List<Tutor> listaTutor;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "persona")
    private Estudiante estudiante;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    private List<Firma> listaFirma;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    private List<Preinscripcion> listaPreinscripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion")
    private Institucion institucion;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    private List<Usuario> listaUsuario;

    public String getNombreCompleto(){
        if(this.materno == null){
            return this.getNombre()+" "+this.getPaterno();
        }

        if(this.paterno == null){
            return this.getNombre()+" "+this.getMaterno();
        }
        return this.getNombre() + " " + this.getPaterno() + " " + this.getMaterno();
    }
}
