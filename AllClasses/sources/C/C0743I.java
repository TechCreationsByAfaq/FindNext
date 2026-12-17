package c;

import android.content.res.Resources;

/* renamed from: c.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0743I extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0743I f9568b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0743I f9569c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9570a;

    static {
        f9568b = new C0743I(1, 0);
        f9569c = new C0743I(1, 1);
    }

    public /* synthetic */ C0743I(int r12, int r22) {
        this.f9570a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f9570a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((Resources) r22, "<anonymous parameter 0>");
        return Boolean.FALSE;
    L6:
        Resources r23 = (Resources) r22;
        kotlin.jvm.internal.l.g(r23, "resources");
        if ((r23.getConfiguration().uiMode & 48) != 32) goto L9;
        boolean r24 = true;
    L11:
        return Boolean.valueOf(r24);
    L9:
        r24 = false;
        goto L11
    }
}
