package q;

import java.util.HashMap;

/* renamed from: q.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561a extends C1566f {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f14923e;

    public C1561a() {
        this.f14923e = new HashMap();
    }

    @Override // q.C1566f
    public final C1563c a(Object r22) {
        return (C1563c) this.f14923e.get(r22);
    }

    @Override // q.C1566f
    public final Object c(Object r32) {
        Object r02 = super.c(r32);
        this.f14923e.remove(r32);
        return r02;
    }
}
