package com.nt.sbeans;

import java.time.LocalTime;

public class wishmsg {

	private LocalTime time;

	public wishmsg() {
		super();
		IO.println("0-param con");
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}
	
	
}
