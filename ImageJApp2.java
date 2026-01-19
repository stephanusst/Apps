// Import necessary ImageJ classes
// Compile
// javac -cp ".;path/to/ij.jar" ImageJExample.java
// Run
// java -cp ".;path/to/ij.jar" ImageJExample

import ij.ImagePlus;
import ij.process.ImageProcessor;

public class ImageJApp2 {
    public static void main(String[] args) {
        // Load an image file
        ImagePlus image = new ImagePlus("kiri.tif");
        // Get the image processor
        ImageProcessor processor = image.getProcessor();
        // Perform operations on the image
        //processor.invert(); // Example operation: invert colors
        // Show the processed image
        image.show();
    }
}