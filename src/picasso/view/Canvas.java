package picasso.view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import picasso.model.Pixmap;
import picasso.view.commands.Evaluator;

/**
 * The canvas on which to present the image.
 * 
 * @author Robert Duvall (rcd@cs.duke.edu)
 * @author Rihards Paradnieks
 *
 */
@SuppressWarnings("serial")
public class Canvas extends JPanel {

	/** keep track of the frame that contains this container */
	private JFrame myContainer;

	/** the pixel map of the displayed image */
	private Pixmap myPixmap;
	
	/** the current evaluator */
	private Evaluator evaluator;
	
	private static final double ZOOM_IN_FACTOR = 0.5;
	private static final double ZOOM_OUT_FACTOR = 2;
	
	private JLabel statusLabel;
	private Point lastMousePoint;
	
	/**
	 * 
	 * @param container
	 */
	public Canvas(JFrame container) {
		this(container, null);
	}
	
	public void setStatusLabel(JLabel statusLabel) {
		this.statusLabel = statusLabel;
	}
	
	
	/**
	 * 
	 * @param container
	 * @param pixName
	 */
	public Canvas(JFrame container, String pixName) {
		setBorder(BorderFactory.createLoweredBevelBorder());
		myContainer = container;
		myPixmap = new Pixmap(pixName);
		
		addComponentListener(new ComponentAdapter() {
			public void componentResized(ComponentEvent e) {
				myPixmap.setSize(getSize());
			}
		});
		
		
		addMouseListener(new MouseAdapter () {
			@Override
			public void mousePressed(MouseEvent e) {
				if (evaluator == null) {
					return;
				}
				
				double zoomFactor;
				
				if (e.getButton() == MouseEvent.BUTTON1) {
					zoomFactor = ZOOM_IN_FACTOR;
				} 
				else if (e.getButton() == MouseEvent.BUTTON3) {
					zoomFactor = ZOOM_OUT_FACTOR;
				}
				else return;
				
				evaluator.zoomAt(e.getX(), e.getY(), getSize(), zoomFactor);
				evaluator.execute(myPixmap);
				refresh();
				updateStatus();
				
			}
		});
		
		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				if (evaluator != null && statusLabel != null) {
					lastMousePoint = e.getPoint();
					updateStatus();
				}
			}
		});
		
		refresh();
	}	

	/**
	 * Setting the evaluator
	 * @param evaluator
	 */
	public void setEvaluator(Evaluator evaluator) {
		this.evaluator = evaluator;
	}

		
	/**
	 * Resetting zoom to original [-1,1]x[-1,1]
	 */
	 void resetZoom() {
		if (evaluator != null) {
			evaluator.resetDomain();
			evaluator.execute(myPixmap);
			refresh();
			updateStatus();
		}
	}
	 
	 private void updateStatus() {
		if (evaluator == null || statusLabel == null) {
			return;
		}
		Dimension size = getSize();
			
		int px, py;
		if (lastMousePoint != null) {
			px = lastMousePoint.x;
			py = lastMousePoint.y;
		}
		else {
			px = size.width / 2;
			py = size.height / 2;
			}
			
		double xDom = evaluator.imageToDomainX(px, size.width);
		double yDom = evaluator.imageToDomainY(py, size.height);
		double zoom = evaluator.getZoomPercent();
		
		String statusLabelFormat = "     Zoom: %.0f%%     x=%.3f, y=%.3f    Domain: [%.3f, %.3f] x [%.3f, %.3f]";
		
		statusLabel.setText(String.format(statusLabelFormat, zoom, xDom, yDom, evaluator.getDomainMinX(),
					evaluator.getDomainMaxX(), evaluator.getDomainMinY(), evaluator.getDomainMaxY()));
		}


	public Pixmap getPixmap() {
		return myPixmap;
	}

	public void refresh() {
		if (!myPixmap.getSize().equals(getSize())) {
			setSize(myPixmap.getSize());
			myContainer.setTitle("Invincibles - " + myPixmap.getName());
			myContainer.pack();
		}
		repaint();
	}

	public void paintComponent(Graphics pen) {
		super.paintComponent(pen);
		myPixmap.paint(pen);
	}

	public void setSize(Dimension size) {
		setPreferredSize(size);
		setMinimumSize(size);
		super.setSize(size);
	}
}