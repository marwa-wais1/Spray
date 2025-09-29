
package ch.hearc.tpSpray.display;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import javax.swing.JPanel;

public class JDessin extends JPanel
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public JDessin()
		{
		this.g2DDessin = new G2DDessin(this);

		geometry();
		control();
		appearance();
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	@Override
	protected void paintComponent(Graphics g)
		{
		super.paintComponent(g);

		Graphics2D g2D = (Graphics2D)g;

		AffineTransform transform = g2D.getTransform();
		Color color = g2D.getColor();
		Font font = g2D.getFont();

		this.g2DDessin.draw(g2D, this.getWidth(), this.getHeight());

		g2D.setFont(font);
		g2D.setColor(color);
		g2D.setTransform(transform);
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public G2DDessin getG2dDessin()
		{
		return this.g2DDessin;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setG2dDessin(G2DDessin g2dDessin)
		{
		this.g2DDessin = g2dDessin;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void geometry()
		{
		}

	private void control()
		{
		}

	private void appearance()
		{
		setBackground(Color.WHITE);
		setVisible(true);
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// Tools
	private G2DDessin g2DDessin;

	}

