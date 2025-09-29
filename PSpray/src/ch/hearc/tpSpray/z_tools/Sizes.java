
package ch.hearc.tpSpray.z_tools;

import java.awt.Dimension;

import javax.swing.JComponent;

public class Sizes
	{

	/*------------------------------------------------------------------*\
	|*							Methodes Public							*|
	\*------------------------------------------------------------------*/

	public static void setH(JComponent jcomponent, int h)
		{
		jcomponent.setMinimumSize(new Dimension(jcomponent.getMinimumSize().width, h));
		jcomponent.setMaximumSize(new Dimension(jcomponent.getMaximumSize().width, h));
		jcomponent.setPreferredSize(new Dimension(jcomponent.getPreferredSize().width, h));
		}

	public static void setW(JComponent jcomponent, int w)
		{
		jcomponent.setMinimumSize(new Dimension(w, jcomponent.getMinimumSize().height));
		jcomponent.setMaximumSize(new Dimension(w, jcomponent.getMaximumSize().height));
		jcomponent.setPreferredSize(new Dimension(w, jcomponent.getPreferredSize().height));
		}

	/*------------------------------------------------------------------*\
	|*							Methodes Private						*|
	\*------------------------------------------------------------------*/

	}
