package com.uap.cpeyfp.controller.api;

import com.uap.cpeyfp.controller.dto.CategoriaDto;
import com.uap.cpeyfp.controller.dto.PersonaSimpleDto;
import com.uap.cpeyfp.model.entity.Categoria;
import com.uap.cpeyfp.model.entity.Persona;
import com.uap.cpeyfp.model.service.interfaces.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categoria")
public class CategoriaApi {
    private final ICategoriaService categoriaService;
    private final ModelMapper modelMapper;

    /**
     * @return
     */
    @GetMapping
    public ResponseEntity<List<CategoriaDto>> obtenerCategorias() {
        List<Categoria> listaCategoria = categoriaService.listaCategoria();

        List<CategoriaDto> listaCategoriaDto = listaCategoria.stream()
                .map(categoria -> modelMapper.map(categoria, CategoriaDto.class)).toList();

        return ResponseEntity.ok(listaCategoriaDto);
    }

    /**
     * @param idCategoria
     * @return
     */
    @GetMapping("/{idCategoria}")
    public ResponseEntity<CategoriaDto> buscarCategoriaPorIdCategoria(@PathVariable Long idCategoria) {
        Categoria categoria = categoriaService.findById(idCategoria);

        CategoriaDto categoriaDto = modelMapper.map(categoria, CategoriaDto.class);
        return ResponseEntity.ok(categoriaDto);
    }

    /**
     * @param categoriaDto
     * @return
     */
    @PutMapping("/{idCategoria}")
    public ResponseEntity<CategoriaDto> actualizarCategoria(@PathVariable Long idCategoria,
            @RequestBody CategoriaDto categoriaDto) {
        Categoria categoria = modelMapper.map(categoriaDto, Categoria.class);
        categoria.setIdCategoria(idCategoria);
        categoriaService.save(categoria);

        return ResponseEntity.ok(categoriaDto);
    }

    /**
     * @param categoriaDto
     * @return
     */
    @PostMapping
    public ResponseEntity<CategoriaDto> crearCategoria(@RequestBody CategoriaDto categoriaDto) {
        Categoria categoria = modelMapper.map(categoriaDto, Categoria.class);
        categoriaService.save(categoria);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaDto);
    }

    @PutMapping
    public ResponseEntity<Void> modificar(@RequestBody CategoriaDto categoriaDto) {
        Categoria categoriaEntidad = modelMapper.map(categoriaDto, Categoria.class);
        Categoria categoria = categoriaService.findById(categoriaEntidad.getIdCategoria());
        categoria.setNombre(categoriaEntidad.getNombre());
        categoriaService.save(categoria);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * @param idCategoria
     * @return
     */
    @DeleteMapping
    public ResponseEntity<Void> borrarCategoria(@PathVariable Long idCategoria) {
        categoriaService.deleteById(idCategoria);
        return ResponseEntity.noContent().build();
    }
}
