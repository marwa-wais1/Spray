
package ch.hearc.tpSpray.control.atom;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import ch.hearc.tpSpray.control.ToolBoxSettings;

public class JShapeParameters extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JShapeParameters()
		{
		super(BoxLayout.Y_AXIS);

		geometry();
		control();
		appearance();
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	public void setRotationStatus(boolean status)
		{
		this.ShapeRotation.setVisible(status);
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public JSlider getShapeHeight()
		{
		return this.ShapeHeight;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setShapeHeight(JSlider shapeHeight)
		{
		this.ShapeHeight = shapeHeight;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
		    this.tbSettings = ToolBoxSettings.getInstance();

		    this.ShapeWidth = new JSlider(1, 200, 50);
		    this.ShapeHeight = new JSlider(1, 200, 50);
		    this.ShapeRotation = new JSlider(-180, 180, 0);

		    this.ShapeWidth.setFocusable(false);
		    this.ShapeHeight.setFocusable(false);
		    this.ShapeRotation.setFocusable(false);

		    this.tbSettings.setSelectedWidth(this.ShapeWidth.getValue());
		    this.tbSettings.setSelectedHeight(this.ShapeHeight.getValue());
		    this.tbSettings.setSelectedRotation(this.ShapeRotation.getValue());

		    Box mainBox = new Box(BoxLayout.X_AXIS);

			setPreferredSize(new Dimension(1, getHeight()));

			Box sizeBox = new Box(BoxLayout.Y_AXIS);
		    sizeBox.add(this.ShapeWidth);
		    sizeBox.add(Box.createHorizontalStrut(2));
		    sizeBox.add(this.ShapeHeight);

		    mainBox.add(sizeBox);

		    mainBox.add(this.ShapeRotation);

		    add(mainBox);
		}


	private void control()
		{
		this.ShapeWidth.addChangeListener(new ChangeListener()
			{
			@Override
			public void stateChanged(ChangeEvent e)
				{
				tbSettings.setSelectedWidth(ShapeWidth.getValue());
				ShapeWidth.setBorder(BorderFactory.createTitledBorder(updateShapeWidthSlider(ShapeWidth)));
				System.out.println("Width du shape is : " + ShapeWidth.getValue());
				}
			});

		this.ShapeHeight.addChangeListener(new ChangeListener()
			{
			@Override
			public void stateChanged(ChangeEvent e)
				{
				tbSettings.setSelectedHeight(ShapeHeight.getValue());
				ShapeHeight.setBorder(BorderFactory.createTitledBorder(updateShapeHeightSlider(ShapeHeight)));
				System.out.println("Height du shape is : " + ShapeHeight.getValue());
				}
			});

		this.ShapeRotation.addChangeListener(new ChangeListener()
			{
			@Override
			public void stateChanged(ChangeEvent e)
				{
				tbSettings.setSelectedRotation(ShapeRotation.getValue());
				ShapeRotation.setBorder(BorderFactory.createTitledBorder(updateShapeRotationSlider(ShapeRotation)));
				System.out.println("Rotation du shape is : " + ShapeRotation.getValue());
				}
			});
		}

	private void appearance()
		{
		this.ShapeWidth.setBorder(BorderFactory.createTitledBorder(updateShapeWidthSlider(this.ShapeWidth)));
		this.ShapeHeight.setBorder(BorderFactory.createTitledBorder(updateShapeHeightSlider(this.ShapeHeight)));
		this.ShapeRotation.setBorder(BorderFactory.createTitledBorder(updateShapeRotationSlider(this.ShapeRotation)));

		setBorder(BorderFactory.createTitledBorder("Shape Parameters"));
		}

	private String updateShapeWidthSlider(JSlider jslider)
		{
		return "Largeur du shape : " + jslider.getValue() + "/" + jslider.getMaximum();
		}

	private String updateShapeHeightSlider(JSlider jslider)
		{
		return "Hauteur du shape : " + jslider.getValue() + "/" + jslider.getMaximum();
		}

	private String updateShapeRotationSlider(JSlider jslider)
		{
		return "Rotation du shape : " + jslider.getValue() + "°";
		}


	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	private JSlider ShapeWidth;
	private JSlider ShapeHeight;
	private JSlider ShapeRotation;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

