package com.uap.cpeyfp.controller.api;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.uap.cpeyfp.controller.dto.NivelDto;
import com.uap.cpeyfp.model.entity.Nivel;
import com.uap.cpeyfp.model.service.interfaces.INivelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/nivel")
public class NivelApi {

    private final INivelService nivelService;
    private final ModelMapper modelMapper;

    /**
     * @return
     */
    @GetMapping
    public ResponseEntity<List<NivelDto>> obtenerNiveles() {
        List<Nivel> listaNivel = nivelService.findAll();
        List<NivelDto> listaNivelDto = listaNivel.stream().map(nivel -> modelMapper.map(nivel, NivelDto.class))
                .toList();

        return ResponseEntity.ok(listaNivelDto);
    }

    /**
     * @param idNivel
     * @return
     */
    @GetMapping("/{idNivel}")
    public ResponseEntity<NivelDto> buscarNivelPorIdNivel(@PathVariable Long idNivel) {
        Nivel nivel = nivelService.findById(idNivel);
        NivelDto nivelDto = modelMapper.map(nivel, NivelDto.class);

        return ResponseEntity.ok(nivelDto);
    }

    /**
     * @param nivelDto
     * @return
     */
    @PostMapping
    public ResponseEntity<NivelDto> crearNivel(@RequestBody NivelDto nivelDto) {
        Nivel nivel = modelMapper.map(nivelDto, Nivel.class);
        nivelService.save(nivel);

        return ResponseEntity.status(HttpStatus.CREATED).body(nivelDto);
    }

    /**
     * @param nivelDto
     * @return
     */
    @PutMapping("/{idNivel}")
    public ResponseEntity<NivelDto> actualizarNivel(@PathVariable Long idNivel, @RequestBody NivelDto nivelDto) {
        Nivel nivel = modelMapper.map(nivelDto, Nivel.class);
        nivelService.save(nivel);

        return ResponseEntity.ok(nivelDto);
    }

    /**
     * @param idNivel
     * @return
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarNivel(@PathVariable Long idNivel) {
        nivelService.deleteById(idNivel);

        return ResponseEntity.noContent().build();
    }

}
