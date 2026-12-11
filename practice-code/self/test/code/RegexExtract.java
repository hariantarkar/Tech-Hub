package self.test.code;
/*
Question: As part of Metamorphosys's data input we get a lot of unstructed data and need to extract values from the data.

From the following test please extract out the email 'thanos@titan.com' and return it as a string.

text="Hi, I am unable to get this gauntlet off my hand. I used it to snap my fingers however now its stuck and extremely itchy. Please email me at thanos@titan.com as soon as possible, - Thanos"
*/

public class RegexExtract {
	
	public String execute(String str) {
		
		for(String sentene:str.split(" ")) {
			
		if(sentene.contains("@")) {
			return sentene;
		}
		}
		return null;
	}
		
	
	public static void main(String x[]) {
		RegexExtract rg=new RegexExtract();
		
		String data="Hari antarkar Hariantarkar01@gmail.com";
		
		System.out.print(rg.execute(data));
		
		
	}
}
