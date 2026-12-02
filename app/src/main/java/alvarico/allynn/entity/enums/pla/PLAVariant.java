package alvarico.allynn.entity.enums.pla;

import alvarico.allynn.entity.enums.FilamentTypes;
import alvarico.allynn.entity.enums.FilamentVariant;

public enum PLAVariant implements FilamentVariant {
    STANDARD("Standard"),
    BASIC("Basic"),
    PLUS("Plus"),
    PRO("Pro"),
    TOUGH("Tough"),
    MATTE("Matte"),
    GLOW("Glow"),
    MARBLE("Marble"),
    SILK("Silk"),
    TRANSLUCENT("Tanslucent");

    private final String variant;
    PLAVariant(String v){
        this.variant = v;
    }

    @Override
    public String getMaterial() {
        return FilamentTypes.PLA.toString();
    }

    @Override
    public String getVariantValue() {
        return this.variant;
    }
}
