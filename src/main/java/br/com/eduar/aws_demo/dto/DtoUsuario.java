package br.com.eduar.aws_demo.dto;

import java.util.UUID;

public record DtoUsuario(
        UUID ID,
        String nome
) {}