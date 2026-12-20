package annotationAndAutowiring;

import org.springframework.beans.factory.annotation.Autowired;

public class Robo {
	private String name;
	private String power;
	
//	@Autowired
	private Manufactured manufacture;
	
	
	
	public void setName(String name) {
		this.name = name;
	}

	public void setPower(String power) {
		this.power = power;
	}

//	@Autowired
	public void setManufacture(Manufactured manufacture) {
		this.manufacture = manufacture;
	}

	static {
		System.out.println("Robo class loaded");
	}
	
	public Robo()
	{
		System.out.println("Robo class object created");
	}
	
	@Autowired
	public void manuf(Manufactured manufacture) {
		this.manufacture = manufacture;
		
	}
	
//	@Autowired
	public Robo(Manufactured manufacture) {
		super();
		this.manufacture = manufacture;
	}

	@Override
	public String toString() {
		return "Robo [name=" + name + ", power=" + power + ", manufacture=" + manufacture + "]";
	}
	
	
}
