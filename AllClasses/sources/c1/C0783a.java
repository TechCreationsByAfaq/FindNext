package c1;

import B.C0044m;
import S.F;
import c.AbstractC0770z;
import o5.C1514n;

/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783a extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9739a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f9740b;

    public /* synthetic */ C0783a(q r12, int r22) {
        this.f9739a = r22;
        this.f9740b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f9739a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        AbstractC0770z r33 = (AbstractC0770z) r32;
        q r34 = this.f9740b;
        r34.f9782e.getClass();
        r34.f9781d.invoke();
        return C1514n.f14137a;
    L6:
        F r35 = (F) r32;
        q r36 = this.f9740b;
        r36.show();
        return new C0044m(r36, 6);
    }
}
