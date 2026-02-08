class Calculator{
	public int add(int a,int b){
		return a+b;
	}
	public int multiply(int a, int b){
		return a*b;
	}
	public int square(int n){
		return n*n;
	}
}
public class Question5{
	public static void main(String[] args){
		Calculator myCalc= new Calculator();
		
		int term1= myCalc.multiply(3,4);
		int term2= myCalc.multiply(5,7);
		int sum1= myCalc.add(term1,term2);
		int result1= myCalc.square(sum1);
		
		System.out.println("Result of (3 * 4 + 5 * 7)^2 is: "+result1);
		
		int group1Sum= myCalc.add(4,7);
		int group1Square= myCalc.square(group1Sum);
		
		int group2Sum= myCalc.add(8,3);
		int group2Square= myCalc.square(group2Sum);
		
		int result2= myCalc.add(group1Square,group2Square);
		
		System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 is: "+ result2);
	}
}