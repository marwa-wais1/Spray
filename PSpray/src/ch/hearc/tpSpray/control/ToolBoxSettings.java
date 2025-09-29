
package ch.hearc.tpSpray.control;

import java.awt.Color;
import java.awt.Shape;

import ch.hearc.tpSpray.control.atom.Shapes;
import ch.hearc.tpSpray.display.JDessin;

public class ToolBoxSettings
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	// Singleton Design Pattern
	private ToolBoxSettings()
		{
		this.selectedShape = Shapes.RECTANGLE;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	// Singleton Design Pattern
	public static ToolBoxSettings getInstance()
		{
			if (instance == null)
				{
				instance = new ToolBoxSettings();
				}
			return instance;
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public String getSelectedTool()
		{
		return this.selectedTool;
		}

	public String getSelectedGomme()
		{
			return selectedGomme;
		}

	public Boolean getSelectedNumerique()
		{
		return this.selectedNumerique;
		}

	public Color getSelectedColor()
		{
		return selectedColor;
		}

	public int getSelectedHeight()
		{
		return this.selectedHeight;
		}

	public int getSelectedWidth()
		{
		return this.selectedWidth;
		}

	public int getSelectedRotation()
		{
			return selectedRotation;
		}

	public int getSelectedGoutteletteNumber()
		{
			return selectedGoutteletteNumber;
		}

	public int getSelectedGoutteletteRayon()
		{
			return selectedGoutteletteRayon;
		}

	public Shape getSelectedShape()
		{
		return selectedShape.getShape();
		}

	public JDessin getjDessin()
		{
			return jDessin;
		}

	public boolean getSelectedDataScMode()
		{
		return this.selectedDataScMode;
		}

	public boolean getSelectedLabelized()
		{
		return this.selectedLabelized;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setSelectedTool(String selectedTool)
		{
		this.selectedTool = selectedTool;
		}

	public void setSelectedGomme(String selectedGomme)
		{
			this.selectedGomme = selectedGomme;
		}

	public void setSelectedNumerique(Boolean selectedNumerique)
		{
		this.selectedNumerique = selectedNumerique;
		}

	public void setSelectedColor(Color color)
		{
		this.selectedColor = color;
		}

	public void setSelectedHeight(int selectedHeight)
		{
		this.selectedHeight = selectedHeight;
		}

	public void setSelectedWidth(int selectedWidth)
		{
		this.selectedWidth = selectedWidth;
		}

	public void setSelectedRotation(int selectedRotation)
		{
			this.selectedRotation = selectedRotation;
		}

	public void setSelectedGoutteletteNumber(int selectedGoutteletteNumber)
		{
			this.selectedGoutteletteNumber = selectedGoutteletteNumber;
		}

	public void setSelectedGoutteletteRayon(int selectedGoutteletteRayon)
		{
			this.selectedGoutteletteRayon = selectedGoutteletteRayon;
		}

	public void setSelectedShape(Shapes selectedShape)
		{
		this.selectedShape = selectedShape;
		}

	public void setjDessin(JDessin jDessin)
		{
			this.jDessin = jDessin;
		}

	public void setSelectedDataScMode(boolean selectedDataScMode)
		{
		this.selectedDataScMode = selectedDataScMode;
		}

	public void setSelectedLabelized(boolean selectedLabelized)
		{
		this.selectedLabelized = selectedLabelized;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// JDessin Instance
	private JDessin jDessin;

	// Instance Singleton Design Pattern
	private static ToolBoxSettings instance;

	// Settings
	private String selectedTool;
	private String selectedGomme;
	private Boolean selectedNumerique;
	private Color selectedColor;
	private int selectedHeight;
	private int selectedWidth;
	private int selectedRotation;
	private int selectedGoutteletteNumber;
	private int selectedGoutteletteRayon;
	private Shapes selectedShape;
	private boolean selectedDataScMode;
	private boolean selectedLabelized;

	}

