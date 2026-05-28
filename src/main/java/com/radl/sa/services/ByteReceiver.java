package com.radl.sa.services;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;

import org.apache.commons.lang3.SerializationUtils;

import com.radl.sa.interfaces.Receivable;

public class ByteReceiver implements Receivable {
	
	private DataInputStream dis;
	
	public ByteReceiver (DataInputStream dis) {
		this.dis = dis;
	}
	
	public Serializable receive() throws IOException, ClassNotFoundException, EOFException {
		
		int object_length = dis.readInt();
		byte[] bytes = dis.readNBytes(object_length);
		Serializable obj = SerializationUtils.deserialize(bytes);
		
		if (obj instanceof EndOfStreamToken) {
			throw new EOFException();
		}
		return obj;
	}
}
