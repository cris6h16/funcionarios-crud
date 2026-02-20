package ec.gob.funcionjudicial.crud_funcionarios.repository;

import ec.gob.funcionjudicial.crud_funcionarios.model.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

	Optional<Funcionario> findByIdentificacion(String identificacion);

	Optional<Funcionario> findByEmail(String email);
}