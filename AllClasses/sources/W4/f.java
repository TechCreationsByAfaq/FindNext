package W4;

import android.content.Context;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class f extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final f f7185b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f7186c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final f f7187d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7188a;

    static {
        f7185b = new f(1, 0);
        f7186c = new f(1, 1);
        f7187d = new f(1, 2);
    }

    public /* synthetic */ f(int r12, int r22) {
        this.f7188a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f7188a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        l.g((X4.a) r22, "$this$ScaleBarSettings");
        return C1514n.f14137a;
    L6:
        Context r23 = (Context) r22;
        l.g(r23, "it");
        return new g(r23);
    L8:
        l.g((X4.a) r22, "$this$ScaleBarSettings");
        return C1514n.f14137a;
    }
}
