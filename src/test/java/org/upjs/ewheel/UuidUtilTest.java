package org.upjs.ewheel;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.Test;
import org.upjs.ewheel.testing.Description;

import java.util.HexFormat;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(Description.Generator.class)
class UuidUtilTest {

    @Test
    @Description("encodes the uuid as sixteen bytes in database order")
    void encodesUuidBytes() {
        // arrange
        var id = UUID.fromString("00112233-4455-6677-8899-aabbccddeeff");

        // act
        byte[] bytes = UuidUtil.toBytes(id);

        // assert
        assertArrayEquals(HexFormat.of().parseHex("00112233445566778899aabbccddeeff"), bytes);
    }

    @Test
    @Description("decodes sixteen database bytes back to the original uuid")
    void decodesUuidBytes() {
        // arrange
        byte[] bytes = HexFormat.of().parseHex("ffffffffffffffff0000000000000001");

        // act
        var id = UuidUtil.toUuid(bytes);

        // assert
        assertEquals(UUID.fromString("ffffffff-ffff-ffff-0000-000000000001"), id);
    }
}
