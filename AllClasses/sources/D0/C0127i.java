package D0;

import java.util.LinkedHashMap;

/* renamed from: D0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0127i extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0127i f1278b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0127i f1279c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0127i f1280d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1281a;

    static {
        f1278b = new C0127i(0, 0);
        f1279c = new C0127i(0, 1);
        f1280d = new C0127i(0, 2);
    }

    public /* synthetic */ C0127i(int r12, int r22) {
        this.f1281a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1281a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new F(3);
    L7:
        return new LinkedHashMap();
    L9:
        return new F(2);
    }
}
