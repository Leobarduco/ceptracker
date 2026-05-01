package br.com.challenge.ceptracker.repository;

import br.com.challenge.ceptracker.entity.ConsultaCepLogEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConsultaCepLogJpaRepository extends JpaRepository<ConsultaCepLogEntity, UUID> {

    Page<ConsultaCepLogEntity> findByCep(String cep, Pageable pageable);
}
