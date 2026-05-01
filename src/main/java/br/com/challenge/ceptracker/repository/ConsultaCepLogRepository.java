package br.com.challenge.ceptracker.repository;

import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.gateway.ConsultaCepLogGateway;
import br.com.challenge.ceptracker.mapper.ConsultaCepLogMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class ConsultaCepLogRepository implements ConsultaCepLogGateway {

    private final ConsultaCepLogJpaRepository jpaRepository;

    public ConsultaCepLogRepository(ConsultaCepLogJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public ConsultaCepLog save(ConsultaCepLog consultaCepLog) {
        return ConsultaCepLogMapper.toDomain(jpaRepository.save(ConsultaCepLogMapper.toEntity(consultaCepLog)));
    }

    @Override
    public Page<ConsultaCepLog> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable)
                .map(ConsultaCepLogMapper::toDomain);
    }

    @Override
    public Page<ConsultaCepLog> findByCep(String cep, Pageable pageable) {
        return jpaRepository.findByCep(cep, pageable)
                .map(ConsultaCepLogMapper::toDomain);
    }
}
