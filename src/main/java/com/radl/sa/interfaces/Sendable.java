package com.radl.sa.interfaces;

import java.io.IOException;
import java.io.Serializable;

public interface Sendable {
	
	public void send(Serializable seq) throws IOException;
	
	public void signalEnd() throws IOException;
}
