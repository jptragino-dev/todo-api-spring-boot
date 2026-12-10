package com.joao.todo_api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class TaskControllerTests {

	@Autowired
	private WebApplicationContext context;

	@Autowired
	private TaskRepository repository;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
		repository.deleteAll();
	}

	private Long criarTarefa(String titulo) {
		return repository.save(new Task(titulo, "descrição")).getId();
	}

	@Test
	void criaTarefaComSucesso() throws Exception {
		mockMvc.perform(post("/tasks")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"Estudar Java\", \"descricao\": \"Spring Boot\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.titulo").value("Estudar Java"))
				.andExpect(jsonPath("$.concluida").value(false));
	}

	@Test
	void recusaTarefaSemTitulo() throws Exception {
		mockMvc.perform(post("/tasks")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"  \"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.erro").value("O título da tarefa não pode ser vazio"));
	}

	@Test
	void listaTarefas() throws Exception {
		criarTarefa("Primeira");
		criarTarefa("Segunda");

		mockMvc.perform(get("/tasks"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2));
	}

	@Test
	void buscaTarefaPorId() throws Exception {
		Long id = criarTarefa("Buscar");

		mockMvc.perform(get("/tasks/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.titulo").value("Buscar"));
	}

	@Test
	void retorna404ParaTarefaInexistente() throws Exception {
		mockMvc.perform(get("/tasks/9999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.erro").value("Tarefa não encontrada com id: 9999"));
	}

	@Test
	void atualizaTarefa() throws Exception {
		Long id = criarTarefa("Antigo");

		mockMvc.perform(put("/tasks/" + id)
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"Novo\", \"descricao\": \"atualizada\", \"concluida\": true}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.titulo").value("Novo"))
				.andExpect(jsonPath("$.concluida").value(true));
	}

	@Test
	void marcaTarefaComoConcluida() throws Exception {
		Long id = criarTarefa("Concluir");

		mockMvc.perform(patch("/tasks/" + id + "/concluir"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.concluida").value(true));
	}

	@Test
	void deletaTarefa() throws Exception {
		Long id = criarTarefa("Apagar");

		mockMvc.perform(delete("/tasks/" + id))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/tasks/" + id))
				.andExpect(status().isNotFound());
	}
}
