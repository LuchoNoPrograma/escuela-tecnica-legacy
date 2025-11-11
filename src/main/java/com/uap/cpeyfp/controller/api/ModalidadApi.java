package com.uap.cpeyfp.controller.api;

import org.springframework.web.bind.annotation.RestController;
import com.uap.cpeyfp.controller.dto.ModalidadDto;
import com.uap.cpeyfp.model.entity.Modalidad;
import com.uap.cpeyfp.model.service.interfaces.IModalidadService;
import lombok.RequiredArgsConstructor;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/modalidad")
public class ModalidadApi {

    private final IModalidadService modalidadService;
    private final ModelMapper modelMapper;

    /**
     * @return
     */

    @GetMapping
    public ResponseEntity<List<ModalidadDto>> obterModalidades() {
        List<Modalidad> listaModalidad = modalidadService.findAll();
        List<ModalidadDto> listaModalidadDto = listaModalidad.stream()
                .map(modalidad -> modelMapper.map(modalidad, ModalidadDto.class)).toList();

        return ResponseEntity.ok(listaModalidadDto);

    }

    @GetMapping("/{idModalidad}")
    public ResponseEntity<ModalidadDto> buscarModalidadPorIdModalidad(@PathVariable Long idModalidad) {
        Modalidad modalidad = modalidadService.findById(idModalidad);
        ModalidadDto modalidadDto = modelMapper.map(modalidad, ModalidadDto.class);

        return ResponseEntity.ok(modalidadDto);
    }

    /**
     * @param modalidadDto
     * @return
     */
    @PostMapping
    public ResponseEntity<ModalidadDto> crearModalidad(@RequestBody ModalidadDto modalidadDto) {
        Modalidad modalidad = modelMapper.map(modalidadDto, Modalidad.class);
        modalidadService.save(modalidad);

        return ResponseEntity.status(HttpStatus.CREATED).body(modalidadDto);
    }

    /**
     * @param modalidadDto
     * @return
     */
    @PutMapping("/{idModalidad}")
    public ResponseEntity<ModalidadDto> actualizarModalidad(@PathVariable Long idModalidad,
        @RequestBody ModalidadDto modalidadDto) {
        Modalidad modalidad = modelMapper.map(modalidadDto, Modalidad.class);
        modalidadService.save(modalidad);

        return ResponseEntity.ok(modalidadDto);
    }

    /**
     * @param idModalidad
     * @return
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarModalidad(@PathVariable Long idModalidad) {
        modalidadService.deleteById(idModalidad);

        return ResponseEntity.noContent().build();
    }
}
