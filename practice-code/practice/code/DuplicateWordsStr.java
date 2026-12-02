package practice.code;
//Find duplicate words in a sentence using HashMap
import java.util.*;
public class DuplicateWordsStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="hari antarkar hari antarkar harsh";
	
	Map<String,Integer>map=new LinkedHashMap<String, Integer>();
	
	for(String word:str.toLowerCase().split(" ")) {
		
		map.merge(word,1,Integer::sum);
	}
	for(Map.Entry<String,Integer>entry:map.entrySet()) {
		
		if(entry.getValue()>1) {
			System.out.println(entry.getKey()+"\t"+entry.getValue());
		}
		
	}
		
	}	

}
