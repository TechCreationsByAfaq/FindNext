package E0;

import j0.AbstractC1215d;
import j0.C1213b;

/* renamed from: E0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0215u extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1213b f2124b;

    public /* synthetic */ C0215u(C1213b r12, int r22) {
        this.f2123a = r22;
        this.f2124b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f2123a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        Boolean r23 = AbstractC1215d.C((j0.r) r22, this.f2124b.f12625a);
        if (r23 == null) goto L7;
        boolean r24 = r23.booleanValue();
    L9:
        return Boolean.valueOf(r24);
    L7:
        r24 = true;
        goto L9
    L10:
        Boolean r25 = AbstractC1215d.C((j0.r) r22, this.f2124b.f12625a);
        if (r25 == null) goto L13;
        boolean r26 = r25.booleanValue();
    L15:
        return Boolean.valueOf(r26);
    L13:
        r26 = true;
        goto L15
    }
}
