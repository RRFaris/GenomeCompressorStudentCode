/******************************************************************************
 *  Compilation:  javac GenomeCompressor.java
 *  Execution:    java GenomeCompressor - < input.txt   (compress)
 *  Execution:    java GenomeCompressor + < input.txt   (expand)
 *  Dependencies: BinaryIn.java BinaryOut.java
 *  Data files:   genomeTest.txt
 *                virus.txt
 *
 *  Compress or expand a genomic sequence using a 2-bit code.
 ******************************************************************************/

/**
 *  The {@code GenomeCompressor} class provides static methods for compressing
 *  and expanding a genomic sequence using a 2-bit code.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 *  @author Zach Blick
 *  @author Ryan Faris
 */
public class GenomeCompressor {
    public static char[] letters = {'A', 'C', 'T', 'G'};
    public static final int BITS_PER_CHAR = 2;
    public static final int BITS_PER_INT = 32;

    /**
     * Reads a sequence of 8-bit extended ASCII characters over the alphabet
     * { A, C, T, G } from standard input; compresses and writes the results to standard output.
     */
    public static void compress() {
        // Read in file
        String str = BinaryStdIn.readString();
        int strLength = str.length();
        char letter;
        int index = 0;

        BinaryStdOut.write(strLength, BITS_PER_INT);

        for (int i = 0; i < strLength; i++) {
            letter = str.charAt(i);
            switch(letter) {
                case 'A':
                    index = 0;
                    break;
                case 'C':
                    index = 1;
                    break;
                case 'T':
                    index = 2;
                    break;
                case 'G':
                    index = 3;
                    break;
            }
            BinaryStdOut.write(index, BITS_PER_CHAR);
        }
        BinaryStdOut.close();
    }

    /**
     * Reads a binary sequence from standard input; expands and writes the results to standard output.
     */
    public static void expand() {
        int length = BinaryStdIn.readInt();

        for (int i = 0; i < length; i++) {
            char letter = BinaryStdIn.readChar(BITS_PER_CHAR);
            BinaryStdOut.write(letters[letter]);
        }
        BinaryStdOut.close();
    }


    /**
     * Main, when invoked at the command line, calls {@code compress()} if the command-line
     * argument is "-" an {@code expand()} if it is "+".
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {

        if      (args[0].equals("-")) compress();
        else if (args[0].equals("+")) expand();
        else throw new IllegalArgumentException("Illegal command line argument");
    }
}