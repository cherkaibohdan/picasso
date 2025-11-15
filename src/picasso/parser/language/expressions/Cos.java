package picasso.parser.language.expressions;
import picasso.parser.language.ExpressionTreeNode;
//Follow a similar path to Floor.java as a unary function
 
public class Cos extends UnaryFunction {

    public Cos(ExpressionTreeNode param) { //same as floor.java but for Cos
        super(param);
    }
    @Override
    public RGBColor evaluate(double x, double y) {
        RGBColor result = param.evaluate(x, y);
        double red = Math.cos(result.getRed()); //return the cosine of red 
        double green = Math.cos(result.getGreen());//return the cosine of green 
        double blue = Math.cos(result.getBlue());//return the cosine of blue 
        return new RGBColor(red, green, blue);   
        }
}
