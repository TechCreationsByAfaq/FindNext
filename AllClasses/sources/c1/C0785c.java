package c1;

import java.util.UUID;

/* renamed from: c1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0785c extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0785c f9748b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0785c f9749c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0785c f9750d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9751a;

    static {
        f9748b = new C0785c(0, 0);
        f9749c = new C0785c(0, 1);
        f9750d = new C0785c(0, 2);
    }

    public /* synthetic */ C0785c(int r12, int r22) {
        this.f9751a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f9751a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        return "DEFAULT_TEST_TAG";
    L5:
        return UUID.randomUUID();
    L9:
        return UUID.randomUUID();
    }
}
