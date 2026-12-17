package d;

import S.C0464d;
import S.C0488p;
import a.AbstractC0552a;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* renamed from: d.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0961c extends m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f11017b;

    public C0961c(boolean r12, B5.a r22, int r32) {
        this.f11016a = r12;
        this.f11017b = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        ((Number) r42).intValue();
        int r43 = C0464d.W(1);
        boolean r02 = this.f11016a;
        B5.a r12 = this.f11017b;
        AbstractC0552a.j(r02, r12, (C0488p) r32, r43);
        return C1514n.f14137a;
    }
}
