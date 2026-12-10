package marek.projects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.FieldSource;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class MainTest {

    @ParameterizedTest
    @FieldSource("inputBarcodeWithAnswer")
    void calculateNumberOfCharactersNeeded_properBarcodes_expectedNumber(String inputBarcode, Integer expectedNumberOfCharacters) {
        Integer result = Main.calculateNumberOfCharactersNeeded(inputBarcode);
        assertEquals(expectedNumberOfCharacters, result);
    }

    private static final List<Arguments> inputBarcodeWithAnswer = List.of(
            arguments("rgbrgbrgb", 3),
            arguments("?rv", 2),
            arguments("o??v???y", 5),
            arguments("??bg?v??", 4),
            arguments("??b?????", 1),
            arguments("???", 1)
    );

    @Test
    void generateInstructions_givenLength_generateInstructions() {
        int length = 3;
        List<String> instructions = Main.generateInstructions(length);
        assertEquals(Math.powExact(Main.characters.size(), length), instructions.size());
        assertEquals(instructions.size(), Set.copyOf(instructions).size());
    }

    @Test
    void allBarcodesAtOnce_givenBarcode_expectedLength() {
        String barcode = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r";
        Integer expectedLength = 16;
        assertEquals(expectedLength, Main.allBarcodesAtOnce(barcode));
    }
}