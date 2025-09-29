
package ch.hearc.tpSpray.control.atom;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;

import ch.hearc.tpSpray.control.ToolBoxSettings;
import ch.hearc.tpSpray.z_tools.utils.Spray;

public class JExportImportCSV extends JPanel
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JExportImportCSV()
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

	public JCheckBox getDSButton()
		{
		return this.DSButton;
		}

	public JCheckBox getLabelizedButton()
		{
		return this.LabelizedButton;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setDSButton(JCheckBox dSButton)
		{
		this.DSButton = dSButton;
		}

	public void setLabelizedButton(JCheckBox labelizedButton)
		{
		this.LabelizedButton = labelizedButton;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
			this.tbSettings = ToolBoxSettings.getInstance();

			this.DSButton = new JCheckBox("DataScience Mode");
			this.LabelizedButton = new JCheckBox("Labelized");

			this.tbSettings.setSelectedLabelized(false);
		    this.tbSettings.setSelectedDataScMode(false);

		    Box mainBox = new Box(BoxLayout.X_AXIS);
		    Box DSBox = new Box(BoxLayout.Y_AXIS);

		    this.DSButton.setSelected(false);
		    this.DSButton.setFocusable(false);
		    this.LabelizedButton.setFocusable(false);

		    this.LabelizedButton.setSelected(false);

		    this.LabelizedButton.setEnabled(false);


		    setPreferredSize(new Dimension(1, getHeight()));

		    DSBox.add(this.DSButton);
		    DSBox.add(Box.createHorizontalStrut(5));
		    DSBox.add(this.LabelizedButton);

		    mainBox.add(DSBox);

		    this.exportButton = new JButton("Export2CSV");
		    this.exportButton.setFocusable(false);
		    mainBox.add(Box.createRigidArea(new Dimension(20, 10)));
		    mainBox.add(this.exportButton);
		    mainBox.add(Box.createRigidArea(new Dimension(10, 10)));

		    this.importButton = new JButton("ImportCSV");
		    this.importButton.setFocusable(false);

		    mainBox.add(Box.createRigidArea(new Dimension(10, 10)));
		    mainBox.add(this.importButton);
		    mainBox.add(Box.createRigidArea(new Dimension(10, 10)));

		    add(mainBox);
		}

	private void control()
		{
		this.exportButton.addActionListener(createActionListener("Export"));
		this.importButton.addActionListener(createActionListener("Import"));
		}

	private void appearance()
		{
		setBorder(BorderFactory.createTitledBorder("CSV Export / Import"));
		}

	private ActionListener createActionListener(String mode)
		{
		return new ActionListener()
			{
			@Override
			public void actionPerformed(ActionEvent e)
				{
				try
					{
					if ("Export".equals(mode))
						{
						if (tbSettings.getSelectedDataScMode())
							{
							if (tbSettings.getSelectedLabelized())
								{
								Export2CSV("DataScience");
								}
							else
								{
								Export2CSV("NotLabelized");
								}
							}
						else
							{
							Export2CSV("Dessin");
							}
						}
					else if ("Import".equals(mode))
						{
						tbSettings.setSelectedLabelized(!tbSettings.getSelectedLabelized());
						ImportFromCSV();
						}
					}
				catch (IOException e1)
					{
					e1.printStackTrace();
					}
				}
			};
		}

	public void Export2CSV(String mode) throws IOException
		{
		String filename;

		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));
		int result = fileChooser.showSaveDialog(JExportImportCSV.this);
		if (result == JFileChooser.APPROVE_OPTION)
			{
			filename = fileChooser.getSelectedFile().getPath();
			if (!filename.toLowerCase().endsWith(".csv"))
				{
				filename += ".csv";
				}
			}
		else
			{
			return;
			}

		FileWriter fw = new FileWriter(filename);
		BufferedWriter bw = new BufferedWriter(fw);
		if ("Dessin".equals(mode))
			{
			bw.write("X, Y, Rayon, Rouge, Vert, Bleu");
			bw.write("\n");
			for(Spray spray : this.tbSettings.getjDessin().getG2dDessin().getSprayList())
				{
				bw.write(spray.getPoint().x + ", " + spray.getPoint().y + ", " + spray.getRayon() + ", " + spray.getColor().getRed() + ", " + spray.getColor().getGreen() + ", " + spray.getColor().getBlue());
				bw.write("\n");
				}
			}
		else if ("DataScience".equals(mode))
			{
			bw.write("X, Y, Rouge, Vert, Bleu");
			bw.write("\n");
			for(Spray spray : this.tbSettings.getjDessin().getG2dDessin().getSprayList())
				{
				bw.write(spray.getPoint().x + ", " + spray.getPoint().y + ", " + spray.getColor().getRed() + ", " + spray.getColor().getGreen() + ", " + spray.getColor().getBlue());
				bw.write("\n");
				}
			}
		else if ("NotLabelized".equals(mode))
			{
			bw.write("X, Y");
			bw.write("\n");
			for(Spray spray : this.tbSettings.getjDessin().getG2dDessin().getSprayList())
				{
				bw.write(spray.getPoint().x + ", " + spray.getPoint().y);
				bw.write("\n");
				}
			}

		bw.close();
		fw.close();
		}

	public void ImportFromCSV() throws IOException
		{
		// TODO: Implement Import From CSV Checking The contents to determine what to do!
		String filename;

		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));
		int result = fileChooser.showOpenDialog(JExportImportCSV.this);
		if (result == JFileChooser.APPROVE_OPTION)
			{
		    filename = fileChooser.getSelectedFile().getPath();
		    if (!filename.toLowerCase().endsWith(".csv"))
		    	{
		        JOptionPane.showMessageDialog(null, "Selected file is not a CSV file.", "Error", JOptionPane.ERROR_MESSAGE);
		        return;
		    	}
			}
		else
			{
			return;
			}


		FileReader fd = new FileReader(filename);
		BufferedReader bd = new BufferedReader(fd);

		String firstline = bd.readLine();
		String[] tabStringsValue = firstline.split(",");

		String line;
		if (Arrays.toString(tabStringsValue).equals("[X,  Y,  Rayon,  Rouge,  Vert,  Bleu]"))
			{
		    while ((line = bd.readLine()) != null)
		    	{
		    	String[] values = line.replaceAll("\\s", "").split(",");
		        this.tbSettings.getjDessin().getG2dDessin().getSprayList().add(new Spray(new Point(Integer.parseInt(values[0]), Integer.parseInt(values[1])), Integer.parseInt(values[2]), new Color(Integer.parseInt(values[3]), Integer.parseInt(values[4]), Integer.parseInt(values[5]))));
		        this.tbSettings.getjDessin().getG2dDessin().getjComponent().repaint();
		    	}
			}
		else if (Arrays.toString(tabStringsValue).equals("[X,  Y,  Rouge,  Vert,  Bleu]"))
			{
			while ((line = bd.readLine()) != null)
		    	{
		    	String[] values = line.replaceAll("\\s", "").split(",");
		        this.tbSettings.getjDessin().getG2dDessin().getSprayList().add(new Spray(new Point(Integer.parseInt(values[0]), Integer.parseInt(values[1])), 5, new Color(Integer.parseInt(values[2]), Integer.parseInt(values[3]), Integer.parseInt(values[4]))));
		        this.tbSettings.getjDessin().getG2dDessin().getjComponent().repaint();
		    	}
			}
		else if (Arrays.toString(tabStringsValue).equals("[X,  Y]"))
			{
			while ((line = bd.readLine()) != null)
		    	{
		    	String[] values = line.replaceAll("\\s", "").split(",");
		        this.tbSettings.getjDessin().getG2dDessin().getSprayList().add(new Spray(new Point(Integer.parseInt(values[0]), Integer.parseInt(values[1])), 5, new Color(125, 125, 125)));
		        this.tbSettings.getjDessin().getG2dDessin().getjComponent().repaint();
		    	}
			}

		bd.close();
		fd.close();
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	private JCheckBox DSButton;
	private JCheckBox LabelizedButton;

	private JButton exportButton;

	private JButton importButton;

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

