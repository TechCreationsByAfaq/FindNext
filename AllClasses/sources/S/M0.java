package S;

import o5.C1514n;
import r.C1585C;

/* loaded from: classes.dex */
public final class M0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6368a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1585C f6369b;

    public /* synthetic */ M0(C1585C r12, int r22) {
        this.f6368a = r22;
        this.f6369b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f6368a) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (r32 != this.f6369b) goto L8;
        return "(this)";
    L8:
        return String.valueOf(r32);
    L10:
        if ((r32 instanceof c0.z) == false) goto L12;
        ((c0.z) r32).d(4);
    L12:
        this.f6369b.a(r32);
        return C1514n.f14137a;
    }
}
