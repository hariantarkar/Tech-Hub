package practice.code;
import java.util.*;
public class FindDuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="abcabcd";
		Map<Character,Integer>map=new LinkedHashMap<>();
		
		for(char c:str.toCharArray()) {
			
			map.merge(c,1,Integer::sum);
			
		}
		
		for(Map.Entry<Character,Integer>entry:map.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() +"\t"+entry.getValue());
			}
		}
	}

}

