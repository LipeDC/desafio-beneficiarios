package com.example.beneficiarios.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record BeneficiarioRequest(String nome, String telefone, LocalDateTime dataNascimento, List<DocumentoDTO> documentos) {
}
