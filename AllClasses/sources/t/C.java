package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;

/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    public final int f6814a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6815b;

    public C(int r12, int r22) {
        this.f6814a = r12;
        this.f6815b = r22;
    }

    public abstract void a(C0272m r12, O r22, A0 r32, Y r42);

    public String b(int r32) {
        return "IntParameter(" + r32 + ')';
    }

    public String c(int r32) {
        return "ObjectParameter(" + r32 + ')';
    }

    public final String toString() {
        String r02 = kotlin.jvm.internal.y.a(getClass()).b();
        if (r02 != null) goto L6;
        return "";
    L6:
        return r02;
    }

    public /* synthetic */ C(int r32, int r42, int r52) {
        if ((r52 & 1) == 0) goto L6;
        r32 = 0;
    L6:
        if ((r52 & 2) == 0) goto L8;
        r42 = 0;
    L8:
        this(r32, r42);
    }
}
