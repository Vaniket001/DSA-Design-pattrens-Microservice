package com.editor.formatter;

public class LowerCaseStrategy implements TextFormatterStrategy {

	@Override
	public String format(String text) {
		return text.toLowerCase();
	}

}
