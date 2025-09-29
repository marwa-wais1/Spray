
package ch.hearc.tpSpray.control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import ch.hearc.tpSpray.control.atom.JExportImportCSV;
import ch.hearc.tpSpray.display.G2DDessin;
import ch.hearc.tpSpray.z_tools.Threads;
import ch.hearc.tpSpray.z_tools.utils.Spray;

public class JBottomControl extends Box
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JBottomControl(JControl jControl)
		{
		super(BoxLayout.X_AXIS);
		geometry(jControl);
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

	private void geometry(JControl jControl)
		{
		this.tbSettings = ToolBoxSettings.getInstance();
		this.jControl = jControl;

		this.jExportImportCSV = new JExportImportCSV();
		this.animateButton = new JButton("Animate");
		this.clearButton = new JButton("Clear");

		this.clearButton.setFocusable(false);

		add(this.jExportImportCSV);
		add(this.animateButton);
		add(this.clearButton);
		}

	private void control()
		{
		this.jExportImportCSV.getDSButton().addActionListener(createActionListener("DS"));
		this.jExportImportCSV.getLabelizedButton().addActionListener(createActionListener("Labelize"));
		this.animateButton.addActionListener(createActionListener("Animate"));
		this.clearButton.addActionListener(createActionListener("Clear"));
		}

	private void appearance()
		{
		}

	private ActionListener createActionListener(String mode)
		{
		return new ActionListener()
			{
			@Override
			public void actionPerformed(ActionEvent e)
				{
				if ("DS".equals(mode))
					{
					tbSettings.setSelectedDataScMode(!tbSettings.getSelectedDataScMode());
					jControl.getjSprayParameters().DSMode(tbSettings.getSelectedDataScMode());
					jExportImportCSV.getLabelizedButton().setEnabled(tbSettings.getSelectedDataScMode());
					}
				else if ("Labelize".equals(mode))
					{
					tbSettings.setSelectedLabelized(!tbSettings.getSelectedLabelized());
					System.out.println(tbSettings.getSelectedLabelized());
					}
				else if ("Animate".equals(mode))
					{
					new Thread(() ->
						{
				        G2DDessin g2dDessin = tbSettings.getjDessin().getG2dDessin();
				        List<Spray> historicalPoint = new ArrayList<>(g2dDessin.getSprayList());
				        g2dDessin.clear();

				        for (Spray point : historicalPoint)
				        	{
				            SwingUtilities.invokeLater(() ->
				            	{
				                g2dDessin.getSprayList().add(point);
				                g2dDessin.getjComponent().repaint();
				            	});
				            Threads.sleepMS(10);
				        	}
				    	}).start();
					}
				else if ("Clear".equals(mode))
					{
					tbSettings.getjDessin().getG2dDessin().clear();
					}
				}
			};
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	private JExportImportCSV jExportImportCSV;
	private JButton animateButton;
	private JButton clearButton;

	private JControl jControl;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

