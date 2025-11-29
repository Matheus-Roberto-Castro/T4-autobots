package com.autobots.automanager.conversores;

import com.autobots.automanager.dto.UsuarioDTO;
import com.autobots.automanager.entidades.*;
import com.autobots.automanager.repositorios.*;
import com.autobots.automanager.modelos.Perfil;
import com.autobots.automanager.enumeracoes.PerfilUsuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UsuarioConversor {

    @Autowired private RepositorioVeiculo repositorioVeiculo;
    @Autowired private RepositorioVenda repositorioVenda;
    @Autowired private RepositorioMercadoria repositorioMercadoria;

    public UsuarioDTO converterParaDto(Usuario entidade) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entidade.getId());
        dto.setNome(entidade.getNome());
        dto.setNomeSocial(entidade.getNomeSocial());
        dto.setEndereco(entidade.getEndereco());

        dto.setTelefones(new HashSet<>(entidade.getTelefones() != null ? entidade.getTelefones() : Collections.emptySet()));
        dto.setEmails(new HashSet<>(entidade.getEmails() != null ? entidade.getEmails() : Collections.emptySet()));
        dto.setDocumentos(new HashSet<>(entidade.getDocumentos() != null ? entidade.getDocumentos() : Collections.emptySet()));

        Set<Credencial> credenciais = entidade.getCredencial() != null
                ? Collections.singleton(entidade.getCredencial())
                : Collections.emptySet();
        dto.setCredenciais(new HashSet<>(credenciais));

        Set<PerfilUsuario> perfisDto = entidade.getPerfis().stream()
                .map(perfil -> PerfilUsuario.valueOf(perfil.name()))
                .collect(Collectors.toSet());
        dto.setPerfis(perfisDto);

        dto.setVeiculosIds(entidade.getVeiculos() != null ?
                entidade.getVeiculos().stream().map(Veiculo::getId).collect(Collectors.toList()) :
                Collections.emptyList());

        dto.setVendasIds(entidade.getVendas() != null ?
                entidade.getVendas().stream().map(Venda::getId).collect(Collectors.toList()) :
                Collections.emptyList());

        dto.setMercadoriasFornecidasIds(entidade.getMercadorias() != null ?
                entidade.getMercadorias().stream().map(Mercadoria::getId).collect(Collectors.toList()) :
                Collections.emptyList());

        return dto;
    }

    public Usuario converterParaEntidade(UsuarioDTO dto) {
        Usuario entidade = new Usuario();

        entidade.setNome(dto.getNome());
        entidade.setNomeSocial(dto.getNomeSocial());
        entidade.setEndereco(dto.getEndereco());
        entidade.setTelefones(dto.getTelefones());
        entidade.setEmails(dto.getEmails());
        entidade.setDocumentos(dto.getDocumentos());

        Set<Credencial> credenciaisDto = dto.getCredenciais();
        if (credenciaisDto != null && !credenciaisDto.isEmpty()) {
            entidade.setCredencial(credenciaisDto.iterator().next());
        } else {
            entidade.setCredencial(null);
        }

        Set<Perfil> perfisEntidade = dto.getPerfis().stream()
                .map(perfilUsuario -> Perfil.valueOf(perfilUsuario.name()))
                .collect(Collectors.toSet());
        entidade.setPerfis(perfisEntidade);

        return entidade;
    }
}