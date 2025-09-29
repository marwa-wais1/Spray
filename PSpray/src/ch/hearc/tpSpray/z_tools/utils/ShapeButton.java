
package ch.hearc.tpSpray.z_tools.utils;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JToggleButton;

public class ShapeButton extends JToggleButton
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public ShapeButton(String text)
		{
	    super(text);

	    int size = 50;

	    setFont(new Font("Serif", Font.PLAIN, 24));
	    Dimension dimension = new Dimension(size, size);
	    setPreferredSize(dimension);
	    setMaximumSize(dimension);
	    setMinimumSize(dimension);

	    setMargin(new Insets(0, 0, 0, 0));

	    setFocusable(false);
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	}

