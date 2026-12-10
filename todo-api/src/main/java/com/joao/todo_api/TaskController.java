package com.joao.todo_api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Task criar(@Valid @RequestBody Task task) {
		return taskService.criar(task);
	}

	@GetMapping
	public List<Task> listarTodas() {
		return taskService.listarTodas();
	}

	@GetMapping("/{id}")
	public Task buscarPorId(@PathVariable Long id) {
		return taskService.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Task atualizar(@PathVariable Long id, @Valid @RequestBody Task task) {
		return taskService.atualizar(id, task);
	}

	@PatchMapping("/{id}/concluir")
	public Task concluir(@PathVariable Long id) {
		return taskService.marcarComoConcluida(id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deletar(@PathVariable Long id) {
		taskService.deletar(id);
	}
}
