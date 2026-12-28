package decoratorCapitalizeFirstLetter;

import java.io.*;

public class CapitalizeFirstLetter extends FilterInputStream {
	byte lastByte = 0x00;

	public CapitalizeFirstLetter(InputStream in) {
		super(in);// xxx your code
	}

	private boolean isFirstLetterOfWord(int c, byte lastByte) {
		return Character.isAlphabetic(c) && !Character.isAlphabetic(lastByte);
	}

	public int read() throws IOException {
		int c = in.read();
		if (c != -1 && isFirstLetterOfWord(c, lastByte)) {
			lastByte = (byte) c;
			return Character.toUpperCase((char) c);
		}

		lastByte = (byte) c;
		return c;
	}

	public int read(byte[] b, int offset, int len) throws IOException {
		int result = in.read(b, offset, len);
		// xxx your code
		for (int i = offset; i < offset + result; i++) {
			int currentByte = b[i];

			if (isFirstLetterOfWord(currentByte, lastByte)) {
				b[i] = (byte) Character.toUpperCase((char) currentByte);
			}
			lastByte = (byte) currentByte;
		}
		return result;
	}
}
