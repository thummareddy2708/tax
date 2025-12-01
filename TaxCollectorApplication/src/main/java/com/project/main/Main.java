package com.project.main;

import com.project.menu.Menu;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String hyphen = "-";
		System.out.println(hyphen.repeat(30));
		System.out.println("WELCOME TO TAX CALCULATION APP");
		System.out.println(hyphen.repeat(30));
		
		Login lg = new Login();
		
		lg.authenticate();
	}

}
