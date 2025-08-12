package com.solidprinciples.isp.good;

public class MultiPurposeMachine implements Printer, Scanner, Copier {

	@Override
	public void print(Document doc) {
		System.out.println("Printing document...");
	}

	@Override
	public void scan(Document doc) {
		System.out.println("Scaning document...");
	}

	@Override
	public void copy(Document doc) {
		System.out.println("Coping document...");
	}

}
