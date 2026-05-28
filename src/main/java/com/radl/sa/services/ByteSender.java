package com.radl.sa.services;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;

import org.apache.commons.lang3.SerializationUtils;

import com.radl.sa.interfaces.Sendable;

public class ByteSender implements Sendable {

	private final DataOutputStream dos;
	
	public ByteSender (DataOutputStream dos) {
		
		this.dos = dos;
	}
	
	public void send (Serializable obj) throws IOException {
		
		byte[] bytes = SerializationUtils.serialize(obj);
		dos.writeInt(bytes.length);
		dos.write(bytes);
	}
	
	public void signalEnd() throws IOException {
		
		byte[] bytes = SerializationUtils.serialize(new EndOfStreamToken());
		dos.writeInt(bytes.length);
		dos.write(bytes);
	}
}
