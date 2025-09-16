package com.example.beneficiarios.controller;

import com.example.beneficiarios.dtos.BeneficiarioRequest;
import com.example.beneficiarios.dtos.BeneficiarioResponse;
import com.example.beneficiarios.dtos.DocumentoDTO;
import com.example.beneficiarios.services.BeneficiarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beneficiarios")
public class BeneficiarioController {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioController(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
    }

    @PostMapping
    public ResponseEntity<BeneficiarioResponse> criar(@RequestBody BeneficiarioRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficiarioService.salvar(request));
    }

   @GetMapping
    public List<BeneficiarioResponse> listarTodos(){
        return beneficiarioService.listarBeneficiarios();
   }

   @GetMapping("/{id}/documentos")
    public List<DocumentoDTO> listarDocumentos(@PathVariable Long id){
        return beneficiarioService.listarDocumentos(id);
   }

   @PutMapping("/{id}")
   public ResponseEntity<BeneficiarioResponse> atualizar(@PathVariable Long id, @RequestBody BeneficiarioRequest request){
        return ResponseEntity.ok(beneficiarioService.atualizar(id,request));
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        beneficiarioService.remover(id);
        return ResponseEntity.noContent().build();
   }
}
