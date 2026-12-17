package b0;

import java.util.Map;

/* renamed from: b0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0717e extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0717e f9445b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0717e f9446c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9447a;

    static {
        f9445b = new C0717e(1, 0);
        f9446c = new C0717e(1, 1);
    }

    public /* synthetic */ C0717e(int r12, int r22) {
        this.f9447a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f9447a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return r22;
    L6:
        return new C0719g((Map) r22);
    }
}
