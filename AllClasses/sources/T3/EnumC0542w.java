package T3;

/* renamed from: T3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0542w extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0542w f6935b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0542w f6936c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0542w f6937d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0542w[] f6938e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6939a;

    static {
        EnumC0542w r02 = new EnumC0542w("SERVER_VALUE_UNSPECIFIED", 0, 0);
        f6935b = r02;
        EnumC0542w r12 = new EnumC0542w("REQUEST_TIME", 1, 1);
        f6936c = r12;
        EnumC0542w r32 = new EnumC0542w("UNRECOGNIZED", 2, -1);
        f6937d = r32;
        f6938e = new EnumC0542w[]{r02, r12, r32};
    }

    EnumC0542w(String r12, int r22, int r32) {
        this.f6939a = r32;
    }

    public static EnumC0542w valueOf(String r12) {
        return (EnumC0542w) Enum.valueOf(EnumC0542w.class, r12);
    }

    public static EnumC0542w[] values() {
        return (EnumC0542w[]) f6938e.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6937d) goto L7;
        return this.f6939a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
