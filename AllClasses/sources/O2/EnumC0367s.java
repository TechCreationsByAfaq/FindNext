package O2;

/* renamed from: O2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0367s extends Enum implements InterfaceC0350a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0367s[] f4566b = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f4567a;

    static {
        f4566b = new EnumC0367s[]{new EnumC0367s("ED256", 0, -260), new EnumC0367s("ED512", 1, -261), new EnumC0367s("ED25519", 2, -8), new EnumC0367s("ES256", 3, -7), new EnumC0367s("ECDH_HKDF_256", 4, -25), new EnumC0367s("ES384", 5, -35), new EnumC0367s("ES512", 6, -36)};
    }

    EnumC0367s(String r12, int r22, int r32) {
        this.f4567a = r32;
    }

    public static EnumC0367s valueOf(String r12) {
        return (EnumC0367s) Enum.valueOf(EnumC0367s.class, r12);
    }

    public static EnumC0367s[] values() {
        return (EnumC0367s[]) f4566b.clone();
    }

    @Override // O2.InterfaceC0350a
    public final int a() {
        return this.f4567a;
    }
}
