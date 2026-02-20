package ec.gob.funcionjudicial.crud_funcionarios.controller;

import ec.gob.funcionjudicial.crud_funcionarios.model.dto.FuncionarioDto;
import ec.gob.funcionjudicial.crud_funcionarios.service.FuncionarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

	private final FuncionarioService funcionarioService;

	@GetMapping
	public List<FuncionarioDto> getAll() {
		return funcionarioService.findAll();
	}

	@GetMapping("/{id}")
	public FuncionarioDto getById(@PathVariable Long id) {
		return funcionarioService.findById(id);
	}

	@PostMapping
	public FuncionarioDto create(@RequestBody FuncionarioDto funcionario) {
		return funcionarioService.create(funcionario);
	}

	@PutMapping("/{id}")
	public FuncionarioDto update(@PathVariable Long id,
			@RequestBody FuncionarioDto funcionario) {
		return funcionarioService.update(id, funcionario);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		funcionarioService.delete(id);
	}
}