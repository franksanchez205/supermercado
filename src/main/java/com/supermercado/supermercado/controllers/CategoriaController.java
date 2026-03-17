package com.supermercado.supermercado.controllers;

import java.util.List;
import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpHeaders;

import com.supermercado.supermercado.dtos.CategoriaDTO;
import com.supermercado.supermercado.dtos.ProductoDTO;
import com.supermercado.supermercado.services.CategoriaServices;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaServices categoriaServices;

    @GetMapping
    public List<CategoriaDTO> getAllCategorias() {
        return categoriaServices.getAllCategorias();
    }

    @GetMapping("/{categoriaUuId}")
    public CategoriaDTO getCategorias(@PathVariable String categoriaUuId) {
        return categoriaServices.getCategorias(categoriaUuId);
    }

    @PostMapping()
    public ResponseEntity<CategoriaDTO> createCategoria(@RequestBody CategoriaDTO categoriaDTO) {

        CategoriaDTO categoriaDTO1 = categoriaServices.saveCategoria(categoriaDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{categoriaUuId}")
                .buildAndExpand(categoriaDTO1.getUuid())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, uri.toString())
                .body(categoriaDTO1);
    }

    @PutMapping
    public CategoriaDTO updateCategoria(@RequestBody CategoriaDTO categoriaDTO) {
        return categoriaServices.updateCategoria(categoriaDTO);
    }

    @DeleteMapping("/{categoriaUuId}")
    public CategoriaDTO deleteCategoria(@PathVariable String categoriaUuId) {
        return categoriaServices.deleteCategoria(categoriaUuId);
    }

    @GetMapping("/{categoriaUuId}/productos")
    public List<ProductoDTO> getProductos(@PathVariable String categoriaUuId) {
        return categoriaServices.getProductos(categoriaUuId);
    }

}
