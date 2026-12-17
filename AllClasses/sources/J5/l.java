package J5;

import java.util.Iterator;
import java.util.List;
import u5.AbstractC1788h;

/* loaded from: classes.dex */
public final class l implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3150b;

    public /* synthetic */ l(Object r12, int r22) {
        this.f3149a = r22;
        this.f3150b = r12;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.e, u5.h] */
    @Override // J5.i
    public final Iterator iterator() {
        switch(this.f3149a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return ((List) this.f3150b).iterator();
    L7:
        return new K5.c((String) this.f3150b);
    L9:
        return (Iterator) this.f3150b;
    L11:
        return K2.h.H((AbstractC1788h) this.f3150b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(B5.e r22) {
        this.f3149a = 0;
        this.f3150b = (AbstractC1788h) r22;
    }
}
