import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// ScreenSetup.java


public class ScreenSetup {

	private JFrame mainFrame;
	private int coinAmountTracker = 100;
	private int heartTracker = 100;

	public void initialize() {
		//creating the music for the main screen
		MusicForGame msMusic = new MusicForGame();
		msMusic.playMusic();
		msMusic.loopMusic();

		//Iter Heros -> The Traveling Hero
		mainFrame = new JFrame("Iter Heros");
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setSize(360, 740);
		mainFrame.setResizable(false);

		mainFrame.add(buildTaskBar(), BorderLayout.SOUTH);
		mainFrame.add(buildContentArea(), BorderLayout.CENTER);

		mainFrame.setVisible(true);
	}

	private JPanel buildTaskBar() {
		JPanel taskBar = new JPanel(new GridLayout(1, 3));
		taskBar.setPreferredSize(new Dimension(390, 100));
		taskBar.setBackground(Color.decode("#0b6603"));

		taskBar.add(buildColumn(FlowLayout.LEFT,  buildWeaponsButton()));
		taskBar.add(buildColumn(FlowLayout.CENTER, buildUpgradesButton()));
		taskBar.add(buildColumn(FlowLayout.RIGHT,  buildAdventureButton()));

		return taskBar;
	}

	private JPanel buildColumn(int alignment, JLabel button) {
		JPanel column = new JPanel(new FlowLayout(alignment));
		column.setOpaque(false);
		column.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
		column.add(button);
		return column;
	}

	private JLabel mainScreenCharacter(){
		ImageIcon characterIcon1 = loadIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/characterMain1.png", 20);
		ImageIcon characterIcon2 = loadIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/characterMain2.png", 20);

		JLabel characterLabel = new JLabel(characterIcon1);
		characterLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

		boolean[] firstImage = {true};

		Timer swayTimer = new Timer(250, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				characterLabel.setIcon(firstImage[0] ? characterIcon2 : characterIcon1);
				firstImage[0] = !firstImage[0];
			}
		});
		swayTimer.start();
		return characterLabel;
	}

	private ImageIcon loadIcon(String path, int size){
		return new ImageIcon(new ImageIcon(path).getImage().getScaledInstance(250,250, Image.SCALE_SMOOTH));
	}

	private JLabel buildWeaponsButton() {
		ImageIcon icon = loadIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/minecraft-sword-video-game-durga-pixel-art-best-mods-minecraft-pe.png");
		JLabel btn = new JLabel(icon);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btn.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				JDialog dialog = new JDialog();
				dialog.setSize(360, 740);
				dialog.setLayout(new BorderLayout());
				JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
				topBar.setOpaque(false);
				topBar.add(new UpgradeScreens().getWeaponsexitButton(dialog));
				dialog.add(topBar, BorderLayout.NORTH);
				dialog.setVisible(true);
			}
		});
		return btn;
	}

	private JLabel buildUpgradesButton() {
		ImageIcon icon = loadIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/upgradesButton.png");
		JLabel btn = new JLabel(icon);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btn.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				JDialog dialog = new JDialog();
				dialog.setSize(360, 740);
				dialog.setLayout(new BorderLayout());
				JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
				topBar.setOpaque(false);
				topBar.add(new UpgradeScreens().getUpgradesexitButton(dialog));
				dialog.add(topBar, BorderLayout.NORTH);
				dialog.setVisible(true);
			}
		});
		return btn;
	}

	private JLabel buildAdventureButton() {
		ImageIcon icon = loadIcon("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/adventureButton.png");
		JLabel btn = new JLabel(icon);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		btn.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				JDialog dialog = new JDialog();
				dialog.setSize(360, 740);
				dialog.setLayout(new BorderLayout());
				JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
				topBar.setOpaque(false);
				topBar.add(new UpgradeScreens().getAdventureExitButton(dialog));
				dialog.add(topBar, BorderLayout.NORTH);
				dialog.setVisible(true);
			}
		});
		return btn;
	}

	private panelGradient buildContentArea() {
		panelGradient contentArea = new panelGradient();
		contentArea.setLayout(new BoxLayout(contentArea, BoxLayout.Y_AXIS));

		JPanel trackerPanel = new JPanel();
		trackerPanel.setLayout(new BoxLayout(trackerPanel, BoxLayout.Y_AXIS));
		trackerPanel.setOpaque(false);
		trackerPanel.add(buildTrackerRow("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/videoGamecoin.png", coinAmountTracker));
		trackerPanel.add(buildTrackerRow("/Users/masonmau/Desktop/Personal Projects/ImagesForGames/video-game-heart-pixelated-icon-vector-illustration-design-91147803.png", heartTracker));

		JPanel characterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
		characterPanel.setOpaque(false);
		characterPanel.add(mainScreenCharacter());

		contentArea.add(trackerPanel, BorderLayout.NORTH);
		contentArea.add(characterPanel, BorderLayout.SOUTH);
		return contentArea;
	}


	private JPanel buildTrackerRow(String imagePath, int value) {
		JLabel label = new JLabel();
		label.setIcon(loadIcon(imagePath));
		label.setBorder(BorderFactory.createEmptyBorder(0, -5, 0, 0));
		label.setText(String.valueOf(value));
		label.setForeground(Color.WHITE);
		label.setFont(loadPixelFont(16f));

		JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		wrapper.setOpaque(false);
		wrapper.add(label);
		wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);
		wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, wrapper.getPreferredSize().height));
		return wrapper;
	}

	private ImageIcon loadIcon(String path) {
		return new ImageIcon(new ImageIcon(path).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
	}

	private static Font loadPixelFont(float size) {
		try {
			java.io.InputStream is = new java.net.URL(
					"https://github.com/google/fonts/raw/main/ofl/pressstart2p/PressStart2P-Regular.ttf"
			).openStream();
			Font font = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(size);
			GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(font);
			return font;
		} catch (Exception e) {
			e.printStackTrace();
			return new Font("Monospaced", Font.BOLD, (int) size);
		}
	}
}
