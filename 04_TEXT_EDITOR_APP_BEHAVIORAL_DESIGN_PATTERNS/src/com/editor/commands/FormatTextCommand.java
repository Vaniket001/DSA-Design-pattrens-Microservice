package com.editor.commands;

import com.editor.actors.TextEditor;
import com.editor.formatter.TextFormatterStrategy;

public class FormatTextCommand implements TextEditorCommand {
	
	private TextFormatterStrategy textFormatterStrategy;
	
	private TextEditor textEditor;
	
	private String textToFormat;

	public FormatTextCommand(TextFormatterStrategy textFormatterStrategy, TextEditor textEditor, String textToFormat) {
		this.textFormatterStrategy = textFormatterStrategy;
		this.textEditor = textEditor;
		this.textToFormat = textToFormat;
	}

	@Override
	public void execute() {
	
		String formattedText = textFormatterStrategy.format(textToFormat);
		textEditor.setText(formattedText);
	}

}
