package com.solidprinciples.isp.bad;

public interface Machine {

	void print(Document doc);
	
	void scan(Document doc);
	
	void copy(Document doc);
}
