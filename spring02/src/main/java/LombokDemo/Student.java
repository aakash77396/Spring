package LombokDemo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
public class Student {
	private int studentId;
	private String studentName;
	private Address address;
}
