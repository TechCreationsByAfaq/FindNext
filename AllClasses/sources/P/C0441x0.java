package P;

import j0.AbstractC1215d;
import java.util.Collection;
import java.util.List;
import o5.C1514n;

/* renamed from: P.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0441x0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5511b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5512c;

    public C0441x0(int r22, Collection r32) {
        this.f5510a = 1;
        this.f5511b = r22;
        this.f5512c = r32;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f5510a) {
            case 0: goto L12;
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        Boolean r43 = AbstractC1215d.C((j0.r) r42, this.f5511b);
        ((kotlin.jvm.internal.x) this.f5512c).f12981a = r43;
        if (r43 == null) goto L7;
        boolean r44 = r43.booleanValue();
    L9:
        return Boolean.valueOf(r44);
    L7:
        r44 = false;
        goto L9
    L12:
        int r02 = -this.f5511b;
        B0.N.d((B0.N) r42, (B0.O) this.f5512c, 0, r02);
        return C1514n.f14137a;
    L11:
        return Boolean.valueOf(((List) r42).addAll(this.f5511b, (Collection) this.f5512c));
    }

    public /* synthetic */ C0441x0(Object r12, int r22, int r32) {
        this.f5510a = r32;
        this.f5512c = r12;
        this.f5511b = r22;
        super(1);
    }
}
