package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public enum s0 extends Enum {

    /* renamed from: c, reason: collision with root package name */
    public static final o0 f9286c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f9287d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f9288e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ s0[] f9289f = null;

    /* renamed from: a, reason: collision with root package name */
    public final t0 f9290a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9291b;

    static {
        s0 r10 = new s0("DOUBLE", 0, t0.f9297e, 1);
        s0 r11 = new s0("FLOAT", 1, t0.f9296d, 5);
        t0 r15 = t0.f9295c;
        s0 r12 = new s0("INT64", 2, r15, 0);
        s0 r13 = new s0("UINT64", 3, r15, 0);
        t0 r52 = t0.f9294b;
        s0 r32 = new s0("INT32", 4, r52, 0);
        s0 r6 = new s0("FIXED64", 5, r15, 1);
        s0 r7 = new s0("FIXED32", 6, r52, 5);
        s0 r42 = new s0("BOOL", 7, t0.f9298f, 0);
        o0 r02 = new o0("STRING", 8, t0.f9299l, 2);
        f9286c = r02;
        t0 r14 = t0.f9302o;
        p0 r8 = new p0("GROUP", 9, r14, 3);
        f9287d = r8;
        q0 r22 = new q0("MESSAGE", 10, r14, 2);
        f9288e = r22;
        f9289f = new s0[]{r10, r11, r12, r13, r32, r6, r7, r42, r02, r8, r22, new r0("BYTES", 11, t0.f9300m, 2), new s0("UINT32", 12, r52, 0), new s0("ENUM", 13, t0.f9301n, 0), new s0("SFIXED32", 14, r52, 5), new s0("SFIXED64", 15, r15, 1), new s0("SINT32", 16, r52, 0), new s0("SINT64", 17, r15, 0)};
    }

    s0(String r12, int r22, t0 r32, int r42) {
        this.f9290a = r32;
        this.f9291b = r42;
    }

    public static s0 valueOf(String r12) {
        return (s0) Enum.valueOf(s0.class, r12);
    }

    public static s0[] values() {
        return (s0[]) f9289f.clone();
    }
}
