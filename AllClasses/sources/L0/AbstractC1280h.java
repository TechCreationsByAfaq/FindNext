package l0;

import android.graphics.Paint;

/* renamed from: l0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1280h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13049a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f13050b = null;

    static {
        int[] r02 = new int[Paint.Style.values().length];
        r02[Paint.Style.STROKE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
    L4:
        int[] r03 = new int[Paint.Cap.values().length];
        r03[Paint.Cap.BUTT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
    L25:
        r03[Paint.Cap.ROUND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
    L31:
        r03[Paint.Cap.SQUARE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
    L10:
        f13049a = r03;
        int[] r04 = new int[Paint.Join.values().length];
        r04[Paint.Join.MITER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
    L27:
        r04[Paint.Join.BEVEL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
    L33:
        r04[Paint.Join.ROUND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
    L14:
        f13050b = r04;
    }
}
