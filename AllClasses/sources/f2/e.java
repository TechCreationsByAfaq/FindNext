package f2;

import android.content.Context;
import g2.InterfaceC1128b;
import k2.AbstractC1258d;
import k2.C1265k;
import m5.C1380c;

/* loaded from: classes.dex */
public final class e implements InterfaceC1128b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11957a;

    /* renamed from: b, reason: collision with root package name */
    public final L3.c f11958b;

    public /* synthetic */ e(L3.c r12, int r22) {
        this.f11957a = r22;
        this.f11958b = r12;
    }

    @Override // n5.InterfaceC1406a
    public final Object get() {
        switch(this.f11957a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        Context r02 = (Context) this.f11958b.f3528b;
        AbstractC1258d.f12896a.get();
        Integer r12 = 4;
        return new C1265k(r02, r12.intValue(), "com.google.android.datatransport.events");
    L7:
        return new d((Context) this.f11958b.f3528b, new C1380c(), new Z3.a(13));
    }
}
