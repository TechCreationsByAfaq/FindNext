package B0;

import k0.C1246f;

/* loaded from: classes.dex */
public final class J implements c0 {

    /* renamed from: b, reason: collision with root package name */
    public static final J f416b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f417a;

    static {
        f416b = new J(0);
    }

    public /* synthetic */ J(int r12) {
        this.f417a = r12;
    }

    public long a(long r32, long r52) {
        switch(this.f417a) {
            case 1: goto L13;
            case 2: goto L11;
            default: goto L5;
        };
    L11:
        float r33 = Math.min(C1246f.d(r52) / C1246f.d(r32), C1246f.b(r52) / C1246f.b(r32));
        return W.a(r33, r33);
    L13:
        float r34 = Math.max(C1246f.d(r52) / C1246f.d(r32), C1246f.b(r52) / C1246f.b(r32));
        return W.a(r34, r34);
    L5:
        if (C1246f.d(r32) <= C1246f.d(r52)) goto L7;
    L9:
        float r35 = Math.min(C1246f.d(r52) / C1246f.d(r32), C1246f.b(r52) / C1246f.b(r32));
        return W.a(r35, r35);
    L7:
        if (C1246f.b(r32) > C1246f.b(r52)) goto L9;
        return W.a(1.0f, 1.0f);
    }

    @Override // B0.c0
    public void b(b0 r12) {
        r12.clear();
    }

    @Override // B0.c0
    public boolean g(Object r12, Object r22) {
        return false;
    }

    public String toString() {
        switch(this.f417a) {
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        return "ReusedSlotId";
    L5:
        return super.toString();
    }
}
