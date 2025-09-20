import java.util.*;
import java.lang.Math;
import java.util.Scanner;
class getdata{
	Scanner scn=new Scanner(System.in);
	ArrayList<String> subj= new ArrayList<String> ();
	ArrayList<Double> num= new ArrayList<Double> ();

	getdata(){

	}

	getdata(ArrayList<String> s){
		subj=s;
	}
	
	
	ArrayList<Double> marks(){
		for(int i =0;i<subj.size();i++){
		System.out.println("Enter marks of "+subj.get(i));
		double m=Math.round(scn.nextDouble());
		num.add(m);
	    
		}
		return num;
}


}

class total extends getdata{
	
	
	double sum(){
	
	double total=0;
		for(int i=0;i<num.size();i++){
			total+=num.get(i);
		}
		return total;
	}

	
} 

class avg extends total{
	double avrg(){
		return (sum()/subj.size());
	}
}

class grade extends avg {
	
	String grd(){
		if(avrg()>=90 && avrg()<=100){
			return "A+";
		}
		else if(avrg()>=80 && avrg()<=89){
			return "A";
		}
		else if(avrg()>=70 && avrg()<=79){
			return "B+";
		}
		else if(avrg()>=60 && avrg()<=69){
			return "B";
		}
		else if(avrg()>=50 && avrg()<=59){
			return "C";
		}
		else if(avrg()>=40 && avrg()<=49){
			return "D";
		}
		else {
			return "FAIL";
		}
	}
	
} 

class display extends grade{
	
	void view(){
		System.out.println("------------------------------------------------------------");
		System.out.printf("%-20s %-10s","Subject","Marks");
		System.out.println();
		for(int j =0;j<subj.size();j++){
			System.out.printf("%-20s %-10.2f",subj.get(j),num.get(j),"\n");
			System.out.println();
		}
		System.out.println("------------------------------------------------------------");
		System.out.println("TOTAL MARKS : "+sum());
		System.out.println("AVERAGE PERCENTAGE : "+avrg());
		System.out.println("GRADE : "+grd());
		System.out.println("------------------------------------------------------------");

	}
}

public class avgtracker {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ArrayList<String> sub= new ArrayList<String> ();
		ArrayList<Double> mar= new ArrayList<Double> ();
		System.out.println("Enter Subject names .....\nAfter entering all subject names type'-1'");
		while(true){
			String s=sc.nextLine();
			if(!s.equalsIgnoreCase("-1")){
				sub.add(s);
			}
			else{
				System.out.println("OK! Now you enter marks of those subjects:");
				System.out.println("------------------------------------------------------------");
				break;
				}
		}
		
		display g=new display();
		g.subj=sub;
		ArrayList<Double> m=g.marks();
		
		
		
		//g.subj=sub;
	    g.view();
		
	}
}