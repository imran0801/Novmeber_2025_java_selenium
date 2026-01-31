
public class NUmber_Reverse_builtInFunction {

	public static void main(String[] args) {
		
		int i=12345;
		String s = Integer.toString(i);
		String sr = new StringBuffer(s).reverse().toString();
		i = Integer.parseInt(sr);
		System.out.println(i);
	}

}
