package a2;

import android.content.BroadcastReceiver;
import android.content.Context;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0651y1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8693a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8694b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f8695c;

    public C0651y1(Context r12, BroadcastReceiver.PendingResult r22, InterfaceC1690d r32) {
        this.f8694b = r12;
        this.f8695c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C0651y1(this.f8694b, this.f8695c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0651y1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8693a;
        BroadcastReceiver.PendingResult r22 = this.f8695c;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r52);     // Catch: Throwable -> L7
    L15:
        r22.finish();
        return C1514n.f14137a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r52);
        Context r53 = this.f8694b;     // Catch: Throwable -> L7
        this.f8693a = 1;     // Catch: Throwable -> L7
        if (K2.h.O(r53, this) != r02) goto L15;
        return r02;
    L7:
        th = move-exception;
        r22.finish();
        throw th;
    }
}
