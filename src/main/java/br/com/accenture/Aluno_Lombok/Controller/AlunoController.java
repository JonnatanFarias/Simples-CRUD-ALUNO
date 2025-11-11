package br.com.accenture.Aluno_Lombok.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.accenture.Aluno_Lombok.Model.Aluno;
import br.com.accenture.Aluno_Lombok.Service.AlunoService;

@RestController
public class AlunoController {
	
	// Injeta automaticamente a classe AlunoService
	@Autowired
	AlunoService alunoService;

	// Cria um endpoint GET que retorna todos os alunos do banco de dados
	@GetMapping("/aluno")
	private List<Aluno> getAllAluno() {
		return alunoService.getAllAluno();
	}

	// Cria um endpoint GET que retorna os dados de um aluno específico pelo ID
	@GetMapping("/aluno/{id}")
	private Aluno getAluno(@PathVariable("id") int id) {
		return alunoService.getAlunoById(id);
	}

	// Cria um endpoint DELETE que exclui um aluno específico pelo ID
	@DeleteMapping("/aluno/{id}")
	private void deleteAluno(@PathVariable("id") int id) {
		alunoService.delete(id);
	}

	// Cria um endpoint POST que salva os dados de um aluno no banco de dados
	@PostMapping("/aluno")
	@ResponseStatus(HttpStatus.CREATED)
	private int saveAluno(@RequestBody Aluno aluno) {
		alunoService.saveOrUpdate(aluno);
		return aluno.getId();
	}
}
