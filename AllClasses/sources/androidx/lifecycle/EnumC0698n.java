package androidx.lifecycle;

/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0698n extends Enum {
    private static final /* synthetic */ EnumC0698n[] $VALUES = null;
    public static final C0696l Companion = null;
    public static final EnumC0698n ON_ANY = null;
    public static final EnumC0698n ON_CREATE = null;
    public static final EnumC0698n ON_DESTROY = null;
    public static final EnumC0698n ON_PAUSE = null;
    public static final EnumC0698n ON_RESUME = null;
    public static final EnumC0698n ON_START = null;
    public static final EnumC0698n ON_STOP = null;

    static {
        EnumC0698n r7 = new EnumC0698n("ON_CREATE", 0);
        ON_CREATE = r7;
        EnumC0698n r8 = new EnumC0698n("ON_START", 1);
        ON_START = r8;
        EnumC0698n r9 = new EnumC0698n("ON_RESUME", 2);
        ON_RESUME = r9;
        EnumC0698n r10 = new EnumC0698n("ON_PAUSE", 3);
        ON_PAUSE = r10;
        EnumC0698n r11 = new EnumC0698n("ON_STOP", 4);
        ON_STOP = r11;
        EnumC0698n r12 = new EnumC0698n("ON_DESTROY", 5);
        ON_DESTROY = r12;
        EnumC0698n r13 = new EnumC0698n("ON_ANY", 6);
        ON_ANY = r13;
        $VALUES = new EnumC0698n[]{r7, r8, r9, r10, r11, r12, r13};
        Companion = new C0696l();
    }

    public static EnumC0698n valueOf(String r12) {
        return (EnumC0698n) Enum.valueOf(EnumC0698n.class, r12);
    }

    public static EnumC0698n[] values() {
        return (EnumC0698n[]) $VALUES.clone();
    }

    public final EnumC0699o a() {
        switch(AbstractC0697m.f9400a[ordinal()]) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalArgumentException(this + " has no target state");
    L7:
        return EnumC0699o.f9401a;
    L9:
        return EnumC0699o.f9405e;
    L11:
        return EnumC0699o.f9404d;
    L13:
        return EnumC0699o.f9403c;
    }
}
