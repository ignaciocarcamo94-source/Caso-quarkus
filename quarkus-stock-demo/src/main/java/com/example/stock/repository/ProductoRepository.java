package com.example.stock.repository;

import com.example.stock.entity.Producto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductoRepository implements PanacheRepository<Producto> {

    /**
     * Busca un producto por su SKU.
     *
     * @param sku identificador único del producto
     * @return Optional con el producto si existe
     */
    public Optional<Producto> buscarPorSku(String sku) {
        return find("sku", sku).firstResultOptional();
    }

    /**
     * Lista productos con stock menor o igual al umbral especificado.
     *
     * @param umbral valor máximo de stock
     * @return lista de productos con stock bajo
     */
    public List<Producto> listarConStockMenorIgualA(Integer umbral) {
        return list("stock <= ?1", umbral);
    }

    /**
     * Lista productos disponibles (stock > 0).
     *
     * @return lista de productos con stock disponible
     */
    public List<Producto> listarDisponibles() {
        return list("stock > 0");
    }

    /**
     * Lista productos agotados (stock == 0).
     *
     * @return lista de productos sin stock
     */
    public List<Producto> listarAgotados() {
        return list("stock = 0");
    }
}