package androidx.compose.foundation;

import K0.g;
import S.C0480l;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.m;
import v.V;
import z.j;

/* loaded from: classes.dex */
public final class c extends m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f8948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8950c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f8951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.a f8952e;

    public c(V r12, boolean r22, String r32, g r42, B5.a r52) {
        this.f8948a = r12;
        this.f8949b = r22;
        this.f8950c = r32;
        this.f8951d = r42;
        this.f8952e = r52;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r8, Object r9, Object r10) {
        InterfaceC1006q r82 = (InterfaceC1006q) r8;
        C0488p r92 = (C0488p) r9;
        ((Number) r10).intValue();
        r92.T(-1525724089);
        Object r83 = r92.I();
        if (r83 != C0480l.f6456a) goto L5;
        r83 = new j();
        r92.c0(r83);
    L5:
        j r12 = (j) r83;
        InterfaceC1006q r84 = e.a(C1003n.f11167a, r12, this.f8948a);
        boolean r32 = this.f8949b;
        B5.a r6 = this.f8952e;
        InterfaceC1006q r85 = r84.e(new ClickableElement(r12, null, r32, this.f8950c, this.f8951d, r6));
        r92.p(false);
        return r85;
    }
}
