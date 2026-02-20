package ec.gob.funcionjudicial.crud_funcionarios.model;

import ec.gob.funcionjudicial.crud_funcionarios.model.dto.FuncionarioDto;
import ec.gob.funcionjudicial.crud_funcionarios.model.entity.Funcionario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FuncionarioMapper {
	FuncionarioDto convert(Funcionario funcionario);
	Funcionario convert(FuncionarioDto funcionario);
}
