package com.mapbox.bindgen;

/* loaded from: classes.dex */
public class VariantOptionalTypeWrapper {
    private final Object value;

    public VariantOptionalTypeWrapper(Object r12) {
        this.value = r12;
    }

    public static VariantOptionalTypeWrapper valueOf(Object r12) {
        return new VariantOptionalTypeWrapper(r12);
    }

    public Object getValue() {
        return this.value;
    }
}
