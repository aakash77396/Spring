package com.nit.day27;

public class Launcher {

	private String launchArea;
	private boolean launchSignal;
	private int launchingCountdown;
	
	static {
		 System.out.println("Launcher class loaded!");
	}
	public Launcher() {
		super();
		System.out.println("Launcher class object created");
	}
	
	public Launcher(String launchArea, boolean launchSignal, int launchingCountdown) {
		super();
		this.launchArea = launchArea;
		this.launchSignal = launchSignal;
		this.launchingCountdown = launchingCountdown;
	}
	
	public int countDown() {
		  if(this.validation())
			  return this.launchingCountdown;
		  else
			   return 0;
	}
	
	public boolean validation() {
		  boolean result=false;
		 if((!this.launchArea.isBlank() && this.launchArea!=null)
				  && (this.launchSignal==true)
		&& ( this.launchingCountdown>0 && this.launchingCountdown<=10))  
			  result=true;
		 return result;
	}
	
	
	public String getLaunchArea() {
		return launchArea;
	}
	public void setLaunchArea(String launchArea) {
		this.launchArea = launchArea;
	}
	public boolean isLaunchSignal() {
		return launchSignal;
	}
	public void setLaunchSignal(boolean launchSignal) {
		this.launchSignal = launchSignal;
	}
	public int getLaunchingCountdown() {
		return launchingCountdown;
	}
	public void setLaunchingCountdown(int launchingCountdown) {
		this.launchingCountdown = launchingCountdown;
	}
	@Override
	public String toString() {
		return "Launcher [launchArea=" + launchArea + ", launchSignal=" + launchSignal + ", launchingCountdown="
				+ launchingCountdown + "]";
	}
	
	
	
	

}
