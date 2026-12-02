package alvarico.allynn.entity.enums.tpu;

import alvarico.allynn.entity.enums.FilamentTypes;
import alvarico.allynn.entity.enums.FilamentVariant;

public enum TPUVariant implements FilamentVariant {
    SIXTYA("60A"),
    SEVENTYA("70A"),
    EIGHTYA("80A"),
    EIGHTYFIVEA("85A"),
    EIGHTYSEVENA("87A"),
    NINETYA("90A"),
    NINETYFIVEA("95A"),
    SIXTYFOURD("64D");
    private String variant;
    TPUVariant(String s){
        this.variant = s;
    }

    @Override
    public String getMaterial() {
        return FilamentTypes.TPU.toString();
    }

    @Override
    public String getVariantValue() {
        return this.variant;
    }
}
