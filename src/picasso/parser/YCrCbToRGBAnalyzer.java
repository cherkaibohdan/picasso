package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;


/**
 * Handle parsing the YCrCbToRGB function
 * 
 * @author Leon Hoang
 */
public class YCrCbToRGBAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {
		
		return new YCrCbToRGB(param);
	}
	
}
