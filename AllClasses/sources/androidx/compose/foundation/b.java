package androidx.compose.foundation;

import K0.g;
import S.C0480l;
import S.C0488p;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.m;
import v.V;
import v.a0;
import z.j;

/* loaded from: classes.dex */
public final class b extends m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8945b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f8946c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f8947d;

    public b(boolean r12, String r22, g r32, B5.a r42) {
        this.f8944a = r12;
        this.f8945b = r22;
        this.f8946c = r32;
        this.f8947d = r42;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r11, Object r12, Object r13) {
        InterfaceC1006q r112 = (InterfaceC1006q) r11;
        C0488p r122 = (C0488p) r12;
        ((Number) r13).intValue();
        r122.T(-756081143);
        V r14 = (V) r122.k(e.f8953a);
        boolean r113 = r14 instanceof a0;
        if (r113 == false) goto L6;
        r122.T(617140216);
        r122.p(false);
        j r02 = null;
    L5:
        j r32 = r02;
        boolean r52 = this.f8944a;
        String r6 = this.f8945b;
        g r7 = this.f8946c;
        B5.a r8 = this.f8947d;
        if (r113 == false) goto L13;
        InterfaceC1006q r114 = new ClickableElement(r32, (a0) r14, r52, r6, r7, r8);
    L19:
        r122.p(false);
        return r114;
    L13:
        if (r14 != null) goto L15;
        r114 = new ClickableElement(r32, null, r52, r6, r7, r8);
        goto L19
    L15:
        C1003n r115 = C1003n.f11167a;
        if (r32 == null) goto L18;
        r114 = e.a(r115, r32, r14).e(new ClickableElement(r32, null, r52, r6, r7, r8));
        goto L19
    L18:
        r114 = AbstractC0990a.b(r115, new c(r14, r52, r6, r7, r8));
        goto L19
    L6:
        r122.T(617248189);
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
