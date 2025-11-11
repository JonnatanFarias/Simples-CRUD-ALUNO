package br.com.accenture.Aluno_Lombok.Service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.accenture.Aluno_Lombok.Model.Aluno;
import br.com.accenture.Aluno_Lombok.Repository.AlunoRepository;

//Aqui será definido as regras de negócio
@Service
public class AlunoService {

	@Autowired
	AlunoRepository alunoRepository;

	// Obtém todos os registros de alunos
	public List<Aluno> getAllAluno() {
		List<Aluno> alunos = new ArrayList<Aluno>();
		alunoRepository.findAll().forEach(aluno -> alunos.add(aluno));
		return alunos;
	}

	// Obtém um registro específico pelo ID
	public Aluno getAlunoById(int id) {
		return alunoRepository.findById(id).get();
	}

	// Salva ou atualiza um registro de aluno
	public void saveOrUpdate(Aluno aluno) {
		alunoRepository.save(aluno);
	}

	// Exclui um registro específico pelo ID
	public void delete(int id) {
		alunoRepository.deleteById(id);
	}

}
