package printerapplication;

public class Printer {
	private String printerName;
	private String documentName;
	
	public Printer(String printerName, String documentName) {
		super();
		this.printerName = printerName;
		this.documentName = documentName;
		System.out.println("Printer Object Created");
	}
	
	public void init() {
		System.out.println("Printer is Ready");
	}
	
	public void destroy() {
		System.out.println("Printer Switched Off");
	}
	
	public void printDocument() {
		System.out.println("Printer Name: "+ this.printerName);
		System.out.println("Document Name: "+ this.documentName);
	}
	
	
}
