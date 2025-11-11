package com.uap.cpeyfp.controller.api;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uap.cpeyfp.controller.dto.CategoriaDto;
import com.uap.cpeyfp.controller.dto.TurnoDto;
import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.entity.Turno;
import com.uap.cpeyfp.model.service.interfaces.TurnoService;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/turno")
public class ApiTurno {

    private final ModelMapper modelMapper;
    private final TurnoService turnoService;

    /**
     * @return
     */
    @GetMapping
    public ResponseEntity<List<TurnoDto>> obtenerTurnos() {
        List<Turno> listaTurnos = turnoService.findAll();

        List<TurnoDto> listaTurnosDto = listaTurnos.stream()
                .map(turno -> modelMapper.map(turno, TurnoDto.class)).toList();

        return ResponseEntity.ok(listaTurnosDto);
    }
    
}
