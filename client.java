import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.UnknownHostException;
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
	
	//declaring globally to give scope to run()
	private static Socket socket = null;
	private static InputStreamReader inputStreamReader = null;
	private static OutputStreamWriter outputStreamWriter = null;
	private static BufferedReader bufferedReader = null;
	private static BufferedWriter bufferedWriter = null;
	
	private static String msgToSend = "";
	
	private static int commandNum = 0;
	
	
	public static void main(String args[]){
		
		//declare variables variables
		Scanner scnr = new Scanner(System.in);
		
		
		
		
		int portNum;
		int requestNum;
		
		String ip;
		
		//initializing socket server
		try {
			socket = new Socket("139.62.210.154", 1234);
			
			inputStreamReader = new InputStreamReader(socket.getInputStream());
			outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
			
			bufferedReader = new BufferedReader(inputStreamReader);
			bufferedWriter = new BufferedWriter(outputStreamWriter);
			
			while(true) {
				
				System.out.println("Enter the number for which command you would like to run");
				
				System.out.println("1: Date and Time\n"
						+ "2: Uptime\n"
						+ "3: Memory Use\n"
						+ "4: Netstat\n"
						+ "5: Current Users\n"
						+ "6: Running Processes\n"
						+ "0: Exit");
				
				msgToSend = scnr.nextLine();
				
				System.out.println("How many requests would you like to send? 1, 5, 10, or 25");
				
				requestNum = scnr.nextInt();
				

				for(int i = 0; i < requestNum; i++) {
					//start threads
					client thread = new client();
					thread.start();
					try {
						thread.join();
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				
				//edited response from null to done, change after testing
				//end while for response reading
				//System.out.println("Im done printing.");
				
			}//end while
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//end try-catch
		try {
			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}//end main
	
	
	
	@Override
	public void run() {
		
		//send data through stream
		try {
			System.out.println("Thread opened");
			String response = "";
			bufferedWriter.write(msgToSend);
			bufferedWriter.newLine();
			bufferedWriter.flush();
			
			
			response = bufferedReader.readLine();

			System.out.println(response);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//get data through stream
		//output data
		
		
		
	}//end run
}//end public class client
