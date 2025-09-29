
package ch.hearc.tpSpray.z_tools.decorator;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;

public class JFrameBaseline extends JFrame
	{

	/*------------------------------------------------------------------*\
	|*							Constructeurs							*|
	\*------------------------------------------------------------------*/

	public JFrameBaseline(JComponent jComponent, String title, ImageIcon imageIcon)
		{
		this.jComponent = jComponent;
		this.image = imageIcon;

		geometrie();
		controle();
		apparence(title);
		}

	public JFrameBaseline(JComponent jComponent, String title)
		{
		this(jComponent, title, null);
		}

	public JFrameBaseline(JComponent jComponent)
		{
		this(jComponent, "Cours Java");
		}

	/*------------------------------------------------------------------*\
	|*							Methodes Public							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Methodes Private						*|
	\*------------------------------------------------------------------*/

	private void geometrie()
		{
		add(this.jComponent);
		}

	private void controle()
		{
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		}

	private void apparence(String title)
		{
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int w = (int)(screenSize.width * 0.75);
		int h = (int)(screenSize.height * 0.75);

		if (this.image != null)
			{
			setIconImage(this.image.getImage());
			}

		setUndecorated(false);
		setTitle(title);
		setSize(w, h);
		setLocationRelativeTo(null); // centrer
		setVisible(true);
		}

	/*------------------------------------------------------------------*\
	|*							Attributs Private						*|
	\*------------------------------------------------------------------*/

	// input
	private JComponent jComponent;
	private ImageIcon image;
	}
