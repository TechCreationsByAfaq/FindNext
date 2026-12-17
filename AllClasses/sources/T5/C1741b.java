package t5;

import K2.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;
import s5.InterfaceC1690d;
import u5.AbstractC1787g;

/* renamed from: t5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741b extends AbstractC1787g {

    /* renamed from: a, reason: collision with root package name */
    public int f15591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.e f15592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1690d f15593c;

    public C1741b(B5.e r12, InterfaceC1690d r22, InterfaceC1690d r32) {
        this.f15592b = r12;
        this.f15593c = r32;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        int r02 = this.f15591a;
        if (r02 == 0) goto L8;
        if (r02 != 1) goto L7;
        this.f15591a = 2;
        h.R(r42);
        return r42;
    L7:
        throw new IllegalStateException("This coroutine had already completed");
    L8:
        this.f15591a = 1;
        h.R(r42);
        B5.e r43 = this.f15592b;
        l.e(r43, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        A.d(2, r43);
        return r43.invoke(this.f15593c, this);
    }
}
