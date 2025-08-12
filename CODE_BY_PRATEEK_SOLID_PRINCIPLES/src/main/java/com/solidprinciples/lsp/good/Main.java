package com.solidprinciples.lsp.good;

public class Main {
	
	public static void readAnyFile(ReadableFile file) {
		file.read();
	}

	public static void main(String ...args) {
		
		ReadableFile readableFile = new ReadableFile();	
		readableFile.read();
		
		WritableFile writableFile = new WritableFile();
		writableFile.write();
		writableFile.read();
		
		readAnyFile(readableFile);
		readAnyFile(writableFile);
	}
}
