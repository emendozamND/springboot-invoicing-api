package com.icodeap.facturacion_prod.controller;
import com.icodeap.facturacion_prod.dto.ProductoDTO;
import com.icodeap.facturacion_prod.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController // Indica que esta clase atenderá peticiones HTTP y devolverá respuestas en formato JSON.
@RequestMapping("api/v1/productos") // Ruta base para todos los endpoints del controlador.
public class ProductoController {
    // Servicio que contiene la lógica de negocio de los productos.
    private final ProductoService productoService;
    // Constructor utilizado por Spring para inyectar el servicio.
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    // Crear un nuevo producto
    // POST /api/v1/productos
    @PostMapping
    public ResponseEntity<ProductoDTO> save(@RequestBody ProductoDTO productoDTO) {
        // Recibe un JSON desde el cliente.
        // Spring lo convierte automáticamente en un ProductoDTO.
        // El Service se encarga de guardarlo en la base de datos.
        // Devuelve HTTP 201 (Created) junto con el producto creado.
        return new ResponseEntity<>(
                productoService.save(productoDTO),
                HttpStatus.CREATED
        );
    }
    // Obtener todos los productos
    // GET /api/v1/productos
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> findAll() {
        // Obtiene la lista de productos desde el Service.
        List<ProductoDTO> productoDtos = productoService.findAll();
        // Si la lista está vacía devuelve HTTP 204 (No Content).
        if (productoDtos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        // Si existen productos devuelve HTTP 200 (OK)
        // junto con la lista de productos.
        return ResponseEntity.ok(productoDtos);
    }
    // Buscar un producto por Id
    // GET /api/v1/productos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> findById(@PathVariable Integer id) {
        // Busca el producto por Id.
        // Si existe devuelve HTTP 200 (OK) con el producto.
        // Si no existe devuelve HTTP 404 (Not Found).
        return productoService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    // Eliminar un producto por Id
    // DELETE /api/v1/productos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
        // Si el producto existe y se elimina correctamente,
        // devuelve HTTP 204 (No Content).
        if (productoService.deleteById(id)) {
            return ResponseEntity.noContent().build();
        }
        // Si el producto no existe devuelve HTTP 404 (Not Found).
        return ResponseEntity.notFound().build();
    }
    // Actualizar un producto existente
    // PUT /api/v1/productos
    @PutMapping
    public ResponseEntity<ProductoDTO> update(@RequestBody ProductoDTO productoDTO) {
        // Envía el DTO al Service para actualizar el registro.
        // Si el producto existe devuelve HTTP 200 (OK)
        // con el producto actualizado.
        // Si no existe devuelve HTTP 404 (Not Found).
        return productoService.update(productoDTO)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
