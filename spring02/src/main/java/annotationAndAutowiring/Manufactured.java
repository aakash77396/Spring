package annotationAndAutowiring;

public class Manufactured {
	private String companyName;
	private int year;
	
	
	
	
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public void setYear(int year) {
		this.year = year;
	}

	static {
		System.out.println("Manufacture class loaded");
	}
	
	public Manufactured()
	{
		System.out.println("Manufacture class object created");
	}

	@Override
	public String toString() {
		return "Manufactured [companyName=" + companyName + ", year=" + year + "]";
	}
	
	
}
