package com.editor.formatter;

public class UpperCaseStrategy implements TextFormatterStrategy {

	@Override
	public String format(String text) {
		return text.toUpperCase();
	}

}
