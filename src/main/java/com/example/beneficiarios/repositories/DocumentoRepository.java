package com.example.beneficiarios.repositories;

import com.example.beneficiarios.entities.Documento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentoRepository extends JpaRepository<Documento,Long> {
}
