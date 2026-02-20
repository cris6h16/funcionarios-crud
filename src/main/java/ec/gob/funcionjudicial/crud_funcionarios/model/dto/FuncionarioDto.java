package ec.gob.funcionjudicial.crud_funcionarios.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FuncionarioDto {
	private Long id;
	private String identificacion;
	private String nombres;
	private String apellidos;
	private String email;
	private String telefono;
	private String cargo;
	private Boolean activo = true;
	private LocalDateTime fechaCreacion;
	private LocalDateTime fechaActualizacion;
}
