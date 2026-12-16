package cl.duoc.tienda.ms_clinica.controller;

import cl.duoc.tienda.ms_clinica.model.Producto;
import cl.duoc.tienda.ms_clinica.repository.CategoriaRepository;
import cl.duoc.tienda.ms_clinica.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Catálogo de servicios veterinarios, medicamentos y vacunas")
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @GetMapping
    public ResponseEntity<List<Producto>> listar(
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String q) {

        if (categoriaId != null) {
            return ResponseEntity.ok(productoRepository.findByCategoriaId(categoriaId));
        }
        if (q != null && !q.isBlank()) {
            return ResponseEntity.ok(productoRepository.findByNombreContainingIgnoreCase(q.trim()));
        }
        return ResponseEntity.ok(productoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "El nombre del producto es obligatorio"));
        }
        if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Debe indicar una categoría válida"));
        }
        var categoria = categoriaRepository.findById(producto.getCategoria().getId());
        if (categoria.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "La categoría indicada no existe"));
        }

        producto.setNombre(producto.getNombre().trim());
        producto.setCategoria(categoria.get());
        return ResponseEntity.status(HttpStatus.CREATED).body(productoRepository.save(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Producto datos) {
        return productoRepository.findById(id)
                .map(p -> {
                    if (datos.getNombre() != null && !datos.getNombre().isBlank()) {
                        p.setNombre(datos.getNombre().trim());
                    }
                    p.setDescripcion(datos.getDescripcion());
                    p.setPrecio(datos.getPrecio());
                    p.setStock(datos.getStock());

                    if (datos.getCategoria() != null && datos.getCategoria().getId() != null) {
                        categoriaRepository.findById(datos.getCategoria().getId())
                                .ifPresent(p::setCategoria);
                    }
                    return ResponseEntity.ok(productoRepository.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        try {
            productoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "No se puede eliminar el producto porque figura en boletas emitidas"));
        }
    }
}