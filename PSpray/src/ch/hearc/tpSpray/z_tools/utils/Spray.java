
package ch.hearc.tpSpray.z_tools.utils;

import java.awt.Color;
import java.awt.Point;

// X, Y, Rayon, R, G, B

public class Spray
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public Spray()
		{
		this.point = new Point(0, 0);
		this.rayon = 1;
		this.color = new Color(125, 125, 125);
		}

	public Spray(Point point, Integer rayon, Color color)
		{
		this.point = point;
		this.rayon = rayon;
		this.color = color;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public Point getPoint()
		{
		return this.point;
		}

	public Integer getRayon()
		{
		return this.rayon;
		}

	public Color getColor()
		{
		return this.color;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setPoint(Point point)
		{
		this.point = point;
		}

	public void setRayon(Integer rayon)
		{
		this.rayon = rayon;
		}

	public void setColor(Color color)
		{
		this.color = color;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// Inputs
	private Point point;
	private Integer rayon;
	private Color color;

	}

