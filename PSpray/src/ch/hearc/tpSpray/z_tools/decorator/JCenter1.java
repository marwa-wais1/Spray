
package ch.hearc.tpSpray.z_tools.decorator;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;

/**
 * idem JCenter , autre implementation
 */
public class JCenter1 extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructeurs							*|
	\*------------------------------------------------------------------*/

	public JCenter1(JComponent jcomponent)
		{
		super(BoxLayout.Y_AXIS);

		this.component = jcomponent;

		geometry();
		control();
		appearance();
		}

	/*------------------------------------------------------------------*\
	|*							Methodes Public							*|
	\*------------------------------------------------------------------*/

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Methodes Private						*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
		Box boxH = Box.createHorizontalBox();

		boxH.add(Box.createHorizontalGlue());
		boxH.add(this.component);
		boxH.add(Box.createHorizontalGlue());

		add(Box.createVerticalGlue());
		add(boxH);
		add(Box.createVerticalGlue());
		}

	private void control()
		{
		// rien
		}

	private void appearance()
		{
		// rien
		}

	/*------------------------------------------------------------------*\
	|*							Attributs Private						*|
	\*------------------------------------------------------------------*/

	//Input
	private JComponent component;
	}
