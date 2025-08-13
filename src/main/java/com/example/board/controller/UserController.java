package com.example.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.board.Repository.UserRepository;
import com.example.board.domain.Roletype;
import com.example.board.domain.User;
import com.example.board.exception.BoardException;

@RestController

public class UserController {

		
	@Autowired
	private UserRepository userRepository;
	
	
	
	//회원 가입
	@PostMapping("/user")
	public String insertUser(@RequestBody User user) {
		user.setRole(Roletype.USER);
				
		userRepository.save(user);
		
					
		return user.getUsername()+"회원가입 성공";
		
		
	}
	
	//회원조회(회원의 id를 받아서 정보를 보여주는 기능)
	
	@GetMapping("/user/{id}")
	
	public User getUser(@PathVariable int id) {
		
		
		// select * from user where id =?
		User findUser = userRepository.findById(id).orElseThrow(() -> { 
			
			return new BoardException(id+"번 회원은 없습니다.");
			
						
			
		});
		
		
		
		
		
		return findUser;
	}
	
	// 회원정보 수정
	// 정보를 수정할 회원번호, 아이디, 비밀번호 이메일을 포함해서 요청
	// 요청받은 정보를 이용해서 update작업이 처리되도록 구현
	 
	// DB에서는 update문을 이용하면 레코드 수정가능함
	// save메서드는 insert처리해주는 메서드
	// select로 데이터를 꺼내오고
	// 꺼내온 데이터를 수정한 후 insert처리하면 수정으로 처리함
	// 즉, findByXX를 이용해서 레코드를 꺼내온 후
	// 수정을 하고 save하면 이게 곧 update
	//findbyId를 이용해서 회원번호에 해당하는 레코드를 꺼냄
	//단, 없는 회원번호를 요청하면 예외처리
	//존재하는 회원번호면 데이터 변경을 한 후 save함
		
	
	
	
	@PutMapping("/user")
	public String updateUser(@RequestBody User user) {
	
		User findUser = userRepository.findById(user.getId()).orElseThrow(() -> {
		
			return new BoardException(user.getId()+"번 회원은 없음");
				
			
		});
		
		findUser.setUsername( user.getUsername() );
		findUser.setPassword( user.getPassword() );
		findUser.setEmail( user.getEmail() );
		
		userRepository.save(findUser);
		
		return "회원정보 수정 완료";
		
		
		
	}
	
	// 삭제
	// 회원번호를 클라이언트에게 받아서 그 번호인 레코드를 삭제
	
	@DeleteMapping("/user/{id}")
	public String deleteUser(@PathVariable int id) {
		
		// 기본키를 기준으로 검색문 처리해주는 메서드 : findById
		// 기본키를 기준으로 검색해서 삭제처리해주는 메서드 : deleteById
		
		userRepository.deleteById(id);
		
		
		
		return "삭제완료";
		
		
	}
	
	// 레코드 전체 조회 => findAll 메서드 ( select * from)
	
	@GetMapping("/user/list")
	public List<User> getUserList(){
		
		List<User> users = userRepository.findAll();
		
		return users;
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
}
