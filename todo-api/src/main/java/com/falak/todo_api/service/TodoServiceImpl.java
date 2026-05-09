package com.falak.todo_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.falak.todo_api.entity.Todo;
import com.falak.todo_api.exception.ResourceNotFoundException;
import com.falak.todo_api.repository.TodoRepository;
@Service
public class TodoServiceImpl implements TodoService {
	
	private final TodoRepository todoReporsitory;
	
	public TodoServiceImpl(TodoRepository todoRepository) {
		this.todoReporsitory = todoRepository;
	}
	
	@Override
	public Todo createTodo(Todo todo) {
		return todoReporsitory.save(todo);
	}
	
	@Override
	public List<Todo> getAllTodos() {
		return todoReporsitory.findAll();
		
	}

	@Override
	public Todo getTodoById(Long id) {
		return todoReporsitory.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
	}

	@Override
	public Todo updateTodo(Long id, Todo updatedTodo) {
		Todo todo = getTodoById(id);
		todo.setTitle(updatedTodo.getTitle());
		todo.setDescription(updatedTodo.getDescription());
		todo.setCompleted(updatedTodo.isCompleted());
		
		return todoReporsitory.save(todo);
	}

	@Override
	public void deleteTodo(Long id) {
		todoReporsitory.deleteById(id);
	}
}
