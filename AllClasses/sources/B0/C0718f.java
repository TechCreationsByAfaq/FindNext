package b0;

import B.C0045n;
import S.R0;
import java.util.Map;

/* renamed from: b0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0718f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9448a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9449b;

    /* renamed from: c, reason: collision with root package name */
    public final C0723k f9450c;

    public C0718f(C0719g r32, Object r42) {
        this.f9448a = r42;
        this.f9449b = true;
        Map r43 = (Map) r32.f9452a.get(r42);
        C0045n r02 = new C0045n(r32, 25);
        R0 r33 = AbstractC0724l.f9461a;
        this.f9450c = new C0723k(r43, r02);
    }
}
