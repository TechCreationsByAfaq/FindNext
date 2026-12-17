package androidx.lifecycle;

/* renamed from: androidx.lifecycle.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0696l {
    public static EnumC0698n a(EnumC0699o r12) {
        kotlin.jvm.internal.l.g(r12, "state");
        int r13 = r12.ordinal();
        if (r13 == 2) goto L12;
        if (r13 == 3) goto L15;
        if (r13 == 4) goto L14;
        return null;
    L14:
        return EnumC0698n.ON_PAUSE;
    L15:
        return EnumC0698n.ON_STOP;
    L12:
        return EnumC0698n.ON_DESTROY;
    }

    public static EnumC0698n b(EnumC0699o r12) {
        kotlin.jvm.internal.l.g(r12, "state");
        int r13 = r12.ordinal();
        if (r13 == 1) goto L12;
        if (r13 == 2) goto L15;
        if (r13 == 3) goto L14;
        return null;
    L14:
        return EnumC0698n.ON_RESUME;
    L15:
        return EnumC0698n.ON_START;
    L12:
        return EnumC0698n.ON_CREATE;
    }
}
