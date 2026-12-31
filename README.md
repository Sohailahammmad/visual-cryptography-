Visual Cryptography Using Image Thresholding (Java)

A 2-out-of-2 Visual Cryptography project built in Java that converts an image into a binary (black-and-white) format using pixel thresholding and splits it into two randomized share images (share1.png and share2.png). Neither share reveals the original picture on its own, while overlaying both shares reconstructs the original image.

How It Works

1. Grayscale & Binary Thresholding (applyThreshold):
	• Converts the input image (secret_input.png) to grayscale using luminance weights (0.299R + 0.587G + 0.114B).
	• Applies a brightness threshold (default 128) to convert each pixel into pure Black or White (BufferedImage.TYPE_BYTE_BINARY).
2. Share Generation (generateShares):
	• Expands each pixel horizontally into 2 sub-pixels (width * 2) and uses java.util.Random to assign sub-pixel patterns:
		• White Pixel: Both share1.png and share2.png receive the same sub-pixel pair ([Black, White] or [White, Black]).
		• Black Pixel: share1.png and share2.png receive opposite sub-pixel pairs.
3. Image Reconstruction (decryptShares):
	• Overlays share1.png and share2.png pixel-by-pixel (setting the output pixel to black whenever either share has a black pixel) to produce decrypted_output.png.

Technologies Used

• Language: Java (SE 8+)
• Image Processing & I/O: java.awt.image.BufferedImage, java.awt.Color, javax.imageio.ImageIO, java.util.Random

How to Run Locally

1. Place an input image named secret_input.png in the same directory as VisualCryptography.java.
2. Compile the program:bash
javac VisualCryptography.java
Use code with caution.
3. Run the program:bash
java VisualCryptography
Use code with caution.
4. View the generated output files in your project folder:
	• share1.png (First randomized share)
	• share2.png (Second randomized share)
	• decrypted_output.png (Reconstructed binary image)

Output Preview




<img width="751" height="435" alt="image" src="https://github.com/user-attachments/assets/4ad78dc0-2e4c-4035-a51a-eebeef4c9655" />



<img width="883" height="497" alt="image" src="https://github.com/user-attachments/assets/2455969d-ba0a-4219-82b0-4fcb41e9649c" />




<img width="881" height="541" alt="image" src="https://github.com/user-attachments/assets/fc6bf527-0c6b-48dd-8c86-f8f12348d4dd" />



<img width="874" height="505" alt="image" src="https://github.com/user-attachments/assets/370cf528-c3e2-4122-80e3-8f464e9280df" />




<img width="993" height="680" alt="image" src="https://github.com/user-attachments/assets/59d80a80-3627-4ef5-a0fb-cea8ea0b22a1" />




<img width="1023" height="688" alt="image" src="https://github.com/user-attachments/assets/b60e283f-e302-4a0e-a63d-1f9e14fdd777" />









































