package c;

import p5.C1543i;

/* renamed from: c.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0740F implements InterfaceC0747c {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0770z f9560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0741G f9561b;

    public C0740F(C0741G r22, AbstractC0770z r32) {
        kotlin.jvm.internal.l.g(r32, "onBackPressedCallback");
        this.f9561b = r22;
        this.f9560a = r32;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.a, kotlin.jvm.internal.j] */
    @Override // c.InterfaceC0747c
    public final void cancel() {
        C0741G r02 = this.f9561b;
        C1543i r12 = r02.f9563b;
        AbstractC0770z r22 = this.f9560a;
        r12.remove(r22);
        if (kotlin.jvm.internal.l.c(r02.f9564c, r22) == false) goto L5;
        r22.getClass();
        r02.f9564c = null;
    L5:
        r22.f9632b.remove(this);
        ?? r03 = r22.f9633c;
        if (r03 == 0) goto L8;
        r03.invoke();
    L8:
        r22.f9633c = null;
    }
}
