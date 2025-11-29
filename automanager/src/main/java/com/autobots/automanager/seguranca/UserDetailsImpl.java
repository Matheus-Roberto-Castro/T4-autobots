package com.autobots.automanager.seguranca;

import com.autobots.automanager.entidades.Usuario;
import com.autobots.automanager.modelos.Perfil;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UserDetailsImpl implements UserDetails {

    private Usuario usuario;

    public UserDetailsImpl(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> autorizacoes = new ArrayList<>();
        for (Perfil p : usuario.getPerfis()) {
            autorizacoes.add(new SimpleGrantedAuthority(p.name()));
        }
        return autorizacoes;
    }

    @Override
    public String getPassword() {
        return usuario.getCredencial().getSenha();
    }

    @Override
    public String getUsername() {
        return usuario.getCredencial().getNomeUsuario();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}