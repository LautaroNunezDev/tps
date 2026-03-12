package PUNTO2;

public class numero {
	public static int[] crearArray(int n) {
		int[] vec = new int[n];
		for(int i = 0;i<n;i++) {
			vec[i] = n * (i+1);
		}
		return vec;
	}
}
