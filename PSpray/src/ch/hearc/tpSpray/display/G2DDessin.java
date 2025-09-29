
package ch.hearc.tpSpray.display;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Shape;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JComponent;

import ch.hearc.tpSpray.control.ToolBoxSettings;
import ch.hearc.tpSpray.control.atom.Colors;
import ch.hearc.tpSpray.control.atom.Shapes;
import ch.hearc.tpSpray.z_tools.dessin.Dessin_I;
import ch.hearc.tpSpray.z_tools.utils.Spray;

public class G2DDessin implements Dessin_I
	{

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	public G2DDessin(JComponent jComponent)
		{
		// Input
		this.jComponent = jComponent;

		// Parameters
		this.tbSettings = ToolBoxSettings.getInstance();
		this.random = new Random();

		// Tools
		this.SprayList = new ArrayList<Spray>();
		this.phantomSprayList = new ArrayList<Spray>();
		control();
		this.lastPoint = new Point(0, 0);
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	@Override
	public void draw(Graphics2D g2d, int w, int h)
		{
		// Real Spray Points
		for(Spray spray : this.SprayList)
			{
			g2d.setColor(spray.getColor());

			Point point = spray.getPoint();
	        int rayon = spray.getRayon();

			g2d.fill(new Ellipse2D.Double(point.x - rayon, point.y - rayon, rayon * 2, rayon * 2));
			}

		// Phantom Spray Points
		Color phantomColor = Colors.GRAY.getColor();
		for(Spray phantomSpray : this.phantomSprayList)
			{
			g2d.setColor(phantomColor);

			Point point = phantomSpray.getPoint();
	        int rayon = phantomSpray.getRayon();

			g2d.fill(new Ellipse2D.Double(point.x - rayon, point.y - rayon, rayon * 2, rayon * 2));
			}
		System.out.println("Spray List Size is : " + SprayList.size());
		}

	public void gommageNumerique(int xmin, int xmax, int ymin, int ymax)
		{
	    double threshold = 0.75;
	    for (int i = 0; i < SprayList.size(); i++)
	    	{
	        Spray sprayA = SprayList.get(i);
	        if (sprayA.getPoint().x >= xmin && sprayA.getPoint().x <= xmax && sprayA.getPoint().y >= ymin && sprayA.getPoint().y <= ymax)
	        	{
	            for (int j = i + 1; j < SprayList.size(); j++)
	            	{
	                Spray sprayB = SprayList.get(j);
	                double distance = Math.sqrt(Math.pow(sprayA.getPoint().x - sprayB.getPoint().x, 2) + Math.pow(sprayA.getPoint().y - sprayB.getPoint().y, 2));
	                if (distance <= threshold * (sprayA.getRayon() + sprayB.getRayon()) && sprayB.getColor().equals(Color.WHITE))
	                	{
	                    // Enlever les deux points
	                    SprayList.remove(sprayA);
	                    SprayList.remove(sprayB);
	                    i--;
	                    break;
	                	}
	            	}
	        	}
	    	}
		}


	// Clear
	public void clear()
		{
		this.SprayList.clear();
		jComponent.repaint();
		}

	// Sprayage Phantom
	public void phantomSpray(Point point)
		{
		    this.phantomSprayList.clear();
		    int rayonGouttelette = this.tbSettings.getSelectedGoutteletteRayon();
		    int width = this.tbSettings.getSelectedWidth();
		    int height = this.tbSettings.getSelectedHeight();
		    int xMax = point.x + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
		    int xMin = point.x - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;
		    int yMax = point.y + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
		    int yMin = point.y - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;

			int shapeRotation = this.tbSettings.getSelectedRotation();
		    Shape shape = this.tbSettings.getSelectedShape();

			if (shapeRotation != 0 )
				{
				shape = Shapes.getRotatedShape(shape, shapeRotation);
				}

		    for (int x = xMin; x <= xMax; x++)
		    	{
		        for (int y = yMin; y <= yMax; y++)
		        	{
		            Point p = new Point(x, y);
		            // Est que le point est situees au perimetre du shape ?
		            if (shape.contains(p) && (!shape.contains(p.x + 1, p.y) || !shape.contains(p.x - 1, p.y) || !shape.contains(p.x, p.y + 1) || !shape.contains(p.x, p.y - 1)))
		            {
		                this.phantomSprayList.add(new Spray(p, 2, Colors.GRAY.getColor()));
		                System.out.println("Phantom : Point X = " + p.x + " Y = " + p.y);
		            }
		        	}
		    	}
		    this.lastPoint = point;
		}

	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public List<Spray> getSprayList()
		{
		return this.SprayList;
		}

	public JComponent getjComponent()
		{
		return this.jComponent;
		}

	public Point getLastPoint()
		{
		return this.lastPoint;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setSprayList(List<Spray> sprayList)
		{
		this.SprayList = sprayList;
		}

	public void setjComponent(JComponent jComponent)
		{
		this.jComponent = jComponent;
		}

	public void setLastPoint(Point lastPoint)
		{
		this.lastPoint = lastPoint;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	private void control()
		{
		this.jComponent.addMouseListener(createMouseListener());
		this.jComponent.addMouseMotionListener(createMouseMotionListener());
		}

	private MouseListener createMouseListener()
		{
		return new MouseAdapter()
			{
			@Override
			public void mousePressed(MouseEvent e)
				{
				Point point = e.getPoint(); // X, Y
				int width = tbSettings.getSelectedWidth();
				Shapes.setShape(point.x - width / 2, point.y - tbSettings.getSelectedHeight() / 2, width, tbSettings.getSelectedHeight());

				String tool = tbSettings.getSelectedTool();
				String selectedGomme = tbSettings.getSelectedGomme();

				if ("Spray".equals(tool))
					{
					spray(point, false);
					}
				else if (("Gomme".equals(tool)))
					{
					if ("Sprayage".equals(selectedGomme))
						{
						spray(point, true);
						}
					else if ("Forme".equals(selectedGomme))
						{
						gommageForme(point);
						}
					}
				jComponent.repaint();
				}
			};
		}

	private MouseMotionListener createMouseMotionListener()
		{
		return new MouseAdapter()
			{
			@Override
			public void mouseMoved(MouseEvent e)
				{
				Point point = e.getPoint(); // X, Y
				int width = tbSettings.getSelectedWidth();
				Shapes.setShape(point.x - width / 2, point.y - tbSettings.getSelectedHeight() / 2, width, tbSettings.getSelectedHeight());
				phantomSpray(point);
				jComponent.repaint();
				}
			@Override
			public void mouseDragged(MouseEvent e)
				{
				Point point = e.getPoint(); // X, Y
				int width = tbSettings.getSelectedWidth();
				Shapes.setShape(point.x - width / 2, point.y - tbSettings.getSelectedHeight() / 2, width, tbSettings.getSelectedHeight());

				phantomSpray(point);

				String tool = tbSettings.getSelectedTool();
				String selectedGomme = tbSettings.getSelectedGomme();

				if ("Spray".equals(tool))
					{
					spray(point, false);
					}
				else if (("Gomme".equals(tool)))
					{
					if ("Sprayage".equals(selectedGomme))
						{
						spray(point, true);
						}
					else if ("Forme".equals(selectedGomme))
						{
						gommageForme(point);
						}
					}
				jComponent.repaint();
				}
			};
		}

	// Sprayage Reel & Gommage
	private void spray(Point point, boolean gomme)
		{
	    int rayonGouttelette = this.tbSettings.getSelectedGoutteletteRayon();
	    int width = this.tbSettings.getSelectedWidth();
	    int height = this.tbSettings.getSelectedHeight();
	    int xMax = point.x + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
	    int xMin = point.x - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;
	    int yMax = point.y + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
	    int yMin = point.y - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;


		int sprayCount = this.tbSettings.getSelectedGoutteletteNumber();
		int shapeRotation = this.tbSettings.getSelectedRotation();
	    Shape shape = this.tbSettings.getSelectedShape();

		if (shapeRotation != 0 )
			{
			shape = Shapes.getRotatedShape(shape, shapeRotation);
			}

		Color ptcolor;

		if (gomme)
			{
			ptcolor = Colors.WHITE.getColor();
			}
		else
			{
			ptcolor = this.tbSettings.getSelectedColor();
			}

		int i = 0;
		int maxAttempts = sprayCount * 10; // Limit the number of attempts to avoid infinite loop
	    int attempts = 0;

		while (i < sprayCount && attempts < maxAttempts)
			{
			attempts++;
			// Random X & Y
			int xrandom = this.random.nextInt(xMax - xMin) + xMin;
			int yrandom = this.random.nextInt(yMax - yMin) + yMin;

			Point randomPoint = new Point(xrandom, yrandom);

			boolean allPointsInShape = true;
			int stepSize = 45;
			for (int angle = 0; angle < 360; angle += stepSize)
				{
			    double rad = Math.toRadians(angle);
			    int x = (int) (xrandom + rayonGouttelette * Math.cos(rad));
			    int y = (int) (yrandom + rayonGouttelette * Math.sin(rad));
			    if (!shape.contains(x, y))
			    	{
				    allPointsInShape = false;
				    break;
			    	}
				}

	        if (allPointsInShape)
	        	{
	            Spray newSpray = new Spray(randomPoint, rayonGouttelette, ptcolor);

	            boolean alreadyInList = false;
	            for (Spray existingSpray : this.SprayList)
	            	{
	                if (existingSpray.equals(newSpray))
	                	{
	                	alreadyInList = true;
	                    break;
	                	}
	            	}

	            if (!alreadyInList)
	            	{
	                this.SprayList.add(newSpray);
	                i++;
	            	}
	        	}
			}

		if (tbSettings.getSelectedNumerique())
	    	{
	    	gommageNumerique(xMin, xMax, yMin, yMax);
	    	}
		}

	private void gommageForme(Point point)
		{
			int rayonGouttelette = this.tbSettings.getSelectedGoutteletteRayon();
		    int width = this.tbSettings.getSelectedWidth();
		    int height = this.tbSettings.getSelectedHeight();
		    int xMax = point.x + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
		    int xMin = point.x - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;
		    int yMax = point.y + (int)(Math.sqrt(width*width+height*height)) + rayonGouttelette;
		    int yMin = point.y - (int)(Math.sqrt(width*width+height*height)) - rayonGouttelette;

		    int shapeRotation = this.tbSettings.getSelectedRotation();
		    Shape shape = this.tbSettings.getSelectedShape();

		    if (shapeRotation != 0 )
		    	{
		        shape = Shapes.getRotatedShape(shape, shapeRotation);
		    	}

		    for (int x = xMin; x <= xMax; x++)
		    	{
		        for (int y = yMin; y <= yMax; y++)
		        	{
		            Point p = new Point(x, y);

		            boolean allPointsInShape = true;
					int stepSize = 45;
					for (int angle = 0; angle < 360; angle += stepSize)
						{
					    double rad = Math.toRadians(angle);
					    int x1 = (int) (p.x + rayonGouttelette * Math.cos(rad));
					    int y1 = (int) (p.y + rayonGouttelette * Math.sin(rad));
					    if (!shape.contains(x1, y1))
					    	{
						    allPointsInShape = false;
						    break;
					    	}
						}

		            if (allPointsInShape)
		            	{
		                Spray newSpray = new Spray(p, rayonGouttelette, Colors.WHITE.getColor());

		                boolean alreadyInList = false;
		                for (Spray existingSpray : this.SprayList)
		                	{
		                    if (existingSpray.equals(newSpray))
		                    	{
		                        alreadyInList = true;
		                        break;
		                    	}
		                	}

		                if (!alreadyInList)
		                	{
		                    this.SprayList.add(newSpray);
		                	}
		            	}
		        	}
		    	}

		    if (tbSettings.getSelectedNumerique())
		    	{
		    	gommageNumerique(xMin, xMax, yMin, yMax);
		    	}
		}

	/*------------------------------------------------------------------*\
	|*							Attributes Private						*|
	\*------------------------------------------------------------------*/

	// Inputs
	private JComponent jComponent;

	// Spray List
	private List<Spray> SprayList;
	private List<Spray> phantomSprayList;

	private Random random;
	private Point lastPoint;
	// ToolBox Settings Instance
	private ToolBoxSettings tbSettings;

	}

