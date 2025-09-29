
package ch.hearc.tpSpray.control.atom;

import java.awt.Color;

public enum Colors
	{

	RED(Color.RED),
	GREEN(Color.GREEN),
	BLUE(Color.BLUE),
	YELLOW(Color.YELLOW),
	CYAN(Color.CYAN),
	MAGENTA(Color.MAGENTA),
	ORANGE(Color.ORANGE),
	PINK(Color.PINK),
	BLACK(Color.BLACK),
	WHITE(Color.WHITE),
	GRAY(Color.GRAY),
	LIGHT_GRAY(Color.LIGHT_GRAY),
	PURPLE(new Color(128, 0, 128)),
	TEAL(new Color(0, 128, 128)),
	DARK_GRAY(Color.DARK_GRAY),
	DARK_RED(new Color(139, 0, 0)),
	LIGHT_BLUE(new Color(173, 216, 230)),
	BROWN(new Color(165, 42, 42)),
	ROSE(new Color(255, 0, 127)),
	LIME(new Color(0, 255, 0)),
	LIGHT_YELLOW(new Color(255, 255, 153));

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	private Colors(Color color)
		{
		this.color = color;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	public static int numberofColors()
		{
		return Colors.values().length;
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public Color getColor()
		{
		return this.color;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Attributs Private						*|
	\*------------------------------------------------------------------*/

	private Color color;

	}
