package L5;

import v.AbstractC1816w;

/* loaded from: classes.dex */
public enum E extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final E f3536a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final E f3537b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final E f3538c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final E f3539d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ E[] f3540e = null;

    static {
        E r42 = new E("DEFAULT", 0);
        f3536a = r42;
        E r52 = new E("LAZY", 1);
        f3537b = r52;
        E r6 = new E("ATOMIC", 2);
        f3538c = r6;
        E r7 = new E("UNDISPATCHED", 3);
        f3539d = r7;
        E[] r8 = {r42, r52, r6, r7};
        f3540e = r8;
        AbstractC1816w.e(r8);
    }

    public static E valueOf(String r12) {
        return (E) Enum.valueOf(E.class, r12);
    }

    public static E[] values() {
        return (E[]) f3540e.clone();
    }
}
