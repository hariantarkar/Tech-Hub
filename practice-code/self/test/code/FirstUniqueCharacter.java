package self.test.code;
import java.util.*;

/*
 Question: Given a string, find the first non-repeating character in it and return that character.
 If all characters repeat, return "_".

 Examples:
 "metamorphosys" → "e" (because 'm' repeats, but 'a' does not)
 "swiss" → "w"
 "aabbcc" → "_"

 Return:
 - First non-repeating character as a string (e.g., "u", "w")
 - Or "_" if none found

 Input: "success"
 Output: "u"
*/ 

public class FirstUniqueCharacter {

	public String execute(String str) {
		
		Map<Character,Integer>map=new LinkedHashMap<Character, Integer>();
		for(char ch:str.toCharArray()) {
			
			map.merge(ch,1, Integer::sum);
		}
		
		for(Map.Entry<Character,Integer>entry:map.entrySet()) {
			
			if(entry.getValue()==1) {
				
				return String.valueOf(entry.getKey());
			}
		}
		
		return "_";
	}
	
	public static void main(String x[]) {
		
		FirstUniqueCharacter fm=new FirstUniqueCharacter();
		
	String str="success";
	System.out.print("\""+fm.execute(str)+"\"");
	
	
	}
}





