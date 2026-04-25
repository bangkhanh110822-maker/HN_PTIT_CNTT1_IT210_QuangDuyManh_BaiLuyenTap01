package com.example.bai01_ss15.controller;

import com.example.bai01_ss15.model.Todo;
import com.example.bai01_ss15.repository.TodoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public String showTodos(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        model.addAttribute("todo", new Todo());
        return "todos";
    }

    @GetMapping("/")
    public String showTodosWithSlash(Model model) {
        return showTodos(model);
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        return showTodos(model);
    }

    @PostMapping
    public String createTodo(@Valid @ModelAttribute("todo") Todo todo,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todos";
        }

        if (todo.getStatus() == null || todo.getStatus().isBlank()) {
            todo.setStatus("TODO");
        }
        if (todo.getPriority() == null || todo.getPriority().isBlank()) {
            todo.setPriority("MEDIUM");
        }

        todoRepository.save(todo);
        return "redirect:/todos";
    }
}

