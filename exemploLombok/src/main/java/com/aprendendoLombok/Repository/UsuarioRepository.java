package com.aprendendoLombok.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aprendendoLombok.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}
