package TaskPackage;

public class FrequencyOfCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "java python java sql python java";
		String s1[] = s.split(" ");
		int count = 0;
		for(int i = 0; i < s1.length; i++) {
			count = 0;
			for(int j = 0; j < s1.length; j++) {
				if(s1[i].equals(s1[j])) {
					count++;
				}
			}
			boolean found = false;
			for(int k = 0; k < i; k++) {
				if(s1[i].equals(s1[k])) {
					found = true;
					break;
				}
			}
			if(found == false) {
				System.out.println(s1[i] + " : " + count);
			}
		}
	}

}
