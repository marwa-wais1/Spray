
package ch.hearc.tpSpray;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.image.ImageObserver;

import javax.swing.JPanel;

import ch.hearc.tpSpray.control.JBottomControl;
import ch.hearc.tpSpray.control.JControl;
import ch.hearc.tpSpray.control.ToolBoxSettings;
import ch.hearc.tpSpray.display.JDessin;

public class JFrameSpray extends JPanel
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JFrameSpray()
		{
		geometry();
		control();
		appearance();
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

	private void geometry()
		{
		this.tbSettings = ToolBoxSettings.getInstance();
		this.jControl = new JControl();
		this.jDessin = new JDessin();
		this.jBottomControl = new JBottomControl(this.jControl);

		tbSettings.setjDessin(this.jDessin);

        jControl.setPreferredSize(new Dimension(ImageObserver.WIDTH, 110));
        jBottomControl.setPreferredSize(new Dimension(ImageObserver.WIDTH, 100));

        // Set the layout of the frame
        this.setLayout(new BorderLayout());


        // Add jControl to the top with a specific height
        this.add(jControl, BorderLayout.NORTH);
        this.add(jDessin, BorderLayout.CENTER);
        this.add(jBottomControl, BorderLayout.SOUTH);
		}

	private void control()
		{
		}

	private void appearance()
		{
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// Top ToolBox
	private JControl jControl;

	// Bottom Controls
	private JBottomControl jBottomControl;

	// Canva Area
	private JDessin jDessin;

	// Instance Singleton Design Pattern
	private ToolBoxSettings tbSettings;

	}

