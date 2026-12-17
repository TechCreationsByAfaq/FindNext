package r0;

import l0.C1278f;
import n0.InterfaceC1389d;
import o5.C1514n;

/* renamed from: r0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1616D extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15099a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1617E f15100b;

    public /* synthetic */ C1616D(C1617E r12, int r22) {
        this.f15099a = r22;
        this.f15100b = r12;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r10) {
        switch(this.f15099a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        InterfaceC1389d r102 = (InterfaceC1389d) r10;
        C1617E r02 = this.f15100b;
        C1625c r12 = r02.f15101b;
        float r22 = r02.f15108k;
        float r03 = r02.f15109l;
        C1278f r32 = r102.w();
        long r42 = r32.z();
        r32.o().p();
        ((C.y) r32.f13045a).z(r22, r03, 0);     // Catch: Throwable -> L8
        r12.a(r102);     // Catch: Throwable -> L8
        f5.f.z(r32, r42);
        return C1514n.f14137a;
    L8:
        th = move-exception;
        f5.f.z(r32, r42);
        throw th;
    L11:
        AbstractC1615C r103 = (AbstractC1615C) r10;
        C1617E r04 = this.f15100b;
        r04.f15103d = true;
        r04.f15105f.invoke();
        return C1514n.f14137a;
    }
}
