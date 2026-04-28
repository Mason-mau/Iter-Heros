import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import javax.sound.*;

public class MainScreen {
	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(() -> new ScreenSetup().initialize());
	}

}
