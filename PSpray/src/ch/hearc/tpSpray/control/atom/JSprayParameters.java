
package ch.hearc.tpSpray.control.atom;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import ch.hearc.tpSpray.control.ToolBoxSettings;

public class JSprayParameters extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JSprayParameters()
		{
		super(BoxLayout.Y_AXIS);

		geometry();
		control();
		appearance();
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	public void DSMode(boolean status)
		{
		if (status)
			{
			this.GoutteletteRayon.setValue(5);
			this.GoutteletteRayon.setEnabled(!status);
			}
		else
			{
			this.GoutteletteRayon.setValue(10);
			this.GoutteletteRayon.setEnabled(!status);
			}
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
		this.GoutteletteRayon = new JSlider(1, 100, 20);
		this.GoutteletteNumber = new JSlider(1, 100, 20);

		this.GoutteletteRayon.setFocusable(false);
		this.GoutteletteNumber.setFocusable(false);

		this.tbSettings = ToolBoxSettings.getInstance();
		tbSettings.setSelectedGoutteletteRayon(this.GoutteletteRayon.getValue());
		tbSettings.setSelectedGoutteletteNumber(this.GoutteletteNumber.getValue());

		setPreferredSize(new Dimension(25, getHeight()));

		add(this.GoutteletteRayon);
		add(Box.createHorizontalStrut(2));
		add(this.GoutteletteNumber);
		}

	private void control()
		{
		this.GoutteletteRayon.addChangeListener(new ChangeListener()
			{
			@Override
			public void stateChanged(ChangeEvent e)
				{
				tbSettings.setSelectedGoutteletteRayon(GoutteletteRayon.getValue());
				GoutteletteRayon.setBorder(BorderFactory.createTitledBorder(updateGoutteletteRayonSlider(GoutteletteRayon)));
				System.out.println("Gouttelette Rayon is : " + GoutteletteRayon.getValue());
				}
			});

		this.GoutteletteNumber.addChangeListener(new ChangeListener()
			{
			@Override
			public void stateChanged(ChangeEvent e)
				{
				tbSettings.setSelectedGoutteletteNumber(GoutteletteNumber.getValue());
				GoutteletteNumber.setBorder(BorderFactory.createTitledBorder(updateGoutteletteNumberSlider(GoutteletteNumber)));
				System.out.println("Gouttelette Number is : " + GoutteletteNumber.getValue());
				}
			});
		}


	private void appearance()
		{
		this.GoutteletteRayon.setBorder(BorderFactory.createTitledBorder(updateGoutteletteRayonSlider(this.GoutteletteRayon)));
		this.GoutteletteNumber.setBorder(BorderFactory.createTitledBorder(updateGoutteletteNumberSlider(this.GoutteletteNumber)));

		setBorder(BorderFactory.createTitledBorder("Spray Parameters"));
		}

	private String updateGoutteletteRayonSlider(JSlider jslider)
		{
		return "Rayon de la gouttelette : " + jslider.getValue() + "/" + jslider.getMaximum();
		}

	private String updateGoutteletteNumberSlider(JSlider jslider)
		{
		return "Nombre de gouttelettes : " + jslider.getValue() + "/" + jslider.getMaximum();
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	private JSlider GoutteletteRayon;
	private JSlider GoutteletteNumber;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

