package org.expriment;

import java.util.Date;

public class Email {
	public static void main(String[] args) { 
		System.out.println(new Date().toString().replace(" ", "_").replace(":", "_") + ("@gamil.com"));
	}

}
