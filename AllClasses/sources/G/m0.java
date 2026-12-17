package G;

import S0.C0514k;
import java.util.ArrayList;
import java.util.List;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final W f2536a;

    /* renamed from: b, reason: collision with root package name */
    public final K.O f2537b;

    /* renamed from: c, reason: collision with root package name */
    public final S0.B f2538c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2539d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2540e;

    /* renamed from: f, reason: collision with root package name */
    public final K.V f2541f;
    public final S0.v g;

    /* renamed from: h, reason: collision with root package name */
    public final z0 f2542h;

    /* renamed from: i, reason: collision with root package name */
    public final J f2543i;
    public final P j;

    /* renamed from: k, reason: collision with root package name */
    public final C0248u f2544k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2545l;

    public m0(W r22, K.O r32, S0.B r42, boolean r52, boolean r6, K.V r7, S0.v r8, z0 r9, J r10, C0248u r11, int r12) {
        P r02 = T.f2374a;
        this.f2536a = r22;
        this.f2537b = r32;
        this.f2538c = r42;
        this.f2539d = r52;
        this.f2540e = r6;
        this.f2541f = r7;
        this.g = r8;
        this.f2542h = r9;
        this.f2543i = r10;
        this.j = r02;
        this.f2544k = r11;
        this.f2545l = r12;
    }

    public final void a(List r42) {
        I.v r02 = this.f2536a.f2384d;
        ArrayList r43 = AbstractC1545k.L0(r42);
        r43.add(0, new C0514k());
        S0.B r44 = r02.q(r43);
        this.f2544k.invoke(r44);
    }
}
