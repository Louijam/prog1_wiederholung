package aufgabe_1;

public class Sanduhr {
	private final int width;

	public Sanduhr(int width){
		this.width=width;
		if(width>2) {
			print();
		}
	}

	private void print(){
		System.out.println("width="+width);
		int levels = (width + 1) / 2;


		for(int i=0;i<levels;i++){
			printWhiteSpaces(i);
			printStars(width-2*i);
		}


		for(int i=levels-2; i>=0;i--){
			printWhiteSpaces(i);
			printStars(width-2*i);
		}





	}

	private void printWhiteSpaces(int width){
		printer(width, ' ');
	}

	private void printStars(int width){

		printer(width, '*');
		System.out.println();
	}

	private void printer(int width, char c){
		for (int i=0; i<width;i++){
			System.out.print(c);
		}
	}
}
