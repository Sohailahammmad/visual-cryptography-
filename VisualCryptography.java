import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;
import javax.imageio.ImageIO;

public class VisualCryptography {

    // Step 1: Convert input image to binary (black & white) using thresholding
    public static BufferedImage applyThreshold(BufferedImage original, int threshold) {
        int width = original.getWidth();
        int height = original.getHeight();
        BufferedImage binaryImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color pixel = new Color(original.getRGB(x, y));
                int gray = (int) (0.299 * pixel.getRed() + 0.587 * pixel.getGreen() + 0.114 * pixel.getBlue());
                int binaryColor = (gray < threshold) ? Color.BLACK.getRGB() : Color.WHITE.getRGB();
                binaryImage.setRGB(x, y, binaryColor);
            }
        }
        return binaryImage;
    }

    // Step 2: Generate two cryptographic shares from the binary image
    public static void generateShares(BufferedImage binaryImage) throws Exception {
        int width = binaryImage.getWidth();
        int height = binaryImage.getHeight();
        BufferedImage share1 = new BufferedImage(width * 2, height, BufferedImage.TYPE_BYTE_BINARY);
        BufferedImage share2 = new BufferedImage(width * 2, height, BufferedImage.TYPE_BYTE_BINARY);
        Random rand = new Random();

        int black = Color.BLACK.getRGB();
        int white = Color.WHITE.getRGB();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boolean isBlack = (binaryImage.getRGB(x, y) == black);
                int pattern = rand.nextInt(2); // Randomize sub-pixel pair

                if (!isBlack) { // White pixel -> identical sub-pixels in both shares
                    int c1 = (pattern == 0) ? black : white;
                    int c2 = (pattern == 0) ? white : black;
                    share1.setRGB(x * 2, y, c1);
                    share1.setRGB(x * 2 + 1, y, c2);
                    share2.setRGB(x * 2, y, c1);
                    share2.setRGB(x * 2 + 1, y, c2);
                } else { // Black pixel -> complementary sub-pixels in both shares
                    int c1 = (pattern == 0) ? black : white;
                    int c2 = (pattern == 0) ? white : black;
                    share1.setRGB(x * 2, y, c1);
                    share1.setRGB(x * 2 + 1, y, c2);
                    share2.setRGB(x * 2, y, c2);
                    share2.setRGB(x * 2 + 1, y, c1);
                }
            }
        }

        ImageIO.write(share1, "png", new File("share1.png"));
        ImageIO.write(share2, "png", new File("share2.png"));
    }

    // Step 3: Overlay Share 1 and Share 2 to decrypt the secret image
    public static void decryptShares(BufferedImage share1, BufferedImage share2) throws Exception {
        int width = share1.getWidth();
        int height = share1.getHeight();
        BufferedImage decrypted = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY);

        int black = Color.BLACK.getRGB();
        int white = Color.WHITE.getRGB();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (share1.getRGB(x, y) == black || share2.getRGB(x, y) == black) {
                    decrypted.setRGB(x, y, black);
                } else {
                    decrypted.setRGB(x, y, white);
                }
            }
        }
        ImageIO.write(decrypted, "png", new File("decrypted_output.png"));
    }

    public static void main(String[] args) throws Exception {
        BufferedImage input = ImageIO.read(new File("secret_input.png"));
        BufferedImage binary = applyThreshold(input, 128);
        generateShares(binary);

        BufferedImage s1 = ImageIO.read(new File("share1.png"));
        BufferedImage s2 = ImageIO.read(new File("share2.png"));
        decryptShares(s1, s2);
        System.out.println("Visual Cryptography encryption & decryption completed!");
    }
}
