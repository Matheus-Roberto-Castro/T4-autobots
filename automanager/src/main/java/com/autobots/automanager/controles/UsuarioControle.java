package com.autobots.automanager.controles;

import java.util.List;
import java.util.stream.Collectors;

import com.autobots.automanager.conversores.UsuarioConversor;
import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.servicos.UsuarioServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.repositorios.RepositorioUsuario;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/usuarios")
public class UsuarioControle {

    @Autowired private UsuarioServico servicoUsuario;
    @Autowired private UsuarioConversor conversor;

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    @PostMapping
    public ResponseEntity<UsuarioDTO> salvarUsuario(@RequestBody UsuarioDTO dto) {
        Usuario entidade = conversor.converterParaEntidade(dto);
        Usuario novoUsuario = servicoUsuario.salvar(entidade);
        UsuarioDTO novoDto = conversor.converterParaDto(novoUsuario);
        novoDto.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(novoDto.getId())).withSelfRel());
        return new ResponseEntity<>(novoDto, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE') or (#id == principal.id) or (hasRole('ROLE_VENDEDOR') and @usuarioServico.isCliente(#id))")
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscarUsuarioPorId(@PathVariable Long id) {
        return servicoUsuario.buscarPorId(id)
                .map(entidade -> {
                    UsuarioDTO dto = conversor.converterParaDto(entidade);
                    dto.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(id)).withSelfRel());
                    dto.add(linkTo(methodOn(UsuarioControle.class).buscarTodosUsuarios()).withRel("usuarios"));
                    return new ResponseEntity<>(dto, HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // LER Todos: Admin/Gerente
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    @GetMapping
    public ResponseEntity<CollectionModel<UsuarioDTO>> buscarTodosUsuarios() {
        List<Usuario> entidades = servicoUsuario.buscarTodos();
        List<UsuarioDTO> dtosComLinks = entidades.stream()
                .map(conversor::converterParaDto)
                .map(dto -> {
                    dto.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(dto.getId())).withSelfRel());
                    return dto;
                })
                .collect(Collectors.toList());
        CollectionModel<UsuarioDTO> collectionModel = CollectionModel.of(dtosComLinks);
        collectionModel.add(linkTo(methodOn(UsuarioControle.class).buscarTodosUsuarios()).withSelfRel());
        return new ResponseEntity<>(collectionModel, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE') or (hasRole('ROLE_VENDEDOR') and @usuarioServico.isCliente(#id))")
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> atualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        try {
            Usuario entidade = conversor.converterParaEntidade(dto);
            Usuario usuarioAtualizado = servicoUsuario.atualizar(id, entidade);
            UsuarioDTO dtoAtualizado = conversor.converterParaDto(usuarioAtualizado);
            dtoAtualizado.add(linkTo(methodOn(UsuarioControle.class).buscarUsuarioPorId(dtoAtualizado.getId())).withSelfRel());
            return new ResponseEntity<>(dtoAtualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE') or (hasRole('ROLE_VENDEDOR') and @usuarioServico.isCliente(#id))")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        try {
            servicoUsuario.deletar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}