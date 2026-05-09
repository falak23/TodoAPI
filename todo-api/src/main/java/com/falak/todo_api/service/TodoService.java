package com.falak.todo_api.service;

import com.falak.todo_api.entity.Todo;
import java.util.List;


	public interface TodoService{
		Todo createTodo(Todo todo);
		List<Todo> getAllTodos();
		Todo getTodoById(Long id);
		Todo updateTodo(Long id, Todo todo);
		void deleteTodo(Long id);
	
}
