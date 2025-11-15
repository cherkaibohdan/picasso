package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;//Help analyzer build & return expression tree nodes
import picasso.parser.language.expressions.Cos;//Gives access to the Cos expression class for the cosine function in the tree.
import picasso.parser.tokens.Token; //Lets the analyzer work with  tokens that appearing on the  stack for parsing

/**
 * Handles parsing the cos function.
 */
public class CosAnalyzer extends UnaryFunctionAnalyzer {
    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        tokens.pop(); // remove the CosToken
        ExpressionTreeNode param = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        return new  Cos(param); //kept Cos
    }
}