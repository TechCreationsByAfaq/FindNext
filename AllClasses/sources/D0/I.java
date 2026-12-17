package D0;

import d4.AbstractC0984a;

/* loaded from: classes.dex */
public abstract class I {

    /* renamed from: a, reason: collision with root package name */
    public static final Y0.c f1093a = null;

    static {
        f1093a = AbstractC0984a.a();
    }

    public static final j0 a(F r02) {
        E0.B r03 = r02.f1070n;
        if (r03 == null) goto L5;
        return r03;
    L5:
        D5.b.Q("LayoutNode should be attached to an owner");
        throw null;
    }
}
