package csv.empolyee.data.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="EMPOLYEEDATA_INFO")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmpolyeeData {
	
	@Id
	@Column(name="EMPOLYEEDATA_ID")
	private int id;
	
	@Column(name="NAME")
	private String name;
	
	@Column(name="EMAIL")
	private String email;
	
	
	@Column(name="DEPT")
	private String dept;
	
	@Column(name="SALARY")
	private double salary;
	
	@Column(name="CONTACT")
    private String contactno;

}
