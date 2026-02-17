package com.example.practicevii.service;

import com.example.practicevii.dto.ProductoDTO;

import java.util.List;

public interface IProductoService {

    ProductoDTO save(ProductoDTO dto);

    ProductoDTO update(Long id, ProductoDTO dto);

    void delete(Long id);

    ProductoDTO findById(Long id);

    List<ProductoDTO> findAll();
}
