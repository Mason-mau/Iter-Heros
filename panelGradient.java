import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class panelGradient extends JPanel {
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		int width = getWidth();
		int height = getHeight();

		Color color1 = Color.BLACK;
		Color color2 = Color.decode("#3645e3");

		GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);

		g2d.setPaint(gp);
		g2d.fillRect(0, 0, width, height);
	}

		//adds stars(white dots) randomly to the screen
		int[] starx;
		int[] stary;
		final int STAR_COUNT = 100;

		public panelGradient(){
			starx = new int[STAR_COUNT];
			stary = new int[STAR_COUNT];
			java.util.Random rand = new java.util.Random();
			for (int i = 0; i < STAR_COUNT; i++) {
				starx[i] = rand.nextInt(360);
				stary[i] = rand.nextInt(740);
			}
		}

}