package picasso.parser;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;

/**
 * Handles parsing the rgbToYCrCb function
 * 
 * @author Leon Hoang
 */
public class RgbToYCrCbAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	ExpressionTreeNode unaryFunction(ExpressionTreeNode param) {

		return new RgbToYCrCb(param);
	}

}
