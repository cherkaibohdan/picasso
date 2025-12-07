package picasso.view;

import java.util.Map; //chose this interface for the key value pairs we will use 

/**
 * Lookup table mapping keywords to Picasso expressions.
 * If the user types one of these keywords, the evaluator will subs. it in the longer expression.
 *
 * @author Philip Kwan
 */
public class ExpressionLibrary {
    private static final Map<String, String> PRESETS = Map.of(
    	//1. rings: 
    	//Squaring x and y creates radial distance from the center, applying sin() to that distance produces a pattern of circular bands.
        "rings",    "sin(x*x+ y*y)",
        
        
        //2. Checkers: 
        //taking the floor pushes each value into blocky reigon which makes it look like a checkerboard then multiplying by x*y 
        //flips the sign in different quadrants 
        "checker",  "floor(x * y)",
        
        //3. Waves:
        //horizontal waves from sin(x) then vertical waves from sin(y) added together this gives a unique waves pattern
        "waves",    "sin(x) + sin(y)"
    );

    /**
     *Returns the full expression assoc w keyword,
     *or null if no preset exists.
     */
    public static String lookup(String key) {
        if (key == null) {
        	return null;
        }
        return PRESETS.get(key.toLowerCase().trim());//ignore extra cases/spaces
    }
}
