package br.com.eduar.aws_demo.controller;

import br.com.eduar.aws_demo.domain.UsuarioEntity;
import br.com.eduar.aws_demo.domain.UsuarioRepository;
import br.com.eduar.aws_demo.dto.DtoUsuario;
import br.com.eduar.aws_demo.dto.UsuarioOutput;
import br.com.eduar.aws_demo.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/helloworld")
public class AwsController {

    private UsuarioService usuarioService;

    public AwsController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String AwsController() {
        return "hello world";
    }

    @PostMapping
    public ResponseEntity<UsuarioOutput> AwsController(@RequestBody DtoUsuario input) {
        UsuarioOutput output = usuarioService.registrarUsuario(input);
        return ResponseEntity.ok(output);
    }

}
