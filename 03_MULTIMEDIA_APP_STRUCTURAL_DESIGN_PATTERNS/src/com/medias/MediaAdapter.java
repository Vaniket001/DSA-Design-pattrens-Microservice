package com.medias;

public class MediaAdapter implements Media {

	private Image image;
	
	public MediaAdapter(Image image) {
		this.image = image;
	}
	
	@Override
	public void play() {
		this.image.display();
	}

}
