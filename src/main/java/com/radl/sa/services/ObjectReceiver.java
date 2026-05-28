package com.radl.sa.services;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

import com.radl.sa.interfaces.Receivable;

public class ObjectReceiver implements Receivable {
	
	private ObjectInputStream ois;
	
	public ObjectReceiver(ObjectInputStream ois) {
		this.ois = ois;
	}
	
	public Serializable receive() throws IOException, ClassNotFoundException, EOFException {
		
		Serializable obj = (Serializable) ois.readObject();
		if (obj instanceof EndOfStreamToken) {
			throw new EOFException();
		}
		return obj;
	}
}
