import java.util.Stack;

public class StackPractice{
	public static voud main(String[] args){
	//Create a Stack
	Stack<Integer> stack = new Stack<>();
	
	//Push elements
	
	stack.push(10);
	stack.push(20);
	stack.push(25);
	stack.push(30);
	System.out.printlin("Stack after pushes:"+stack);
	
	//PEEK element [see element on top]
	System.out.println("Top element:"+ stack.peep())
	//POP element 
	int popped =stack.pop();
	System.out.println("Popped Element:" + popped);
	
	//Check if empty
	System.out.println("is stack empty" +stack.isEmpty());
	
	}
}