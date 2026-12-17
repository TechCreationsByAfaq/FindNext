package I5;

import v.AbstractC1816w;

/* loaded from: classes.dex */
public enum l extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ l[] f3021a = null;

    static {
        l[] r8 = {new l("PUBLIC", 0), new l("PROTECTED", 1), new l("INTERNAL", 2), new l("PRIVATE", 3)};
        f3021a = r8;
        AbstractC1816w.e(r8);
    }

    public static l valueOf(String r12) {
        return (l) Enum.valueOf(l.class, r12);
    }

    public static l[] values() {
        return (l[]) f3021a.clone();
    }
}
