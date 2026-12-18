package aufgabe_2;

public class Berge {
	private int w1;
	private int w2;
	private int w3;
	private int max;
	private int maxLevels;

	public Berge(int w1, int w2, int w3){


		this.w1=w1;

		this.w2=w2;

		this.w3=w3;


		print();
	}
	public void print(){

		printLine(w1,w2,w3);


	}

	private void printLine(int w1, int w2, int w3){
		if (!printable(w1)){
			printWhite(w1+1);
		}else{
			//printWhite(); hier anzahl leerzeichen+anzahl zeichen+anzahl lehrzeichen+1

			;
		}
		if(!printable(w2)){
			printWhite(w2+1);
		}else{
			//hier das gleiche
		}
		System.out.println("*");

	}


	private boolean printable(int berg){
		return (berg+1)/2==maxLevels;
	}

	public void printW1(){
			for (int i = maxLevels; i>=0; i--){
			printWhite(i);
			printChar(w1-2*i, '*');
			printWhite(i);
			System.out.println();

		}
	}

	private void printWhite(int w){
		for(int i=0;i<w;i++){
			System.out.print(" ");
		}
	}

	private void printChar(int w, char c){
		for (int i=0; i<w;i++){
			System.out.print(c);
		}
	}



	private void setStats(){
		max=Integer.max(w1, Integer.max(w2, w3));
		maxLevels =(max+1)/2;
	}

}
