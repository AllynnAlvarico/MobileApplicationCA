package alvarico.allynn.entity.enums.abs;

import alvarico.allynn.entity.enums.FilamentTypes;
import alvarico.allynn.entity.enums.FilamentVariant;

public enum ABSVariant implements FilamentVariant {
    STANDARD("Standard"),
    PLUS("Plus"),
    HS("HS"),
    MAX("Max"),
    FR("FR");

    private final String variant;
    ABSVariant(String v){
        this.variant = v;
    }

    @Override
    public String getMaterial() {
        return FilamentTypes.ABS.toString();
    }

    @Override
    public String getVariantValue() {
        return this.variant;
    }
}
