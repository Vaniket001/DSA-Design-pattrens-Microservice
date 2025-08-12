package com.decorations;

import com.medias.Media;

public class HighQualityMediaDecorator extends MediaDecorator {

	public HighQualityMediaDecorator(Media decoratedMedia) {
		super(decoratedMedia);
	}
	
	public void play() {
		super.play();
		System.out.println("Enhanced playback quality");
	}

}
