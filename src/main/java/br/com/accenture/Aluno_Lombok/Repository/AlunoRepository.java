package br.com.accenture.Aluno_Lombok.Repository;

import org.springframework.data.repository.CrudRepository;
import br.com.accenture.Aluno_Lombok.Model.Aluno;

public interface AlunoRepository extends CrudRepository<Aluno, Integer>{

}
