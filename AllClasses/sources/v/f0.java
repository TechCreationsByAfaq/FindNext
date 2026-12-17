package v;

/* loaded from: classes.dex */
public enum f0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f16000a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f16001b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f0[] f16002c = null;

    static {
        f0 r32 = new f0("Default", 0);
        f16000a = r32;
        f0 r42 = new f0("UserInput", 1);
        f16001b = r42;
        f16002c = new f0[]{r32, r42, new f0("PreventUserInput", 2)};
    }

    public static f0 valueOf(String r12) {
        return (f0) Enum.valueOf(f0.class, r12);
    }

    public static f0[] values() {
        return (f0[]) f16002c.clone();
    }
}
