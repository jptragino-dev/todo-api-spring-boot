package com.joao.todo_api;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	public List<Task> listarTodas() {
		return taskRepository.findAll();
	}

	public Task buscarPorId(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException(id));
	}

	public Task criar(Task task) {
		task.setId(null);
		return taskRepository.save(task);
	}

	public Task atualizar(Long id, Task dadosAtualizados) {
		Task task = buscarPorId(id);
		task.setTitulo(dadosAtualizados.getTitulo());
		task.setDescricao(dadosAtualizados.getDescricao());
		task.setConcluida(dadosAtualizados.isConcluida());
		return taskRepository.save(task);
	}

	public Task marcarComoConcluida(Long id) {
		Task task = buscarPorId(id);
		task.setConcluida(true);
		return taskRepository.save(task);
	}

	public void deletar(Long id) {
		Task task = buscarPorId(id);
		taskRepository.delete(task);
	}
}
