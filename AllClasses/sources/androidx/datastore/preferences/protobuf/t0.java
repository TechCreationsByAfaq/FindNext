package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* loaded from: classes.dex */
public enum t0 extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final t0 f9294b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final t0 f9295c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f9296d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final t0 f9297e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final t0 f9298f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final t0 f9299l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final t0 f9300m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final t0 f9301n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final t0 f9302o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ t0[] f9303p = null;

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f9304a;

    static {
        t0 r02 = new t0("INT", 0, 0);
        f9294b = r02;
        t0 r22 = new t0("LONG", 1, 0L);
        f9295c = r22;
        t0 r32 = new t0("FLOAT", 2, Float.valueOf(0.0f));
        f9296d = r32;
        t0 r42 = new t0("DOUBLE", 3, Double.valueOf(0.0d));
        f9297e = r42;
        t0 r6 = new t0("BOOLEAN", 4, Boolean.FALSE);
        f9298f = r6;
        t0 r8 = new t0("STRING", 5, "");
        f9299l = r8;
        t0 r10 = new t0("BYTE_STRING", 6, C0666g.f9239c);
        f9300m = r10;
        t0 r12 = new t0("ENUM", 7, null);
        f9301n = r12;
        t0 r14 = new t0("MESSAGE", 8, null);
        f9302o = r14;
        f9303p = new t0[]{r02, r22, r32, r42, r6, r8, r10, r12, r14};
    }

    t0(String r12, int r22, Serializable r32) {
        this.f9304a = r32;
    }

    public static t0 valueOf(String r12) {
        return (t0) Enum.valueOf(t0.class, r12);
    }

    public static t0[] values() {
        return (t0[]) f9303p.clone();
    }
}
