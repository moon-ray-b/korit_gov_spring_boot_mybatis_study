package com.korit.mybatis_study.service;

import com.korit.mybatis_study.dto.AddTodoReqDto;
import com.korit.mybatis_study.dto.ApiRespDto;
import com.korit.mybatis_study.dto.EditTodoReqDto;
import com.korit.mybatis_study.entity.Board;
import com.korit.mybatis_study.entity.Todo;
import com.korit.mybatis_study.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }
    public ApiRespDto addTodo(AddTodoReqDto addTodoReqDto){
        Optional<Todo> foundTodo = todoRepository.findTodoByTitle(addTodoReqDto.getTitle());
        if(foundTodo.isPresent()) {
            return new ApiRespDto<>("failed", "제목이 중복되었다 다시 해라", null);
        }
        Optional<Todo> todo = todoRepository.addTodo(addTodoReqDto.toEntity());
        if (todo.isEmpty()){
            return new ApiRespDto<>("failed", "추가하는데 문제가 발생 했다 이것아", null);

        }
        return new ApiRespDto<>("success","추가 했다 싸가지", todo .get());
    }
    public ApiRespDto<?> getTodoList(){
        return new ApiRespDto<>("success", "완료했다 새끼야 ", todoRepository.getTodoList());

    }
    public ApiRespDto<?> getTodoByTodoId(Integer todoId){
        Optional<Todo> foundTodo = todoRepository.getTodoByTodoId(todoId);
        if(foundTodo.isEmpty()){
            return new ApiRespDto<>("failed", "존재 안한다고 몇번을 말하냐 새꺄",null);
        }
        return new ApiRespDto<>("success","해줬다 처 봐라",foundTodo.get());
    }
    public ApiRespDto<?> editTodo(EditTodoReqDto editTodoReqDto){
        Optional<Todo> foundTodo = todoRepository.getTodoByTodoId(editTodoReqDto.getTodoId());
        if (foundTodo.isEmpty()){
            return new ApiRespDto<>("failed", "해당 개시물 없다고 몇번 처 말하냐",null);

        }
        int result = todoRepository.editTodo(editTodoReqDto.toEntity());
        if (result != 1){
            return new ApiRespDto<>("failed", "마 게시물 수정하는데 문제가 처 생겼다 다시 봐라", null);
        }
        return new ApiRespDto<>("success", "게시물 성공했다 축하한다", null);
    }
    public ApiRespDto<?> removeTodo(Integer todoId){
        Optional<Todo> foundTodo = todoRepository.getTodoByTodoId(todoId);
        if (foundTodo.isEmpty()){
            return new ApiRespDto<>("failed", "게시물을 삭제하는데 문제 생김", null);
        }
        return new ApiRespDto<>("success", "게시물 삭제 됨", null);
    }
    
}
