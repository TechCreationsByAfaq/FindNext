package t5;

import v.AbstractC1816w;

/* renamed from: t5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1740a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1740a f15587a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1740a f15588b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1740a f15589c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1740a[] f15590d = null;

    static {
        EnumC1740a r32 = new EnumC1740a("COROUTINE_SUSPENDED", 0);
        f15587a = r32;
        EnumC1740a r42 = new EnumC1740a("UNDECIDED", 1);
        f15588b = r42;
        EnumC1740a r52 = new EnumC1740a("RESUMED", 2);
        f15589c = r52;
        EnumC1740a[] r6 = {r32, r42, r52};
        f15590d = r6;
        AbstractC1816w.e(r6);
    }

    public static EnumC1740a valueOf(String r12) {
        return (EnumC1740a) Enum.valueOf(EnumC1740a.class, r12);
    }

    public static EnumC1740a[] values() {
        return (EnumC1740a[]) f15590d.clone();
    }
}
