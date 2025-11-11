package com.uap.cpeyfp.controller.dto;

import com.uap.cpeyfp.annotations.GenerarTypescript;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.uap.cpeyfp.model.entity.Noticia}
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@GenerarTypescript
public class NoticiaDto implements Serializable {
    private Long idNoticia;
    private String titulo;
    private String imagen;
    private String resumen;
    private String enlace;
    private Date fecha;
    private String fechaText;
}