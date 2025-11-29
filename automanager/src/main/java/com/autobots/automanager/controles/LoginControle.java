package com.autobots.automanager.controles;

import com.autobots.automanager.dto.CredenciaisDTO;
import com.autobots.automanager.dto.TokenDTO;
import com.autobots.automanager.seguranca.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/login")
public class LoginControle {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtil;

    @PostMapping
    public ResponseEntity<TokenDTO> autenticar(@RequestBody CredenciaisDTO credenciais) {
        try {
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(
                    credenciais.getLogin(), credenciais.getSenha());

            Authentication authentication = authenticationManager.authenticate(authRequest);

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.gerarToken(userDetails);

            TokenDTO tokenDto = new TokenDTO();
            tokenDto.setToken(token);

            return new ResponseEntity<>(tokenDto, HttpStatus.OK);

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas. Verifique login e senha.");
        }
    }
}