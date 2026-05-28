package com.radl.sa.services;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import com.radl.sa.interfaces.Sendable;

public class ObjectSender implements Sendable {
	
	private final ObjectOutputStream oos;
	
	public ObjectSender (ObjectOutputStream oos) {
		
		this.oos = oos;
	}

	public void send (Serializable seq) throws IOException {
		
		oos.writeObject(seq);
		oos.flush();
	}
	
	public void close() throws IOException {
		
		oos.close();
	}
	
	public void signalEnd() throws IOException {
		
		oos.writeObject(new EndOfStreamToken());
	}
}

