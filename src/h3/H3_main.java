package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 10;
		int fix = 9;
		int wartend = 5;
		boolean istVoll= false; 
		
		for (; fix < max && wartend > 0; fix++, wartend --) {
		
		}
		if( fix == max ) {
			istVoll= true; 
		} else {
			istVoll= false;
		}
		System.out.println("Fixplatz: " + fix);
		System.out.println("Warteliste: " + wartend);
		System.out.println("Ist Voll: " + istVoll);
	}
}
