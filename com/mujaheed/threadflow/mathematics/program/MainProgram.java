package com.mujaheed.threadflow.mathematics.program;

import com.mujaheed.threadflow.mathematics.thread.AdditionThread;

public class MainProgram {

	public static void main(String[] args) {
			AdditionThread a = new AdditionThread();
			a.start();
			
	}

}


