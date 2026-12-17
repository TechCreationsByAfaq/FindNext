package t5;

import K2.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public int f15594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.e f15595b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1690d f15596c;

    public c(InterfaceC1690d r12, InterfaceC1696j r22, B5.e r32, InterfaceC1690d r42) {
        this.f15595b = r32;
        this.f15596c = r42;
        super(r12, r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        int r02 = this.f15594a;
        if (r02 == 0) goto L8;
        if (r02 != 1) goto L7;
        this.f15594a = 2;
        h.R(r42);
        return r42;
    L7:
        throw new IllegalStateException("This coroutine had already completed");
    L8:
        this.f15594a = 1;
        h.R(r42);
        B5.e r43 = this.f15595b;
        l.e(r43, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        A.d(2, r43);
        return r43.invoke(this.f15596c, this);
    }
}
