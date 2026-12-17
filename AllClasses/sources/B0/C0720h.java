package b0;

import java.util.LinkedHashMap;

/* renamed from: b0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0720h extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0720h f9455b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0720h f9456c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9457a;

    static {
        f9455b = new C0720h(0, 0);
        f9456c = new C0720h(0, 1);
    }

    public /* synthetic */ C0720h(int r12, int r22) {
        this.f9457a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f9457a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        return null;
    L7:
        return new C0719g(new LinkedHashMap());
    }
}
