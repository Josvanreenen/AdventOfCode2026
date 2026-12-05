import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.IntStream;


//had to use an actual class to demonstrate the :: operator :)
public class Day4 {
    static void main() throws IOException {

        List<String> linesOfIllegibles = Files.readAllLines(Path.of("resources", "barcodes.txt"));
        System.out.println(amoountOfInstructionsFor(linesOfIllegibles));
        System.out.println(determineLengthOfInstruction(Files.readString(Path.of("resources", "barcodes.txt")).replace("\n", "")));
    }

    private static int amoountOfInstructionsFor(List<String> lines) {
        return lines.stream().mapToInt(Day4::determineLengthOfInstruction).sum();
    }

    private static int determineLengthOfInstruction(String barcode) {
        return IntStream.rangeClosed(1, barcode.length())
                .filter(length -> worksFor(barcode, length))
                .findFirst()
                .orElse(0);
    }

    private static boolean worksFor(String barcode, int length){
        char[] instructions = new char[length];
        boolean works = true;

        for (int i = 0; i < barcode.length(); i++) {
            char color = barcode.charAt(i);

            if (color == '?') {
                continue;
            }

            int instructionIndex = i % length;

            if (instructions[instructionIndex] != '\0'
                    && instructions[instructionIndex] != color) {
                works = false;
                break;
            }

            instructions[instructionIndex] = color;
        }

        return works;
    }
}