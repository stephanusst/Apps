import ij.ImageJ;
import javax.swing.*;
import java.awt.*;

/**
 * Example of embedding ImageJ's menu GUI into a Java Swing application.
 */
public class ImageJMenuEmbed {

    public static void main(String[] args) {
        // Ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            // Create main application frame
            JFrame frame = new JFrame("My App with ImageJ Menu");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLayout(new BorderLayout());

            // Start ImageJ in GUI mode (no splash screen)
            ImageJ ij = new ImageJ(ImageJ.EMBEDDED); // EMBEDDED prevents separate window
            ij.exitWhenQuitting(false); // Prevent ImageJ from closing the whole app

            // Get ImageJ's menu bar and set it to our frame
            JMenuBar ijMenuBar = ij.getMenuBar();
            frame.setJMenuBar(ijMenuBar);

            // Add a placeholder panel for your own content
            JPanel contentPanel = new JPanel();
            contentPanel.add(new JLabel("Your application content here"));
            frame.add(contentPanel, BorderLayout.CENTER);

            // Show the frame
            frame.setVisible(true);
        });
    }
}
