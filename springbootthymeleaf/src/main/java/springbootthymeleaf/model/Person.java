package springbootthymeleaf.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data //getter setter
@NoArgsConstructor //기본 생성자
@AllArgsConstructor 
@ToString //to string maker
public class Person implements Serializable {
	
	//Lombok은 컴파일 전에 움직여야해서 jar 파일 후 cmd로 설치해줘야 한다.
	
	public static final long serialVersionUID = 523832528523532L;
	
	private String name;
	private int age;

}
