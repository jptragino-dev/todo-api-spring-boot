package com.joao.todo_api;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<Map<String, Object>> tratarNaoEncontrada(TaskNotFoundException ex) {
		return resposta(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> tratarValidacao(MethodArgumentNotValidException ex) {
		String mensagem = ex.getBindingResult().getFieldErrors().stream()
				.map(erro -> erro.getDefaultMessage())
				.findFirst()
				.orElse("Dados inválidos");
		return resposta(HttpStatus.BAD_REQUEST, mensagem);
	}

	private ResponseEntity<Map<String, Object>> resposta(HttpStatus status, String mensagem) {
		Map<String, Object> corpo = new LinkedHashMap<>();
		corpo.put("timestamp", LocalDateTime.now().toString());
		corpo.put("status", status.value());
		corpo.put("erro", mensagem);
		return ResponseEntity.status(status).body(corpo);
	}
}
