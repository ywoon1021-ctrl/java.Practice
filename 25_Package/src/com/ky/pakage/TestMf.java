package com.ky.pakage;

import com.ky.accessmf.Human;

public class TestMf extends Human{

	@Override
	public void info() {
		// TODO Auto-generated method stub
		super.info(); 
		name ="aaa"; // public 다가능
		age = 25; // 하위클래스라 가능 (protected)
		//addr  패키지가 다름 (default)
		
	}
	
	
	
}
