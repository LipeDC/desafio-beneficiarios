package com.example.beneficiarios.mapper;

import com.example.beneficiarios.dtos.BeneficiarioRequest;
import com.example.beneficiarios.dtos.BeneficiarioResponse;
import com.example.beneficiarios.dtos.DocumentoDTO;
import com.example.beneficiarios.entities.Beneficiario;
import com.example.beneficiarios.entities.Documento;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiarioMapper {

    public Beneficiario toEntity(BeneficiarioRequest request){
        Beneficiario beneficiario = new Beneficiario();
        beneficiario.setNome(request.nome());
        beneficiario.setTelefone(request.telefone());
        beneficiario.setDataNascimento(request.dataNascimento());

        List<Documento> documentos = request.documentos().stream().map(d -> {
            Documento doc = new Documento();
            doc.setTipoDocumento(d.tipoDocumento());
            doc.setDescricao(d.descricao());
            doc.setBeneficiario(beneficiario);
            return doc;

        }).toList();
        beneficiario.setDocumentos(documentos);
        return beneficiario;
    }

    public BeneficiarioResponse toResponse(Beneficiario beneficiario){
        List<DocumentoDTO> documentos = beneficiario.getDocumentos().stream().map(documento -> new DocumentoDTO(documento.getTipoDocumento(), documento.getDescricao())).toList();
        return new BeneficiarioResponse(beneficiario.getId(), beneficiario.getNome(), beneficiario.getTelefone(), beneficiario.getDataNascimento(), documentos);
    }
}
