package alvarico.allynn.entity.enums.petg;

import alvarico.allynn.entity.enums.FilamentTypes;
import alvarico.allynn.entity.enums.FilamentVariant;

public enum PETGVariant implements FilamentVariant {
    STANDARD("Standard"),
    PLUS("Plus"),
    HF("HF"),
    MATTE("Matte"),
    TRANSLUCENT("Translucent"),
    CF("CF");

    private final String variant;

    PETGVariant(String v) {
        this.variant = v;
    }

    @Override
    public String getMaterial() {
        return FilamentTypes.PETG.toString();
    }

    @Override
    public String getVariantValue() {
        return this.variant;
    }
}
