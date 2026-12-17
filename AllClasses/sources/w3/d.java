package w3;

import java.math.RoundingMode;

/* loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16363a = null;

    static {
        int[] r02 = new int[RoundingMode.values().length];
        f16363a = r02;
        r02[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
    L20:
        f16363a[RoundingMode.DOWN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
    L24:
        f16363a[RoundingMode.UP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
    L34:
        f16363a[RoundingMode.CEILING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
    L22:
        f16363a[RoundingMode.FLOOR.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
    L26:
        f16363a[RoundingMode.HALF_EVEN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
    L28:
        f16363a[RoundingMode.HALF_DOWN.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
    L30:
        f16363a[RoundingMode.HALF_UP.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
        return;
    }
}
