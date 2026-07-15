package com.example.stock.service;

import com.example.stock.entity.Producto;
import com.example.stock.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

/**
 * Servicio de aplicación para la gestión de productos.
 * Utiliza inyección de dependencias de constructor y proporciona métodos
 * para acceder a la información de productos desde la base de datos.
 */
@ApplicationScoped
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Constructor con inyección de dependencias.
     *
     * @param productoRepository repositorio de productos
     */
    @Inject
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Obtiene la lista de todos los productos.
     *
     * @return lista de todos los productos
     */
    public List<Producto> listarProductos() {
        return productoRepository.listAll();
    }

    /**
     * Busca un producto por su SKU.
     *
     * @param sku identificador único del producto
     * @return Optional con el producto si existe
     */
    public Optional<Producto> buscarPorSku(String sku) {
        return productoRepository.buscarPorSku(sku);
    }

    /**
     * Obtiene la lista de productos con stock bajo.
     *
     * @param umbral valor máximo de stock
     * @return lista de productos con stock menor o igual al umbral
     */
    public List<Producto> listarStockBajo(Integer umbral) {
        return productoRepository.listarConStockMenorIgualA(umbral);
    }

    /**
     * Obtiene la lista de productos disponibles (stock > 0).
     *
     * @return lista de productos con stock disponible
     */
    public List<Producto> listarDisponibles() {
        return productoRepository.listarDisponibles();
    }

    /**
     * Obtiene la lista de productos agotados (stock == 0).
     *
     * @return lista de productos sin stock
     */
    public List<Producto> listarAgotados() {
        return productoRepository.listarAgotados();
    }
}

