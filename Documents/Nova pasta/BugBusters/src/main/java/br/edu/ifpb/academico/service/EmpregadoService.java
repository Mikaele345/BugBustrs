package br.edu.ifpb.academico.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.academico.emoregadorepository.EmpregadoRepository;
import br.edu.ifpb.academico.entity.Empregado;

@Service
public class EmpregadoService {

    @Autowired
    protected EmpregadoRepository empregadoRepository;

    public Empregado save(Empregado e) {
        return empregadoRepository.save(e);
    }

    public List<Empregado> findAll() {
        return empregadoRepository.findAll();
    }

    public Empregado findById(Long id) {
        return empregadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não foi possivel encontrar empregado "));
    }

    public void deleteById(Long id) {
        if (!empregadoRepository.existsById(id)) {
            throw new RuntimeException("Não foi possivel encontrar empregado ");
        }
        empregadoRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return empregadoRepository.existsByEmail(email);
    }
}
