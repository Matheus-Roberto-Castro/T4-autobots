package com.autobots.automanager.servicos;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.modelos.Perfil;
import com.autobots.automanager.repositorios.RepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServico {

    @Autowired
    private RepositorioUsuario repositorioUsuario;

    @Transactional
    public Usuario salvar(Usuario usuario) {
        return repositorioUsuario.save(usuario);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return repositorioUsuario.findById(id);
    }

    public List<Usuario> buscarTodos() {
        return repositorioUsuario.findAll();
    }

    @Transactional
    public Usuario atualizar(Long id, Usuario dadosUsuario) {
        return repositorioUsuario.findById(id).map(usuarioExistente -> {

            usuarioExistente.setNome(dadosUsuario.getNome());
            usuarioExistente.setNomeSocial(dadosUsuario.getNomeSocial());
            usuarioExistente.setPerfis(dadosUsuario.getPerfis());
            return repositorioUsuario.save(usuarioExistente);
        }).orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
    }

    public void deletar(Long id) {
        if (!repositorioUsuario.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado com ID: " + id);
        }
        repositorioUsuario.deleteById(id);
    }

    public boolean isCliente(Long idUsuario) {
        return repositorioUsuario.findById(idUsuario)
                .map(usuario -> usuario.getPerfis().contains(Perfil.ROLE_CLIENTE))
                .orElse(false);
    }

    public boolean isProprioUsuario(Long idUsuario, Long idUsuarioLogado) {
        return idUsuario.equals(idUsuarioLogado);
    }
}