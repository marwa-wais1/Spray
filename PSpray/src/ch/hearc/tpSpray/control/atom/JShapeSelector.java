
package ch.hearc.tpSpray.control.atom;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JToggleButton;

import ch.hearc.tpSpray.control.ToolBoxSettings;
import ch.hearc.tpSpray.display.G2DDessin;
import ch.hearc.tpSpray.z_tools.utils.ShapeButton;

public class JShapeSelector extends JPanel
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JShapeSelector(JSlider slider)
		{
		geometry(slider);
		control();
		appearance();
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/


	public JToggleButton getRectangleButton()
		{
		return this.RectangleButton;
		}


	public JToggleButton getEllipseButton()
		{
		return this.EllipseButton;
		}


	public JToggleButton getTriangleButton()
		{
		return this.TriangleButton;
		}


	public JToggleButton getPentagoneButton()
		{
		return this.PentagoneButton;
		}


	public JToggleButton getLineButton()
		{
		return this.LineButton;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setRectangleButton(JToggleButton rectangleButton)
		{
		this.RectangleButton = rectangleButton;
		}


	public void setEllipseButton(JToggleButton ellipseButton)
		{
		this.EllipseButton = ellipseButton;
		}


	public void setTriangleButton(JToggleButton triangleButton)
		{
		this.TriangleButton = triangleButton;
		}


	public void setPentagoneButton(JToggleButton pentagoneButton)
		{
		this.PentagoneButton = pentagoneButton;
		}


	public void setLineButton(JToggleButton lineButton)
		{
		this.LineButton = lineButton;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry(JSlider slider)
		{
		this.tbSettings = ToolBoxSettings.getInstance();
		this.tbSettings.setSelectedShape(Shapes.RECTANGLE);

		this.ShapeHeight = slider;

		this.RectangleButton = new ShapeButton("▬");
		this.EllipseButton = new ShapeButton("⬬");
		this.TriangleButton = new ShapeButton("▲");
		this.PentagoneButton = new ShapeButton("⬟");
		this.LineButton = new ShapeButton("╱");


	    ButtonGroup group = new ButtonGroup();

	    group.add(this.RectangleButton);
	    group.add(this.EllipseButton);
	    group.add(this.TriangleButton);
	    group.add(this.PentagoneButton);
	    group.add(this.LineButton);

		setPreferredSize(new Dimension(15, getHeight()));

		setLayout(new GridLayout(2, 3));

		add(this.RectangleButton);
		add(this.EllipseButton);
		add(this.TriangleButton);
		add(this.PentagoneButton);
		add(this.LineButton);

		this.RectangleButton.setSelected(true);
		}

	private void control()
		{
	    this.RectangleButton.addActionListener(createActionListener(Shapes.RECTANGLE, this.RectangleButton));
	    this.EllipseButton.addActionListener(createActionListener(Shapes.ELLIPSE, this.EllipseButton));
	    this.TriangleButton.addActionListener(createActionListener(Shapes.TRIANGLE, this.TriangleButton));
	    this.PentagoneButton.addActionListener(createActionListener(Shapes.PENTAGONE, this.PentagoneButton));
	    this.LineButton.addActionListener(createActionListener(Shapes.LINE, this.LineButton));
		}


	private ActionListener createActionListener(Shapes shape, JToggleButton button)
		{
	    return new ActionListener()
	    	{
	        @Override
	        public void actionPerformed(ActionEvent e)
	        	{
	            tbSettings.setSelectedShape(shape);
	            System.out.println("Selected Shape is : " + shape);
	            if (shape.equals(Shapes.LINE))
	            	{
	                ShapeHeight.setMaximum(20);
	                ShapeHeight.setValue(10);
	                tbSettings.setSelectedHeight(10);
	            	}
	            else
	            	{
	                ShapeHeight.setMaximum(200);
	                ShapeHeight.setValue(50);
	                tbSettings.setSelectedHeight(50);
	            	}
	            G2DDessin g2dDessin = tbSettings.getjDessin().getG2dDessin();
	            g2dDessin.phantomSpray(g2dDessin.getLastPoint());
	            g2dDessin.getjComponent().repaint();

	            button.setSelected(true);
	        	}
	    	};
		}


	private void appearance()
		{
		setBorder(BorderFactory.createTitledBorder("Shape Selector"));
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// Buttons
	private JToggleButton RectangleButton;
	private JToggleButton EllipseButton;
	private JToggleButton TriangleButton;
	private JToggleButton PentagoneButton;
	private JToggleButton LineButton;

	// JShapeParameter
	private JSlider ShapeHeight;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

