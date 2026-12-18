package aufgabe_1;

import java.util.Scanner;

public class PrimZahlenRechner {
	public PrimZahlenRechner(){
		calc();

	}


	private void calc(){
	Scanner sc=new Scanner(System.in);
		System.out.print("Zahl 1: ");
	int readInt=sc.nextInt();
		System.out.print("Zahl 2: ");
	int readInt2= sc.nextInt();

	int primSum=0;
	int anzahl=0;
		for (int i=0; i+readInt<readInt2; i++){
		if (isPrim(i+readInt)){
			primSum+=i+readInt;
			anzahl++;
		}
	}

		 System.out.println("Summe aller Primzahlen: "+ primSum+"\nAnzahl Primzahlen: "+anzahl);


}

private boolean isPrim(int val){
		if(val==2)return true;
	if(val<=1||val%2==0)return false;


	int limit = sqrt(val);
	for (int i = 3; i <= limit; i+=2) {
		if (val % i == 0) {
			return false;
		}
	}


	return true;
}

private int sqrt(int val){
	int half=val/2;
	int num;
	do {
		num=half;
		half=(num+(val/num))/2;
	}while (num-half>0);
	return half;
}
}
