package a2;

import S.C0461b0;
import java.util.Map;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class C0 implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f7700b;

    public /* synthetic */ C0(C0461b0 r12, int r22) {
        this.f7699a = r22;
        this.f7700b = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f7699a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((Map) r22, "it");
        C0461b0 r23 = this.f7700b;
        r23.g(r23.f() + 1);
        return C1514n.f14137a;
    L6:
        int r24 = ((Integer) r22).intValue();
        this.f7700b.g(r24);
        return C1514n.f14137a;
    }
}
