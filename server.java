import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class server {
	
	
	
	public static void main(String args[]) throws IOException {
		
		//declaring all variables 
		//Scanner scnr = new Scanner(System.in);
		InputStreamReader inputStreamReader = null;
		OutputStreamWriter outputStreamWriter = null;
		BufferedReader bufferedReader = null;
		BufferedWriter bufferedWriter = null;
		ServerSocket serverSocket = null;
		Socket socket = null; 
		
		
		int command = 1;
		
		
		serverSocket = new ServerSocket(1234);
		
		while(true) {
			
			socket = serverSocket.accept();
			
			inputStreamReader = new InputStreamReader(socket.getInputStream());
			outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
			
			bufferedReader = new BufferedReader(inputStreamReader);
			bufferedWriter = new BufferedWriter(outputStreamWriter);
			
			//while(true) {
				
				System.out.println("Waiting for input");
				command = Integer.parseInt(bufferedReader.readLine());
				
				if(command == 0) {
					break;
				}//break if user hits 0 
				else if(command <= 6 && command > 0){
					bufferedWriter.write(commandRunner(command));
					bufferedWriter.newLine();
					//bufferedWriter.write("Done");
					bufferedWriter.flush();
					
					
					
					//test value
					
				}
				else{//else run linux commands
					continue;
				}
				
				
				
			//}
			
			socket.close();
			bufferedWriter.close();
			bufferedReader.close();
			inputStreamReader.close();
			outputStreamWriter.close();
			
		}//end while for server connection
		
		
	
		
	}//end main
	
	public static String commandRunner(int command) {
		
		StringBuilder returnMe = new StringBuilder();
		String response = null;
		
		
		switch(command) {
		
		case 0:
			response = "quit";
			
			break;
		case 1:
			response = "date";
			
			break;
		case 2:
			response = "uptime";
			
			break;
		case 3:
			response = "free -h";
			
			break;
		case 4:
			response = "netstat -tulnp";
			
			break;
		case 5:
			response = "who";

			break;
		case 6:
			response = "ps auxf";
			
			break;
		}
		
		if(command != 0 ) {
		try {
			
			Process p = Runtime.getRuntime().exec(response);
			
			BufferedReader stdInput = new BufferedReader(new InputStreamReader(p.getInputStream()));
			
			System.out.println("Here is the standard output of the command:\n");
            while ((response = stdInput.readLine()) != null) {
                returnMe.append(response).append("\n");
			
            }//end while loop for reading command input
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//end try catch
			
		}//end if
		
		
		return returnMe.toString();
		
		
	}
	
}
