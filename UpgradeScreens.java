import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class UpgradeScreens {
	//Screen 1 (weapons button)
	ImageIcon weaponsexitIcon = new ImageIcon(new ImageIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/exitButton.png").getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));

	JLabel weaponsexitButton = new JLabel(weaponsexitIcon);

	public JLabel getWeaponsexitButton(JDialog weaponsFrame) {
		weaponsexitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		weaponsexitButton.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				weaponsFrame.dispose();
			}
		});
		return weaponsexitButton;
	}




	//Screen 2 (upgrades button)
	ImageIcon upgradesexitIcon = new ImageIcon(new ImageIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/exitButton.png").getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));

	JLabel upgradesexitButton = new JLabel(upgradesexitIcon);

	public JLabel getUpgradesexitButton(JDialog upgradesFrame) {
		upgradesexitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		upgradesexitButton.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				upgradesFrame.dispose();
			}
		});
		return upgradesexitButton;
	}




	//Screen 3 (adventure button)
	ImageIcon adventureexitIcon = new ImageIcon(new ImageIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/exitButton.png").getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));

	JLabel adventureExitButton = new JLabel(adventureexitIcon);

	public JLabel getAdventureExitButton(JDialog adventureFrame) {
		adventureExitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		adventureExitButton.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				adventureFrame.dispose();
			}
		});
		return adventureExitButton;
	}
}