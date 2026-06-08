package com.mujaheed.threadflow.mathematics.thread;

import com.mujaheed.threadflow.mathematics.operation.Addition;

public class AdditionThread extends Thread{
	Addition addition = new Addition();
	public AdditionThread(){
		//setName("Addition-Thread");
	System.out.println("AdditionThread() Object created "+getName());
	}
	
	@Override
	public void run(){
		System.out.println("Start method call Run() "+getName());
		try{
			
			for(int i =1;i<=2;i++){
				System.out.println(getName()+" Run() Method executes"+addition.add(3,2));
				Thread.sleep(2000);
			
			}
			System.out.println("AdditionThread() Terminated "+getName());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
}
