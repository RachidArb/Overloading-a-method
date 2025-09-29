package Overloaded_Counter;

public class main {

	public static void main(String[] args) {
		Counter counter = new Counter(3);
		counter.increase();//4
		counter.decrease();//3
		counter.increase(4);//7
		counter.decrease(2);//5
		
		System.out.println(counter.value()); 	

	}

}
