package e5;

import B3.RunnableC0078c;
import B3.RunnableC0079d;
import c5.AbstractC0834w;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: e5.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049i1 extends c5.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11697a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f11698b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5.M f11700d;

    public C1049i1(C1055k1 r22, C1055k1 r32) {
        this.f11697a = 0;
        this.f11700d = r22;
        this.f11698b = new AtomicBoolean(false);
        v0.c.t(r32, "pickFirstLeafLoadBalancer");
        this.f11699c = r32;
    }

    @Override // c5.K
    public final c5.I a(C1073q1 r42) {
        switch(this.f11697a) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (this.f11698b.compareAndSet(false, true) == false) goto L8;
        ((C1067o1) this.f11700d).f11748f.l().execute(new RunnableC0078c(this, 16));
    L8:
        return c5.I.f9888e;
    L10:
        if (this.f11698b.compareAndSet(false, true) == false) goto L13;
        c5.q0 r43 = ((C1055k1) this.f11700d).f11718f.l();
        C1055k1 r02 = (C1055k1) this.f11699c;
        Objects.requireNonNull(r02);
        r43.execute(new RunnableC0079d(r02, 21));
    L13:
        return c5.I.f9888e;
    }

    public C1049i1(C1067o1 r22, AbstractC0834w r32) {
        this.f11697a = 1;
        this.f11700d = r22;
        this.f11698b = new AtomicBoolean(false);
        v0.c.t(r32, "subchannel");
        this.f11699c = r32;
    }
}
