package aufgabe_1;

import java.util.Scanner;

public class Sensor {
	private int counter=0;
	public Sensor(){
		verarbeiteMesswerte();
	}

	private void verarbeiteMesswerte(){
		Scanner sc=new Scanner(System.in);
		int readInt;
		int sum=0;

		boolean lastWasZero=false;

		while (sc.hasNext()){
			readInt= sc.nextInt();

			if(readInt==0 && lastWasZero){
				continue;
			}
			if(readInt<0){
				readInt*=(-1);
			}



			if(haveFour(readInt))
			{
				sum+=readInt;
			}




			if(abbruchBedingung(readInt)){
				System.out.println(readInt);
				break;
			}
			System.out.print(readInt+", ");
			lastWasZero=readInt==0;
		}

		System.out.println("Summe = "+ sum);


	}

	private boolean haveFour(int val){
		return String.valueOf(val).contains("4");
	}

	private boolean abbruchBedingung(int val){
		if (val==1)
			counter++;
		else
			counter=0;
		return counter>=3;
	}

}
