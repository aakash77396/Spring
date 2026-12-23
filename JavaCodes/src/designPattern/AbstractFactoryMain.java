package designPattern;

public class AbstractFactoryMain {
	public static void main(String[] args)
	{
		Button b = new GUIFactories.WindowFactory().createButton();
		CheckBox c = new GUIFactories.WindowFactory().createCheckBox();
		
		b.display();
		c.display();
	}
}

interface Button{
	void display();
}

interface CheckBox{
	void display();
}

class WindowsButton implements Button
{
	public void display()
	{
		System.out.println("Window Button");
	}
}

class WindowCheckBox implements CheckBox
{
	public void display()
	{
		System.out.println("Window check box");
	}
}

class MacButton implements Button
{
	public void display()
	{
		System.out.println("Mac Button");
	}
}

class MacCheckBox implements CheckBox
{
	public void display()
	{
		System.out.println("Mac check box");
	}
}

interface GUIFactory
{
	Button createButton();
	CheckBox createCheckBox();
}

class GUIFactories
{
	static class WindowFactory implements GUIFactory
	{

		public Button createButton() 
		{
			return new WindowsButton();
			
		}

		public CheckBox createCheckBox() 
		{
			return new WindowCheckBox();
			
		}
		
	}
	
	static class MacFactory implements GUIFactory
	{

		public Button createButton() 
		{
			return new MacButton();
			
		}

		public CheckBox createCheckBox() 
		{
			return new MacCheckBox();
			
		}
		
	}
}