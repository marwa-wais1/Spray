
package ch.hearc.tpSpray.z_tools.utils;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JButton;

public class ColorButton extends JButton
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public ColorButton()
    	{
    	super();
	    Dimension size = getPreferredSize();
	    size.width = size.height = Math.max(size.width, size.height);
	    setPreferredSize(size);
	    setContentAreaFilled(false);
	    setFocusPainted(false);
		}

	public ColorButton(String text)
    	{
    	super();
	    Dimension size = getPreferredSize();
	    size.width = size.height = Math.max(size.width, size.height);
	    setPreferredSize(size);
	    setContentAreaFilled(false);
	    setText(text);
	    setFocusPainted(false);
		}

	public ColorButton(Integer radius)
    	{
    	super();
	    Dimension size = getPreferredSize();
	    size.width = size.height = radius;
	    setPreferredSize(size);
	    setContentAreaFilled(false);
	    setFocusPainted(false);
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

	@Override
	protected void paintComponent(Graphics g)
		{
	    if (getModel().isArmed())
	    	{
	        g.setColor(Color.lightGray);
	    	} else
	    	{
	        g.setColor(getBackground());
	    	}
    	g.fillOval(0, 0, getSize().width - 1, getSize().height - 1);
    	super.paintComponent(g);
		}

	@Override
	protected void paintBorder(Graphics g)
		{
	    g.setColor(getForeground());
	    g.drawOval(0, 0, getSize().width - 1, getSize().height - 1);
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	}

