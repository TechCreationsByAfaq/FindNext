package E0;

import S.C0494s0;
import android.view.View;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;
import java.util.ArrayList;
import o5.C1514n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class y1 implements androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q5.c f2150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0203n0 f2151b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f2152c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f2153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f2154e;

    public y1(Q5.c r12, C0203n0 r22, C0494s0 r32, kotlin.jvm.internal.x r42, View r52) {
        this.f2150a = r12;
        this.f2151b = r22;
        this.f2152c = r32;
        this.f2153d = r42;
        this.f2154e = r52;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r10, EnumC0698n r11) {
        int r112 = v1.f2131a[r11.ordinal()];
        if (r112 != 1) goto L5;
        Q5.c r113 = this.f2150a;
        L5.E r12 = L5.E.f3536a;
        L5.F.x(r113, null, new x1(this.f2153d, this.f2152c, r10, this, this.f2154e, null), 1);
        return;
    L5:
        if (r112 != 2) goto L7;
        C0203n0 r102 = this.f2151b;
        if (r102 == null) goto L31;
        S.N r103 = (S.N) r102.f2100c;
        Object r114 = r103.f6372c;
        monitor-enter(r114);
    L24:
        th = move-exception;
        throw th;
    L18:
        if (r103.e() == false) goto L21;
        monitor-exit(r114);
        goto L31
    L21:
        ArrayList r13 = (ArrayList) r103.f6373d;     // Catch: Throwable -> L24
        r103.f6373d = (ArrayList) r103.f6374e;     // Catch: Throwable -> L24
        r103.f6374e = r13;     // Catch: Throwable -> L24
        r103.f6371b = true;     // Catch: Throwable -> L24
        int r104 = r13.size();     // Catch: Throwable -> L24
        int r22 = 0;
    L22:
        if (r22 >= r104) goto L26;
        ((InterfaceC1690d) r13.get(r22)).resumeWith(C1514n.f14137a);     // Catch: Throwable -> L24
        r22 = r22 + 1;     // Catch: Throwable -> L24
        goto L22
    L26:
        r13.clear();     // Catch: Throwable -> L24
        monitor-exit(r114);
    L31:
        this.f2152c.H();
        return;
    L7:
        if (r112 != 3) goto L9;
        this.f2152c.B();
        return;
    L9:
        if (r112 != 4) goto L40;
        this.f2152c.w();
        return;
    }
}
