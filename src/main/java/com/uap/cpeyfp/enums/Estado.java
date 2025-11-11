package com.uap.cpeyfp.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Estado {
    ACTIVO("Referencia a que la entidad esta disponible"),
    ELIMINADO("Referencia a que la entidad ya no se encuentra disponible"),
    ADMITIDO("Referencia a que la entidad esta disponible"),
    REPROBADO("Referencia a que la entidad esta disponible"),
    APROBADO("Referencia a que la entidad esta disponible"),
    FINALIZADO("Referencia a que la entidad esta disponible"),
    VIGENTE("Referencia a que la entidad esta disponible"),
    EN_REVISION("Referencia a que la entidad ya no se encuentra disponible"),
    RECHAZADO("Referencia a que la preinscripción esta rechazado"),
    VETADO("Referencia a que la preinscripción esta rechazado");
    private final String descripcion;
}
