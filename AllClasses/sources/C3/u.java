package C3;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f959b;

    public /* synthetic */ u(Object r12, int r22) {
        this.f958a = r22;
        this.f959b = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r7, Object r8) {
        switch(this.f958a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        B5.c[] r02 = (B5.c[]) this.f959b;
        int r12 = r02.length;
        int r32 = 0;
    L5:
        if (r32 >= r12) goto L15;
        B5.c r42 = r02[r32];
        int r43 = K2.h.o((Comparable) r42.invoke(r7), (Comparable) r42.invoke(r8));
        if (r43 != 0) goto L10;
        r32 = r32 + 1;
        goto L5
    L10:
        return r43;
    L15:
        return 0;
    L12:
        return ((t) this.f959b).compare(((Map.Entry) r7).getValue(), ((Map.Entry) r8).getValue());
    }
}
