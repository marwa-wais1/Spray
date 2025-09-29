
package ch.hearc.tpSpray.control.atom;

import java.awt.Polygon;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public enum Shapes
	{

	RECTANGLE,
	ELLIPSE,
	TRIANGLE,
	PENTAGONE,
	LINE;

	/*------------------------------------------------------------------*\
	|*							Constructors							*|
	\*------------------------------------------------------------------*/

	private Shapes(Shape shape)
		{
		this.shape = shape;
		}

	Shapes()
		{
		this.shape = null;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Public							*|
	\*------------------------------------------------------------------*/

	public static void setShape(double x, double y, double w, double h)
		{
		Shapes.RECTANGLE.shape = new Rectangle2D.Double(x, y, w, h);
		Shapes.ELLIPSE.shape = new Ellipse2D.Double(x, y, w, h);

		// Triangle
		int[] xPointsTriangle = {(int)x, (int)(x + w / 2), (int)(x + w)};
		int[] yPointsTriangle = {(int)(y + h), (int)y, (int)(y + h)};
		int nPointsTriangle = 3;
		Shapes.TRIANGLE.shape = new Polygon(xPointsTriangle, yPointsTriangle, nPointsTriangle);

		// Pentagon
		int[] xPointsPentagon = {(int)(x + w / 2), (int)(x + w), (int)(x + 3 * w / 4), (int)(x + w / 4), (int)x};
		int[] yPointsPentagon = {(int)y, (int)(y + h / 4), (int)(y + h), (int)(y + h), (int)(y + h / 4)};
		int nPointsPentagon = 5;
		Shapes.PENTAGONE.shape = new Polygon(xPointsPentagon, yPointsPentagon, nPointsPentagon);

		// Line
		Shapes.LINE.shape = new Rectangle2D.Double(x, y, w, h);

		}

	public static Shape getRotatedShape(Shape shape, double rotationAngle)
		{
		// Les coordonnees du BoundBox
		Rectangle2D bounds = shape.getBounds2D();

		// Les coordonnees du centre du BoundBox
	    double centerX = bounds.getCenterX();
	    double centerY = bounds.getCenterY();

	    AffineTransform rotate = new AffineTransform();

	    rotate.translate(centerX, centerY);
	    rotate.rotate(Math.toRadians(rotationAngle));
	    rotate.translate(-centerX, -centerY);

	    return rotate.createTransformedShape(shape);
		}


	/*------------------------------*\
	|*				Get				*|
	\*------------------------------*/

	public Shape getShape()
		{
		return this.shape;
		}

	/*------------------------------*\
	|*				Set				*|
	\*------------------------------*/

	public void setShape(Shape shape)
		{
		this.shape = shape;
		}

	/*------------------------------------------------------------------*\
	|*							Methods Private							*|
	\*------------------------------------------------------------------*/

	/*------------------------------------------------------------------*\
	|*							Attributs Private						*|
	\*------------------------------------------------------------------*/

	//Input
	private Shape shape;

	}

