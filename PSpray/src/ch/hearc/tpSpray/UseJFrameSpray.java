
package ch.hearc.tpSpray;

import com.formdev.flatlaf.themes.FlatMacLightLaf;

import ch.hearc.tpSpray.z_tools.decorator.JFrameBaseline;

public class UseJFrameSpray
	{

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	public static void main(String[] args)
		{
		main();
		}

	public static void main()
		{
		FlatMacLightLaf.setup();
		new JFrameBaseline(new JFrameSpray(), "TP Spray");
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	}
