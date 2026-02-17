package com.example.practicevii.service;

import com.example.practicevii.dto.UsuarioDTO;

import java.util.List;

public interface IUsuarioService {

    UsuarioDTO save(UsuarioDTO dto);

    UsuarioDTO update(Long id, UsuarioDTO dto);

    void delete(Long id);

    UsuarioDTO findById(Long id);

    List<UsuarioDTO> findAll();
}
