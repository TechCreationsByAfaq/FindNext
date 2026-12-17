package a0;

import B.H;
import B0.V;
import B5.g;
import S.C0481l0;
import S.C0488p;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final class a implements B5.e, B5.f, g, InterfaceC1503c {

    /* renamed from: a, reason: collision with root package name */
    public final int f7643a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7644b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7645c;

    /* renamed from: d, reason: collision with root package name */
    public C0481l0 f7646d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f7647e;

    public a(int r12, Object r22, boolean r32) {
        this.f7643a = r12;
        this.f7644b = r32;
        this.f7645c = r22;
    }

    @Override // B5.g
    public final /* bridge */ /* synthetic */ Object a(Object r12, Comparable r22, Object r32, Object r42) {
        return c(r12, r22, (C0488p) r32, ((Number) r42).intValue());
    }

    public final Object b(Object r42, C0488p r52, int r6) {
        r52.U(this.f7643a);
        d(r52);
        if (r52.f(this) == false) goto L5;
        int r02 = f.a(2, 1);
    L6:
        Object r12 = this.f7645c;
        l.e(r12, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        A.d(3, r12);
        Object r03 = ((B5.f) r12).invoke(r42, r52, Integer.valueOf(r02 | r6));
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L9;
        r53.f6460d = new V(this, r6, 6, r42);
    L9:
        return r03;
    L5:
        r02 = f.a(1, 1);
        goto L6
    }

    public final Object c(Object r42, Comparable r52, C0488p r6, int r7) {
        r6.U(this.f7643a);
        d(r6);
        if (r6.f(this) == false) goto L5;
        int r02 = f.a(2, 2);
    L6:
        Object r12 = this.f7645c;
        l.e(r12, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        A.d(4, r12);
        Object r03 = ((g) r12).a(r42, r52, r6, Integer.valueOf(r02 | r7));
        C0481l0 r62 = r6.s();
        if (r62 == null) goto L9;
        r62.f6460d = new H(this, r42, r52, r7);
    L9:
        return r03;
    L5:
        r02 = f.a(1, 2);
        goto L6
    }

    public final void d(C0488p r52) {
        if (this.f7644b == false) goto L23;
        C0481l0 r02 = r52.w();
        if (r02 == null) goto L24;
        r52.getClass();
        r02.f6457a |= 1;
        if (f.c(this.f7646d, r02) == false) goto L9;
        this.f7646d = r02;
        return;
    L9:
        ArrayList r53 = this.f7647e;
        if (r53 != null) goto L12;
        ArrayList r54 = new ArrayList();
        this.f7647e = r54;
        r54.add(r02);
        return;
    L12:
        int r12 = r53.size();
        int r22 = 0;
    L13:
        if (r22 >= r12) goto L19;
        if (f.c((C0481l0) r53.get(r22), r02) == true) goto L16;
        r22 = r22 + 1;
        goto L13
    L16:
        r53.set(r22, r02);
        return;
    L19:
        r53.add(r02);
        return;
    L24:
        return;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        C0488p r43 = (C0488p) r42;
        int r53 = ((Number) r52).intValue();
        r43.U(this.f7643a);
        d(r43);
        if (r43.f(this) == false) goto L5;
        int r02 = f.a(2, 0);
    L6:
        int r54 = r53 | r02;
        Object r03 = this.f7645c;
        l.e(r03, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        A.d(2, r03);
        Object r55 = ((B5.e) r03).invoke(r43, Integer.valueOf(r54));
        C0481l0 r44 = r43.s();
        if (r44 == null) goto L9;
        A.d(2, this);
        r44.f6460d = this;
    L9:
        return r55;
    L5:
        r02 = f.a(1, 0);
        goto L6
    }

    @Override // B5.f
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22, Object r32) {
        return b(r12, (C0488p) r22, ((Number) r32).intValue());
    }
}
