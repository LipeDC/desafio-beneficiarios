package com.example.beneficiarios.services;

import com.example.beneficiarios.dtos.BeneficiarioRequest;
import com.example.beneficiarios.dtos.BeneficiarioResponse;
import com.example.beneficiarios.dtos.DocumentoDTO;
import com.example.beneficiarios.entities.Beneficiario;
import com.example.beneficiarios.entities.Documento;
import com.example.beneficiarios.mapper.BeneficiarioMapper;
import com.example.beneficiarios.repositories.BeneficiarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiarioService {

    private final BeneficiarioMapper beneficiarioMapper;
    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioService(BeneficiarioMapper beneficiarioMapper,
                               BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioMapper = beneficiarioMapper;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    public BeneficiarioResponse salvar (BeneficiarioRequest request){
        Beneficiario beneficiario = beneficiarioMapper.toEntity(request);
        return beneficiarioMapper.toResponse(beneficiarioRepository.save(beneficiario));
    }

    public List<BeneficiarioResponse> listarBeneficiarios(){
        return beneficiarioRepository.findAll().stream().map(beneficiarioMapper::toResponse).toList();
    }

    public List<DocumentoDTO> listarDocumentos(Long id){
        Beneficiario beneficiario = beneficiarioRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Beneficiário não encontrado"));
        return beneficiario.getDocumentos().stream().map(documento -> new DocumentoDTO(documento.getTipoDocumento(), documento.getDescricao())).toList();
    }

    public void remover(Long id){
        if (!beneficiarioRepository.existsById(id)){
            throw new EntityNotFoundException("Id do beneficiário não encontrado");
        }
        beneficiarioRepository.deleteById(id);
    }

    public BeneficiarioResponse atualizar(Long id, BeneficiarioRequest request){
        Beneficiario beneficiario = beneficiarioRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Beneficiário não encontrado"));
        beneficiario.setNome(request.nome());
        beneficiario.setDataNascimento(request.dataNascimento());
        beneficiario.getDocumentos().clear();

        for (DocumentoDTO doc : request.documentos()){
            Documento d = new Documento();
            d.setTipoDocumento(doc.tipoDocumento());
            d.setDescricao(doc.descricao());
            d.setBeneficiario(beneficiario);
            beneficiario.getDocumentos().add(d);
        }

        return beneficiarioMapper.toResponse(beneficiarioRepository.save(beneficiario));

    }



}
