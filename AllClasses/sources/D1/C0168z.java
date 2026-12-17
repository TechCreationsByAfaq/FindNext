package D1;

import E0.O0;
import O5.InterfaceC0383i;
import android.os.Build;
import android.view.View;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: D1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0168z implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1556b;

    public /* synthetic */ C0168z(Object r12, int r22) {
        this.f1555a = r22;
        this.f1556b = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r32, InterfaceC1690d r42) {
        switch(this.f1555a) {
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((kotlin.jvm.internal.x) this.f1556b).f12981a = r32;
        throw new P5.a(this);
    L6:
        C1514n r33 = (C1514n) r32;
        I.v r34 = (I.v) this.f1556b;
        if (Build.VERSION.SDK_INT < 34) goto L10;
        I.j.f2888a.a(r34.K(), (View) r34.f2902b);
    L10:
        return C1514n.f14137a;
    L11:
        float r35 = ((Number) r32).floatValue();
        ((O0) this.f1556b).f1917a.g(r35);
        return C1514n.f14137a;
    L13:
        C1514n r36 = (C1514n) r32;
        Q r37 = (Q) this.f1556b;
        boolean r02 = r37.f1402h.n() instanceof b0;
        C1514n r12 = C1514n.f14137a;
        if (r02 == true) goto L19;
        Object r38 = Q.f(r37, true, r42);
        if (r38 == EnumC1740a.f15587a) goto L18;
        return r12;
    L18:
        return r38;
    L19:
        return r12;
    }
}
