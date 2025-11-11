package com.uap.cpeyfp.model.service.interfaces;

import java.time.LocalDate;
import java.util.Date;

public interface UtilidadService {

    String fechaTexto(LocalDate fecha);    
    String fechaTexto(Date fecha);
    String fechaActualTexto();
    
}
