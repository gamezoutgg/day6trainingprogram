package programs;
import java.util.HashSet;
public class q15 {

	

	    public static void main(String[] args) {
	        String[] a = {"Ravi", "Kumar", "Raj", "Ajay", "Manu"};
	        String[] b = {"Raj", "Ajay", "Vijay", "Suresh", "Manu"};
	        HashSet<String> union = new HashSet<>();
	        for (int i = 0; i < a.length; i++) {
	            union.add(a[i]);
	        }
	        for (int i = 0; i < b.length; i++) {
	            union.add(b[i]);
	        }
	        System.out.println("Union of names: " + union);
	    }
	}