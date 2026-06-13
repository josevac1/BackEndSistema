package com.example.mediacloudbackend.repository;

import com.example.mediacloudbackend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}