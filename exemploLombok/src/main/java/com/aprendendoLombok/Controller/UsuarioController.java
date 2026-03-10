package com.aprendendoLombok.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendendoLombok.Entity.Usuario;
import com.aprendendoLombok.Service.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	public UsuarioController(UsuarioService produtoService) {
		this.usuarioService = produtoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarUsuarioId(@PathVariable Long id) {
		Usuario usuario = usuarioService.buscarUsuarioPorId(id);
		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Usuario>> buscarTodosUsuario() {
		List<Usuario> produtos = usuarioService.buscarTodosUsuarioes();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Usuario> salvaProduto(@RequestBody Usuario usuarioes) {
		Usuario saveUsuarioes = usuarioService.salvarUsuario(usuarioes);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveUsuarioes);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Usuario> alteraProdutos(@PathVariable Long id, @RequestBody Usuario usuario) {
		Usuario atualizaUsuario = usuarioService.atualizarUsuario(id, usuario);
		if (atualizaUsuario != null) {
			return ResponseEntity.ok(atualizaUsuario); 
		} else {
			return ResponseEntity.notFound().build(); 
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Usuario> apagaUsuario(@PathVariable Long id) {
		boolean apagaUsuario = usuarioService.apagarUsuario(id);
		if (apagaUsuario) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
		} else {
			return ResponseEntity.notFound().build(); 
		}
	}
}
