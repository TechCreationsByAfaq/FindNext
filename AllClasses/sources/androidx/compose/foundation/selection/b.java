package androidx.compose.foundation.selection;

import B5.f;
import K0.g;
import S.C0480l;
import S.C0488p;
import androidx.compose.foundation.e;
import e0.C1003n;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.m;
import v.V;
import z.j;

/* loaded from: classes.dex */
public final class b extends m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f9019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9020b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f9021c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.a f9023e;

    public b(V r12, boolean r22, boolean r32, g r42, B5.a r52) {
        this.f9019a = r12;
        this.f9020b = r22;
        this.f9021c = r32;
        this.f9022d = r42;
        this.f9023e = r52;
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
        j r22 = (j) r83;
        InterfaceC1006q r84 = e.a(C1003n.f11167a, r22, this.f9019a);
        B5.a r6 = this.f9023e;
        InterfaceC1006q r85 = r84.e(new SelectableElement(this.f9020b, r22, null, this.f9021c, this.f9022d, r6));
        r92.p(false);
        return r85;
    }
}
