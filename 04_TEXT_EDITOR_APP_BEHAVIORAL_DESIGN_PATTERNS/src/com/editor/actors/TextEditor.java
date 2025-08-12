package com.editor.actors;

import java.util.ArrayList;
import java.util.List;

import com.editor.observers.TextEditorObserver;

public class TextEditor implements TextEditorSubject {
	
	private String text;
	
	private List<TextEditorObserver> observers;
	
	public TextEditor() {
		this.observers = new ArrayList<>();
	}
	
	public void setText(String text) {
		this.text = text;
		notifyObservers();
	}

	@Override
	public void registerObserver(TextEditorObserver observer) {
		observers.add(observer);
	}

	@Override
	public void removeObserver(TextEditorObserver observer) {
		observers.remove(observer);
	}

	@Override
	public void notifyObservers() {
		for(TextEditorObserver observer : observers) {
			observer.update(text);
		}
	}

}
