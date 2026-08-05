package kr.or.oti.todo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import kr.or.oti.todo.dto.TodoDTO;

public enum TodoService {
	INSTANCE;
	
	public void register(TodoDTO todoDTO) {
		System.out.println("DEBUG..." + todoDTO);
	}
	
	public List<TodoDTO> getList(){
		List<TodoDTO> list = new ArrayList<TodoDTO>();
		
		for (int i=0;i<10;i++) {
			TodoDTO todoDTO = new TodoDTO();
			todoDTO.setTid((long) i);
			todoDTO.setTitle("할일 제목" + i);
			todoDTO.setDueDate(LocalDate.now());
			
			list add();
			
		}
		return list;
	}
}
