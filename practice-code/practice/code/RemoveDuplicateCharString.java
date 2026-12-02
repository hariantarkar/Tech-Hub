package practice.code;
import java.util.*;
public class RemoveDuplicateCharString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="abcabcde";
		
		Set<Character>set=new LinkedHashSet<>();
		
		for(char c:str.toLowerCase().toCharArray()) {
			set.add(c);
			
		}
		StringBuilder sb=new StringBuilder();
		for(char ch:set) {
			sb.append(ch);
		}
		System.out.print(sb);
	}

}
