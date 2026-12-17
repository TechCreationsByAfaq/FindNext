package C;

import A.C0016j;
import S.C0464d;
import S.C0467e0;
import b0.AbstractC0726n;

/* renamed from: C.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0102d extends N {

    /* renamed from: I, reason: collision with root package name */
    public static final I.v f796I = null;

    /* renamed from: H, reason: collision with root package name */
    public final C0467e0 f797H;

    static {
        C0100b r02 = C0100b.f792a;
        C0101c r12 = C0101c.f793b;
        C0016j r22 = new C0016j(r02);
        kotlin.jvm.internal.A.d(1, r12);
        I.v r03 = AbstractC0726n.f9462a;
        f796I = new I.v(27, r22, r12);
    }

    public C0102d(int r12, float r22, B5.a r32) {
        super(r12, r22);
        this.f797H = C0464d.M(r32, S.Q.f6396f);
    }

    @Override // C.N
    public final int l() {
        return ((Number) ((B5.a) this.f797H.getValue()).invoke()).intValue();
    }
}
