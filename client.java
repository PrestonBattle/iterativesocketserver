import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
/**
 * Preston Battle
 * n01571518
 * 3/14/25
 * 
 * Project Description:
 * This java file executes a client side program
 * which sends threaded requests via a socket server 
 * to a server side program
 */

public class client extends Thread {
	
	private static String msgToSend = "";
	
	private static int totalRequestsSent = 0;
	private static Date timeSent = null;
	private static Date timeCompleted = null;
	private static 
	
	
	
	public client(String msgToSend){
		this.msgToSend = msgToSend;
	}
	
	public static void main(String args[]){
		
		//declare variables variables
		Scanner scnr = new Scanner(System.in);
		
		int requestNum;
		
		while(true) {
				
			System.out.println("Enter the number for which command you would like to run");
			
			System.out.println("1: Date and Time\n"
					+ "2: Uptime\n"
					+ "3: Memory Use\n"
					+ "4: Netstat\n"
					+ "5: Current Users\n"
					+ "6: Running Processes\n"
					+ "0: Exit");
			
			String userIn = scnr.nextLine();
			
			System.out.println("How many requests would you like to send? 1, 5, 10, or 25");
			
			requestNum = scnr.nextInt();
			scnr.nextLine();			
			List<Thread> threads = new ArrayList<>();
			
			for(int i = 0; i < requestNum; i++) {
				//start threads
				client thread = new client(userIn);
				thread.start();
				threads.add(thread);
			}
			
			for(Thread thread : threads) {
			    try {
			        thread.join();
			    } catch (InterruptedException e) {
			        e.printStackTrace();
			    }
			}
				
				
			}//end while
			
		
		
	}//end main
	
	public static void DisplayTotalResults(List<Thread> threads) {
		
	}
	
	public static void DisplayRequestResults() {
		
	}
	
	
	
	@Override
	public void run() {
		
		thread_handler();
	}
	
	public static void thread_handler() {
		try {
			Socket socket = new Socket("139.62.210.154", 1234);
			InputStreamReader inputStreamReader = new InputStreamReader(socket.getInputStream());
			OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
			
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
			
			
			bufferedWriter.write(msgToSend);
			
			bufferedWriter.newLine();
			bufferedWriter.flush();
			
			String response = bufferedReader.readLine();

			System.out.println(response);
			
			bufferedReader.close();
			bufferedWriter.close();
			
			inputStreamReader.close();
			outputStreamWriter.close();
			
			socket.close();
			
			
			
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}//end public class client
