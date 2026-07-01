import java.util.*;
public class atm{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int pin = 1234;
		System.out.println("Enter your 4 digit pin:");
		int pwd = sc.nextInt();
		if(pin == pwd){
			System.out.println("-----");
			
		
		boolean flag = true;
		double balance = 10000;
		double amount;
		while(flag){
			
			
		