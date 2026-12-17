package D0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class h0 implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final h0 f1276b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1277a;

    static {
        f1276b = new h0(0);
    }

    public /* synthetic */ h0(int r12) {
        this.f1277a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        switch(this.f1277a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        F r33 = (F) r32;
        F r43 = (F) r42;
        int r02 = kotlin.jvm.internal.l.h(r33.f1072p, r43.f1072p);
        if (r02 == 0) goto L8;
        return r02;
    L8:
        return kotlin.jvm.internal.l.h(r33.hashCode(), r43.hashCode());
    L9:
        F r34 = (F) r32;
        F r44 = (F) r42;
        int r03 = kotlin.jvm.internal.l.h(r44.f1072p, r34.f1072p);
        if (r03 == 0) goto L13;
        return r03;
    L13:
        return kotlin.jvm.internal.l.h(r34.hashCode(), r44.hashCode());
    }
}
