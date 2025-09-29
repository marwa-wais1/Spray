
package ch.hearc.tpSpray.control.atom;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;

import ch.hearc.tpSpray.control.ToolBoxSettings;

public class JGommeSelector extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JGommeSelector()
		{
		super(BoxLayout.Y_AXIS);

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

	public JRadioButton getGsprayageButton()
		{
		return this.gsprayageButton;
		}


	public JRadioButton getGformeButton()
		{
		return this.gformeButton;
		}


	public JCheckBox getGnumeriqueButton()
		{
		return this.gnumeriqueButton;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setGsprayageButton(JRadioButton gsprayageButton)
		{
		this.gsprayageButton = gsprayageButton;
		}


	public void setGformeButton(JRadioButton gformeButton)
		{
		this.gformeButton = gformeButton;
		}


	public void setGnumeriqueButton(JCheckBox gnumeriqueButton)
		{
		this.gnumeriqueButton = gnumeriqueButton;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
			this.tbSettings = ToolBoxSettings.getInstance();

			this.gsprayageButton = new JRadioButton("Gommage par Sprayage");
			this.gformeButton = new JRadioButton("Gommage par Forme");
			this.gnumeriqueButton = new JCheckBox("Gommage Numerique");

		    this.tbSettings.setSelectedGomme("Sprayage");
		    this.tbSettings.setSelectedNumerique(true);

			ButtonGroup modeButtonGroup = new ButtonGroup();

			this.gnumeriqueButton.setSelected(true);

			this.gsprayageButton.setSelected(true);
			this.gsprayageButton.setFocusable(false);
			this.gformeButton.setFocusable(false);
			this.gnumeriqueButton.setFocusable(false);

			modeButtonGroup.add(gsprayageButton);
			modeButtonGroup.add(gformeButton);

			setPreferredSize(new Dimension(200, getHeight()));

			add(this.gsprayageButton);
			add(this.gformeButton);
			add(this.gnumeriqueButton);
		}


	private void control()
		{
		}

	private void appearance()
		{
		setBorder(BorderFactory.createTitledBorder("Gomme Mode"));
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	private JRadioButton gsprayageButton;
	private JRadioButton gformeButton;

	private JCheckBox gnumeriqueButton;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

