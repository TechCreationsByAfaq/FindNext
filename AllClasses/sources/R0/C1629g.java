package r0;

import android.graphics.PathMeasure;
import l0.C1282j;
import o5.C1514n;

/* renamed from: r0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1629g extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C1629g f15191b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1629g f15192c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15193a;

    static {
        f15191b = new C1629g(0, 0);
        f15192c = new C1629g(0, 1);
    }

    public /* synthetic */ C1629g(int r12, int r22) {
        this.f15193a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f15193a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return C1514n.f14137a;
    L7:
        return new C1282j(new PathMeasure());
    }
}
