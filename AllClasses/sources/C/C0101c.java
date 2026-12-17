package C;

import java.util.List;
import o5.C1514n;

/* renamed from: C.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0101c extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0101c f793b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0101c f794c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f795a;

    static {
        f793b = new C0101c(1, 0);
        f794c = new C0101c(1, 1);
    }

    public /* synthetic */ C0101c(int r12, int r22) {
        this.f795a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        switch(this.f795a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        B0.N r62 = (B0.N) r6;
        return C1514n.f14137a;
    L6:
        List r63 = (List) r6;
        Object r12 = r63.get(0);
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type kotlin.Int");
        int r13 = ((Integer) r12).intValue();
        Object r22 = r63.get(1);
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type kotlin.Float");
        return new C0102d(r13, ((Float) r22).floatValue(), new B.J(r63, 2));
    }
}
