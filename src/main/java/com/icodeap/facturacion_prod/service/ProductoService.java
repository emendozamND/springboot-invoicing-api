package com.icodeap.facturacion_prod.service;
import com.icodeap.facturacion_prod.model.Producto;
import com.icodeap.facturacion_prod.dto.ProductoDTO;
import com.icodeap.facturacion_prod.repository.ProductoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service // Indica a Spring que esta clase contiene la lógica de negocio.
public class ProductoService {

    // Repositorio que se comunica con la base de datos.
    private final ProductoRepository productoRepository;

    // Objeto encargado de convertir entre DTO y Entity.
    private final ModelMapper modelMapper;

    // Constructor con Inyección de Dependencias.
    // Spring crea automáticamente estos objetos y los envía al servicio.
    public ProductoService(ProductoRepository productoRepository, ModelMapper modelMapper) {
        this.productoRepository = productoRepository;
        this.modelMapper = modelMapper;
    }

    // ==========================
    // Guardar un producto
    // ==========================
    public ProductoDTO save(ProductoDTO productoDTO) {

        // Convierte el DTO recibido desde el Controller en una Entity.
        Producto producto = modelMapper.map(productoDTO, Producto.class);

        // Guarda la Entity en la base de datos y después la convierte
        // nuevamente en DTO para devolverla al Controller.
        return modelMapper.map(
                productoRepository.save(producto),
                ProductoDTO.class
        );
    }

    // ==========================
    // Obtener todos los productos
    // ==========================
    public List<ProductoDTO> findAll() {

        // 1. Obtiene todos los registros de la base de datos.
        // 2. Convierte la lista en un Stream para procesarla.
        // 3. Convierte cada Entity (Producto) en un DTO (ProductoDTO).
        // 4. Convierte nuevamente el Stream en una List.
        return productoRepository.findAll()
                .stream()
                .map(producto ->
                        modelMapper.map(producto, ProductoDTO.class)
                )
                .toList();
    }

    // ==========================
    // Buscar un producto por Id
    // ==========================
    public Optional<ProductoDTO> findById(Integer id) {

        // Busca el producto por Id.
        // Si existe, lo convierte de Entity a DTO.
        // Si no existe, devuelve Optional.empty().
        return productoRepository.findById(id)
                .map(producto ->
                        modelMapper.map(producto, ProductoDTO.class)
                );
    }

    // ==========================
    // Eliminar un producto por Id
    // ==========================
    public boolean deleteById(Integer id) {

        // Busca el producto.
        // Si existe:
        //   - Lo elimina.
        //   - Devuelve true.
        // Si no existe:
        //   - Devuelve false.
        return productoRepository.findById(id)
                .map(producto -> {
                    productoRepository.delete(producto);
                    return true;
                })
                .orElse(false);
    }
    // ==========================
// Actualizar un producto por Id
// ==========================
    public Optional<ProductoDTO> update(ProductoDTO productoDTO){
        // Busca el producto en la base de datos.
        return productoRepository.findById(productoDTO.getId())
                // Si existe...
                .map(productoDB -> {

                    // Actualiza los campos de la entidad existente
                    productoDB.setNombre(productoDTO.getNombre());
                    productoDB.setDetalle(productoDTO.getDetalle());
                    productoDB.setPrecio(productoDTO.getPrecio());

                    // Guarda los cambios y convierte la Entity a DTO
                    return modelMapper.map(
                            productoRepository.save(productoDB),
                            ProductoDTO.class
                    );
                });
    }
}