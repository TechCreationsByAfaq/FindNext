package S3;

import com.google.protobuf.H;

/* loaded from: classes.dex */
public enum b extends Enum implements H {

    /* renamed from: b, reason: collision with root package name */
    public static final b f6733b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final b f6734c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final b f6735d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final b f6736e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f6737f = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6738a;

    static {
        b r02 = new b("ORDER_UNSPECIFIED", 0, 0);
        f6733b = r02;
        b r12 = new b("ASCENDING", 1, 1);
        f6734c = r12;
        b r32 = new b("DESCENDING", 2, 2);
        f6735d = r32;
        b r52 = new b("UNRECOGNIZED", 3, -1);
        f6736e = r52;
        f6737f = new b[]{r02, r12, r32, r52};
    }

    b(String r12, int r22, int r32) {
        this.f6738a = r32;
    }

    public static b valueOf(String r12) {
        return (b) Enum.valueOf(b.class, r12);
    }

    public static b[] values() {
        return (b[]) f6737f.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6736e) goto L7;
        return this.f6738a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
