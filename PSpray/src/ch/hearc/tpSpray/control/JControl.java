
package ch.hearc.tpSpray.control;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JRadioButton;

import ch.hearc.tpSpray.control.atom.JColorPicker;
import ch.hearc.tpSpray.control.atom.JGommeSelector;
import ch.hearc.tpSpray.control.atom.JShapeParameters;
import ch.hearc.tpSpray.control.atom.JShapeSelector;
import ch.hearc.tpSpray.control.atom.JSprayParameters;
import ch.hearc.tpSpray.control.atom.Shapes;

public class JControl extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JControl()
		{
		super(BoxLayout.X_AXIS);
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

	public JSprayParameters getjSprayParameters()
		{
		return this.jSprayParameters;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setjSprayParameters(JSprayParameters jSprayParameters)
		{
		this.jSprayParameters = jSprayParameters;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
		this.tbSettings = ToolBoxSettings.getInstance();

		this.tbSettings.setSelectedTool("Spray");

		modeBox = new Box(BoxLayout.Y_AXIS);

		this.sprayageButton = new JRadioButton("Spray 🖌");
		this.gommageButton = new JRadioButton("Gomme ⌫");

		modeButtonGroup = new ButtonGroup();

		this.sprayageButton.setSelected(true);
		this.sprayageButton.setFocusable(false);
		this.gommageButton.setFocusable(false);

		modeButtonGroup.add(sprayageButton);
		modeButtonGroup.add(gommageButton);

		this.jColorPicker = new JColorPicker();
		this.jSprayParameters = new JSprayParameters();
		this.jShapeParameters = new JShapeParameters();
		this.jShapeSelector = new JShapeSelector(this.jShapeParameters.getShapeHeight());

		this.jGommeSelector = new JGommeSelector();

		modeBox.add(this.sprayageButton);
		modeBox.add(Box.createHorizontalStrut(2));
		modeBox.add(this.gommageButton);

		this.add(modeBox, BorderLayout.WEST);

		this.add(jGommeSelector);
		this.add(jColorPicker);
		this.add(jShapeSelector);
		this.add(jSprayParameters);
		this.add(jShapeParameters);

		jGommeSelector.setVisible(false);

		}

	private void control()
		{
		this.sprayageButton.addActionListener(createActionListener("Spray"));
		this.gommageButton.addActionListener(createActionListener("Gomme"));
		this.jGommeSelector.getGsprayageButton().addActionListener(GcreateActionListener("Sprayage"));
		this.jGommeSelector.getGformeButton().addActionListener(GcreateActionListener("Forme"));
		this.jGommeSelector.getGnumeriqueButton().addActionListener(GcreateActionListener("Numerique"));
		}

	private ActionListener createActionListener(String mode)
		{
		return new ActionListener()
			{
			@Override
			public void actionPerformed(ActionEvent e)
				{
				tbSettings.setSelectedTool(mode);
				System.out.println("Selected Mode is : " + mode);
				if ("Spray".equals(mode))
					{
					jColorPicker.setVisible(true);
					jShapeSelector.setVisible(true);
					jSprayParameters.setVisible(true);
					jShapeParameters.setVisible(true);
					jShapeParameters.setRotationStatus(true);
					jGommeSelector.setVisible(false);
					}
				else
					{
					jColorPicker.setVisible(false);
					jShapeSelector.setVisible(false);
					jSprayParameters.setVisible(true);
					jShapeParameters.setVisible(true);
					jShapeParameters.setRotationStatus(false);
					jGommeSelector.setVisible(true);
					tbSettings.setSelectedShape(Shapes.ELLIPSE);
					jGommeSelector.getGsprayageButton().setSelected(true);
					jShapeSelector.getEllipseButton().setSelected(true);
					}
				}
			};
		}

	private ActionListener GcreateActionListener(String gmode)
		{
		return new ActionListener()
			{
			@Override
			public void actionPerformed(ActionEvent e)
				{
				if ("Numerique".equals(gmode))
					{
					tbSettings.setSelectedNumerique(!tbSettings.getSelectedNumerique());
					}
				else
					{
					tbSettings.setSelectedGomme(gmode);
					System.out.println("Selected Gommage Mode is : " + gmode);
					tbSettings.setSelectedShape(Shapes.ELLIPSE);
					jShapeSelector.getEllipseButton().setSelected(true);

					if ("Sprayage".equals(gmode))
						{
						jShapeSelector.setVisible(false);
						jSprayParameters.setVisible(true);
						jShapeParameters.setVisible(true);
						jShapeParameters.setRotationStatus(false);
						jGommeSelector.setVisible(true);
						}
					else if ("Forme".equals(gmode))
						{
						jShapeSelector.setVisible(true);
						jSprayParameters.setVisible(true);
						jShapeParameters.setVisible(true);
						jShapeParameters.setRotationStatus(true);
						jGommeSelector.setVisible(true);
						}
					}
				}
			};
		}

	private void appearance()
		{
		modeBox.setBorder(BorderFactory.createTitledBorder("Mode"));
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	Box modeBox;

	// Sub Instances
	private ButtonGroup modeButtonGroup;
	private JRadioButton sprayageButton;
	private JRadioButton gommageButton;
	private JColorPicker jColorPicker;
	private JShapeSelector jShapeSelector;
	private JSprayParameters jSprayParameters;
	private JShapeParameters jShapeParameters;

	private JGommeSelector jGommeSelector;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;
	}

