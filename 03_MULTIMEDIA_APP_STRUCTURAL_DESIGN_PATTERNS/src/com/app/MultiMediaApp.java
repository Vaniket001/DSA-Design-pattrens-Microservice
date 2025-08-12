package com.app;

import java.util.ArrayList;

import com.decorations.HighQualityMediaDecorator;
import com.medias.Audio;
import com.medias.Image;
import com.medias.Media;
import com.medias.MediaAdapter;
import com.medias.Video;
import com.uitilty.MediaCollection;

public class MultiMediaApp {

	public static void main(String[] args) {

		Media video  = new Video("movie.mp4");
		Media audio  = new Audio("movie.mp4");
		
		Image img = new Image("picture.jpg");
		Media image = new MediaAdapter(img);
		
		Media highQualityAudio  = new HighQualityMediaDecorator(audio);
		
		MediaCollection allMedia  = new MediaCollection(new ArrayList<>());
		allMedia.addMedia(video);
		allMedia.addMedia(highQualityAudio);
		allMedia.addMedia(image);
		
		allMedia.play();
	}

}
