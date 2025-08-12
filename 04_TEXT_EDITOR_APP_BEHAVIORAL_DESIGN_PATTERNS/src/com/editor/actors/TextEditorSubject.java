package com.editor.actors;

import com.editor.observers.TextEditorObserver;

public interface TextEditorSubject {

	void registerObserver(TextEditorObserver observer);
	
	void removeObserver(TextEditorObserver observer);
	
	void notifyObservers();
}
