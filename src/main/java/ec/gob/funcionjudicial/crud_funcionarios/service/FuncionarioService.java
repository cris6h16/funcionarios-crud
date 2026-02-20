package ec.gob.funcionjudicial.crud_funcionarios.service;

import ec.gob.funcionjudicial.crud_funcionarios.model.FuncionarioMapper;
import ec.gob.funcionjudicial.crud_funcionarios.model.dto.FuncionarioDto;
import ec.gob.funcionjudicial.crud_funcionarios.model.entity.Funcionario;
import ec.gob.funcionjudicial.crud_funcionarios.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FuncionarioService {

	private final FuncionarioRepository repository;
	private final FuncionarioMapper funcionarioMapper;

	public List<FuncionarioDto> findAll() {
		return repository.findAll().stream().map(funcionarioMapper::convert).toList();
	}

	public FuncionarioDto findById(Long id) {
		return repository.findById(id)
				.map(funcionarioMapper::convert)
				.orElseThrow(() -> new RuntimeException("Funcionario no encontrado"));
	}

	public FuncionarioDto create(FuncionarioDto funcionario) {
		funcionario.setId(null);
		return funcionarioMapper.convert(repository.save(funcionarioMapper.convert(funcionario)));
	}

	public FuncionarioDto update(Long id, FuncionarioDto data) {
		Funcionario existing = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Funcionario no encontrado"));

		existing.setIdentificacion(data.getIdentificacion());
		existing.setNombres(data.getNombres());
		existing.setApellidos(data.getApellidos());
		existing.setEmail(data.getEmail());
		existing.setTelefono(data.getTelefono());
		existing.setCargo(data.getCargo());
		existing.setActivo(data.getActivo());

		return funcionarioMapper.convert(repository.save(existing));
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}