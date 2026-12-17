package O2;

/* loaded from: classes.dex */
public enum G extends Enum implements InterfaceC0350a {

    /* renamed from: b, reason: collision with root package name */
    public static final G f4491b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ G[] f4492c = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f4493a;

    static {
        G r02 = new G("RS256", 0, -257);
        G r12 = new G("RS384", 1, -258);
        G r22 = new G("RS512", 2, -259);
        G r42 = new G("LEGACY_RS1", 3, -262);
        G r6 = new G("PS256", 4, -37);
        G r8 = new G("PS384", 5, -38);
        G r10 = new G("PS512", 6, -39);
        G r122 = new G("RS1", 7, -65535);
        f4491b = r122;
        f4492c = new G[]{r02, r12, r22, r42, r6, r8, r10, r122};
    }

    G(String r12, int r22, int r32) {
        this.f4493a = r32;
    }

    public static G valueOf(String r12) {
        return (G) Enum.valueOf(G.class, r12);
    }

    public static G[] values() {
        return (G[]) f4492c.clone();
    }

    @Override // O2.InterfaceC0350a
    public final int a() {
        return this.f4493a;
    }
}
