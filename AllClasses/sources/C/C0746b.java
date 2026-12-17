package c;

import android.window.BackEvent;

/* renamed from: c.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0746b {

    /* renamed from: a, reason: collision with root package name */
    public final float f9574a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9575b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9576c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9577d;

    public C0746b(BackEvent r42) {
        float r02 = AbstractC0745a.c(r42);
        float r12 = AbstractC0745a.d(r42);
        float r22 = AbstractC0745a.a(r42);
        int r43 = AbstractC0745a.b(r42);
        this.f9574a = r02;
        this.f9575b = r12;
        this.f9576c = r22;
        this.f9577d = r43;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BackEventCompat{touchX=");
        r02.append(this.f9574a);
        r02.append(", touchY=");
        r02.append(this.f9575b);
        r02.append(", progress=");
        r02.append(this.f9576c);
        r02.append(", swipeEdge=");
        return S0.r.t(r02, this.f9577d, '}');
    }
}
