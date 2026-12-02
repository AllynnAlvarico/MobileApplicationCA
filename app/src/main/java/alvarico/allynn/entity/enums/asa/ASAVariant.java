package alvarico.allynn.entity.enums.asa;

import alvarico.allynn.entity.enums.FilamentTypes;
import alvarico.allynn.entity.enums.FilamentVariant;

public enum ASAVariant implements FilamentVariant {
    STANDARD("Standard"),
    PLUS("Plus"),
    AERO("Aero"),
    CF("CF");
    private final String variant;

    ASAVariant(String v){
        this.variant = v;
    }

    @Override
    public String getMaterial() {
        return FilamentTypes.ASA.toString();
    }

    @Override
    public String getVariantValue() {
        return this.variant;
    }
}
