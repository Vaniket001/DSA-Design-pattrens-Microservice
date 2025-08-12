package com.editor;

import com.editor.actors.TextEditor;
import com.editor.commands.FormatTextCommand;
import com.editor.commands.TextEditorCommand;
import com.editor.formatter.TextFormatterStrategy;
import com.editor.formatter.UpperCaseStrategy;
import com.editor.observers.TextConsoleObserver;
import com.editor.observers.TextEditorObserver;

public class TextEditorApp {

	public static void main(String[] args) {

		TextEditor textEditor = new TextEditor();
		
		TextEditorObserver consoleObserver = new TextConsoleObserver();
		
		textEditor.registerObserver(consoleObserver);
		
		textEditor.setText("Hello World !!");
		
		TextFormatterStrategy upperCaseStrategy = new UpperCaseStrategy();
		
		TextEditorCommand command = new FormatTextCommand(upperCaseStrategy, textEditor, "Hello World !!");
		
		command.execute();
		
		textEditor.notifyObservers();
		
	}

}
