package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a variable
 * 
 * @author Sara Sprenkle
 * @author bohdancherkai
 */
public class Variable extends ExpressionTreeNode {

	private String name;

	public Variable(String name) {
		this.name = name;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public RGBColor evaluate(double x, double y) {
		//use the Map collection to look up-
		//-the expression associated with this variable
		
		//should store the expression up to this point
		//here it gets evaluated
		
		//the assigned expression:
		ExpressionTreeNode expr; //the one pulled from the map
		//because we don't know the expression inside, we evaluate it
		//just like the evaluator class, so it uses recursion
	
		
		
		
		
		//after using recursion to evaluate the tree that-
		//-the variable holds, the evaluate() method returns-
		//-an RGBColor object. Thus, the Variable evaluate method-
		//-doesn't do any "evaluation", it simply delegates it
		return expr.evaluate(x, y);
	}

	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	public String getName() {
		return name;
	}

}
