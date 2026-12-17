package D0;

import e0.AbstractC0990a;
import e0.AbstractC1005p;
import e0.InterfaceC1004o;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1005p f1194a;

    /* renamed from: b, reason: collision with root package name */
    public int f1195b;

    /* renamed from: c, reason: collision with root package name */
    public U.d f1196c;

    /* renamed from: d, reason: collision with root package name */
    public U.d f1197d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y f1199f;

    public X(Y r12, AbstractC1005p r22, int r32, U.d r42, U.d r52, boolean r6) {
        this.f1199f = r12;
        this.f1194a = r22;
        this.f1195b = r32;
        this.f1196c = r42;
        this.f1197d = r52;
        this.f1198e = r6;
    }

    public final boolean a(int r32, int r42) {
        U.d r02 = this.f1196c;
        int r12 = this.f1195b;
        Object[] r03 = r02.f6954a;
        InterfaceC1004o r33 = (InterfaceC1004o) r03[r32 + r12];
        int r13 = r12 + r42;
        InterfaceC1004o r43 = (InterfaceC1004o) this.f1197d.f6954a[r13];
        Z r04 = a0.f1208a;
        if (kotlin.jvm.internal.l.c(r33, r43) == false) goto L6;
    L7:
        return true;
    L6:
        if (AbstractC0990a.a(r33, r43) == true) goto L7;
        return false;
    }
}
