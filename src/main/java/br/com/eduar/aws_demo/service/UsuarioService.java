package br.com.eduar.aws_demo.service;


import br.com.eduar.aws_demo.domain.UsuarioEntity;
import br.com.eduar.aws_demo.domain.UsuarioRepository;
import br.com.eduar.aws_demo.dto.DtoUsuario;
import br.com.eduar.aws_demo.dto.UsuarioOutput;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioOutput registrarUsuario(DtoUsuario input){
        UsuarioEntity user = new UsuarioEntity();
        user.setName(input.nome());
        usuarioRepository.save(user);

        return new UsuarioOutput("Usuario registrado com sucesso!");
    }
}
