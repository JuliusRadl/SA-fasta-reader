package com.radl.sa.interfaces;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;

import com.radl.sa.services.Sequence;

public interface Receivable {
	
	public Serializable receive() throws IOException, EOFException, ClassNotFoundException;
}
