package androidx.compose.foundation.selection;

import B5.f;
import K0.g;
import S.C0480l;
import S.C0488p;
import androidx.compose.foundation.e;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.m;
import v.V;
import v.a0;
import z.j;

/* loaded from: classes.dex */
public final class a extends m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f9016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f9017b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f9018c;

    public a(boolean r12, g r22, B5.a r32) {
        this.f9016a = r12;
        this.f9017b = r22;
        this.f9018c = r32;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r11, Object r12, Object r13) {
        InterfaceC1006q r112 = (InterfaceC1006q) r11;
        C0488p r122 = (C0488p) r12;
        ((Number) r13).intValue();
        r122.T(-2124609672);
        V r14 = (V) r122.k(e.f8953a);
        boolean r113 = r14 instanceof a0;
        if (r113 == false) goto L6;
        r122.T(-1412264498);
        r122.p(false);
        j r02 = null;
    L5:
        j r42 = r02;
        g r7 = this.f9017b;
        boolean r32 = this.f9016a;
        B5.a r8 = this.f9018c;
        if (r113 == false) goto L13;
        InterfaceC1006q r114 = new SelectableElement(r32, r42, (a0) r14, true, r7, r8);
    L19:
        r122.p(false);
        return r114;
    L13:
        if (r14 != null) goto L15;
        r114 = new SelectableElement(r32, r42, null, true, r7, r8);
        goto L19
    L15:
        C1003n r115 = C1003n.f11167a;
        if (r42 == null) goto L18;
        r114 = e.a(r115, r42, r14).e(new SelectableElement(r32, r42, null, true, r7, r8));
        goto L19
    L18:
        r114 = AbstractC0990a.b(r115, new b(r14, r32, true, r7, r8));
        goto L19
    L6:
        r122.T(-1412156525);
        Object r03 = r122.I();
        if (r03 != C0480l.f6456a) goto L9;
        r03 = new j();
        r122.c0(r03);
    L9:
        r02 = (j) r03;
        r122.p(false);
        goto L5
    }
}
