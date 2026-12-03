package com.nit.streamPrograms;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadAndWriteStream{
	public static void main(String[] args) throws IOException {

		FileOutputStream fo = new FileOutputStream("C:\\This PC\\NareshIT\\CoreJava\\Something\\abc.txt");
		String s = "Abhijeet";
		byte[] b = s.getBytes();
		fo.write(b);
		fo.flush();
		fo.close();

		FileInputStream fi = new FileInputStream("C:\\This PC\\NareshIT\\CoreJava\\Something\\abc.txt");
		int ch;
		while ((ch = fi.read()) != -1) {
			System.out.println((char) ch);
		}
		fi.close();


	}

}
