package com.uap.cpeyfp.model.entity;

import com.uap.cpeyfp.model.entity.auditoria.AuditoriaRevision;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
@Entity
@Table(name = "noticia")
public class Noticia extends AuditoriaRevision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNoticia;

    private String titulo;
    private String imagen;
    @Column(name = "resumen", columnDefinition = "TEXT")
    private String resumen;
    private String enlace;
    private Date fecha;
}
