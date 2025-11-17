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
    public static final int A = 0;
    public static final int G = 1;
    public static final int C = 2;
    public static final int T = 3;

    public static final int BITS_PER_CHAR = 2;

    /**
     * Reads a sequence of 8-bit extended ASCII characters over the alphabet
     * { A, C, T, G } from standard input; compresses and writes the results to standard output.
     */
    public static void compress() {
        // Read in file
        String str = BinaryStdIn.readString();
        int length = str.length();

        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == 'A')
                BinaryStdOut.write(A, BITS_PER_CHAR);
            else if (str.charAt(i) == 'G')
                BinaryStdOut.write(G, BITS_PER_CHAR);
            else if (str.charAt(i) == 'C')
                BinaryStdOut.write(C, BITS_PER_CHAR);
            else if (str.charAt(i) == 'T')
                BinaryStdOut.write(T, BITS_PER_CHAR);
        }

        BinaryStdOut.close();
    }

    /**
     * Reads a binary sequence from standard input; expands and writes the results to standard output.
     */
    public static void expand() {

        while (!BinaryStdIn.isEmpty()) {
            char c = BinaryStdIn.readChar(BITS_PER_CHAR);
            if (c == A)
                BinaryStdOut.write("A");
            else if (c == G)
                BinaryStdOut.write("G");
            else if (c == C)
                BinaryStdOut.write("C");
            else if (c == T)
                BinaryStdOut.write("T");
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