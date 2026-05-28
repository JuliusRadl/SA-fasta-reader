package com.radl.sa.services;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import com.radl.sa.interfaces.Receivable;

public class FastaParseConsumer implements Runnable {

	private Receivable r;
	private ArrayList<Sequence> seqList;

	public FastaParseConsumer(Receivable r, ArrayList<Sequence> seqList) {
		this.r = r;
		this.seqList = seqList;
	}

	public void run() {

		try {
			while(true) {
				Sequence seq = (Sequence) r.receive();
				System.out.println("Lese Sequenz " + seq.getHeader().substring(0, 20) + "...");
				seqList.add(seq);
				Thread.sleep(10);
			}
		} catch (EOFException e) {
			String msg = ("End of sequence object stream reached.");
			System.out.println(msg);
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		} catch (InterruptedException e) {
			// Falls sleep interrupted
			e.printStackTrace();
		}
	}
}
