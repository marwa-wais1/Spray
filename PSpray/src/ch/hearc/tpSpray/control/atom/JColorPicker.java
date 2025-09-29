
package ch.hearc.tpSpray.control.atom;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JPanel;

import ch.hearc.tpSpray.control.ToolBoxSettings;
import ch.hearc.tpSpray.z_tools.utils.ColorButton;

public class JColorPicker extends JPanel
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JColorPicker()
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
		this.tbSettings.setSelectedColor(Colors.RED.getColor());
	    setLayout(new GridLayout(2, 6));
	    createColorButtons();
	    setPreferredSize(new Dimension(200, getHeight()));
		}

	private void createColorButtons()
		{
		ColorButton[] colorButtons = new ColorButton[Colors.numberofColors()];
	    ColorButton[] lastSelected = new ColorButton[1];
	    int index = 0;
	    for (Colors color : Colors.values())
	    	{
	        colorButtons[index] = new ColorButton(15);
	        colorButtons[index].setBackground(color.getColor());
	        colorButtons[index].addActionListener(e ->
	        	{
	            if (lastSelected[0] != null)
	            	{
	                lastSelected[0].setText("");
	            	}

	            ColorButton currentButton = (ColorButton) e.getSource();
	            currentButton.setText("♦");

	            lastSelected[0] = currentButton;

	            Color selectedColor = color.getColor();
	            this.tbSettings.setSelectedColor(selectedColor);
	            System.out.println("Selected Color is : " + selectedColor);
	        	});
	        add(colorButtons[index]);
	        index++;
	    	}

	    colorButtons[0].setText("♦");
	    lastSelected[0] = colorButtons[0];

	    JButton colorChooserButton = new ColorButton("#");
        colorChooserButton.addActionListener(e ->
        	{
	   	    Color selectedColor = JColorChooser.showDialog(null, "Choose a color", Color.RED);
	   	    if (selectedColor != null)
	   	    	 {
	   	         this.tbSettings.setSelectedColor(selectedColor);
	   	         System.out.println("Selected Color is : " + selectedColor);

	             for (ColorButton colorButton : colorButtons)
	            	 {
	                 colorButton.setText("");
	            	 }
	             colorChooserButton.setBackground(selectedColor);
	   	    	 }
        	});
        add(colorChooserButton);
		}

	private void control()
		{
		}

	private void appearance()
		{
	    setBorder(BorderFactory.createTitledBorder("Color Picker"));
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

