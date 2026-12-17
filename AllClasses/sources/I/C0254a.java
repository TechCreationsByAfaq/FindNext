package I;

import java.util.List;
import o5.C1514n;

/* renamed from: I.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254a extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0254a f2861b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0254a f2862c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0254a f2863d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2864a;

    static {
        f2861b = new C0254a(1, 0);
        f2862c = new C0254a(1, 1);
        f2863d = new C0254a(1, 2);
    }

    public /* synthetic */ C0254a(int r12, int r22) {
        this.f2864a = r22;
        super(r12);
    }

    @Override // B5.c
    public final /* synthetic */ Object invoke(Object r22) {
        switch(this.f2864a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        int r23 = ((S0.l) r22).f6691a;
        return C1514n.f14137a;
    L6:
        List r24 = (List) r22;
        return C1514n.f14137a;
    L8:
        ((Number) r22).longValue();
        return C1514n.f14137a;
    }
}
