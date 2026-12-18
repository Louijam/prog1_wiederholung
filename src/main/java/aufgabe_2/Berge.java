package aufgabe_2;

public class Berge {
	private int w1;
	private int w2;
	private int w3;
	private int min;
	private int max;
	private int letzteReihe;

	public Berge(int w1, int w2, int w3){


		this.w1=w1;

		this.w2=w2;

		this.w3=w3;


	}
	public void print(){



	}
	public void printW1(){
		int levels=w1/2;
		for (int i=levels;i>=0;i--){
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
		min= Integer.min(w1, Integer.min(w2, w3));
		max=Integer.max(w1, Integer.max(w2, w3));
		letzteReihe=w1+w2+w3+2;
	}

}
