package e5;

import com.google.gson.stream.JsonToken;

/* renamed from: e5.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1083u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11821a = null;

    static {
        int[] r02 = new int[JsonToken.values().length];
        f11821a = r02;
        r02[JsonToken.BEGIN_ARRAY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
    L16:
        f11821a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
    L20:
        f11821a[JsonToken.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
    L26:
        f11821a[JsonToken.NUMBER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
    L18:
        f11821a[JsonToken.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
    L22:
        f11821a[JsonToken.NULL.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
        return;
    }
}
