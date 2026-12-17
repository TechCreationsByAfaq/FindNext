package com.google.android.recaptcha.internal;

import B5.c;
import B5.e;
import J5.i;
import L5.C0304k0;
import L5.C0316u;
import L5.C0318w;
import L5.I;
import L5.InterfaceC0302j0;
import L5.InterfaceC0313q;
import L5.InterfaceC0314s;
import L5.InterfaceC0315t;
import L5.S;
import L5.p0;
import L5.s0;
import L5.t0;
import L5.u0;
import L5.v0;
import T5.a;
import T5.b;
import d4.AbstractC0984a;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.A;
import m5.C1380c;
import o5.InterfaceC1501a;
import s5.InterfaceC1690d;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzbw implements I {
    private final /* synthetic */ InterfaceC0315t zza;

    public zzbw(InterfaceC0315t r12) {
        this.zza = r12;
    }

    @Override // L5.InterfaceC0302j0
    public final InterfaceC0313q attachChild(InterfaceC0314s r22) {
        return this.zza.attachChild(r22);
    }

    @Override // L5.I
    public final Object await(InterfaceC1690d r22) {
        Object r23 = ((C0316u) this.zza).p(r22);
        EnumC1740a r02 = EnumC1740a.f15587a;
        return r23;
    }

    @Override // L5.InterfaceC0302j0
    public final void cancel(CancellationException r22) {
        this.zza.cancel(r22);
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r22, e r32) {
        v0 r02 = (v0) this.zza;
        r02.getClass();
        return AbstractC0984a.C(r02, r22, r32);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r22) {
        v0 r02 = (v0) this.zza;
        r02.getClass();
        return AbstractC0984a.D(r02, r22);
    }

    @Override // L5.InterfaceC0302j0
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // L5.InterfaceC0302j0
    public final i getChildren() {
        return this.zza.getChildren();
    }

    @Override // L5.I
    public final Object getCompleted() {
        return ((C0316u) this.zza).y();
    }

    @Override // L5.I
    public final Throwable getCompletionExceptionOrNull() {
        return ((v0) this.zza).getCompletionExceptionOrNull();
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return this.zza.getKey();
    }

    public final b getOnAwait() {
        C0316u r02 = (C0316u) this.zza;
        r02.getClass();
        A.d(3, s0.f3639a);
        A.d(3, t0.f3640a);
        return new x2.i(r02, 9);
    }

    public final a getOnJoin() {
        ((v0) this.zza).getClass();
        A.d(3, u0.f3641a);
        return new C1380c();
    }

    public final InterfaceC0302j0 getParent() {
        v0 r02 = (v0) this.zza;
        r02.getClass();
        InterfaceC0313q r03 = (InterfaceC0313q) v0.f3648b.get(r02);
        if (r03 != null) goto L7;
        return null;
    L7:
        return r03.getParent();
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(c r22) {
        return this.zza.invokeOnCompletion(r22);
    }

    @Override // L5.InterfaceC0302j0
    public final boolean isActive() {
        return this.zza.isActive();
    }

    public final boolean isCancelled() {
        v0 r02 = (v0) this.zza;
        r02.getClass();
        Object r03 = v0.f3647a.get(r02);
        if ((r03 instanceof C0318w) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r03 instanceof p0) == true) goto L7;
    L9:
        return false;
    L7:
        if (((p0) r03).d() == false) goto L9;
        goto L9
    }

    public final boolean isCompleted() {
        return ((v0) this.zza).H();
    }

    @Override // L5.InterfaceC0302j0
    public final Object join(InterfaceC1690d r22) {
        return this.zza.join(r22);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r22) {
        return this.zza.minusKey(r22);
    }

    @InterfaceC1501a
    public final InterfaceC0302j0 plus(InterfaceC0302j0 r22) {
        this.zza.getClass();
        return r22;
    }

    @Override // L5.InterfaceC0302j0
    public final boolean start() {
        return this.zza.start();
    }

    @InterfaceC1501a
    public final /* synthetic */ boolean cancel(Throwable r42) {
        v0 r02 = (v0) this.zza;
        r02.getClass();
        if (r42 == null) goto L5;
        CancellationException r43 = v0.U(r02, r42);
    L6:
        r02.r(r43);
        return true;
    L5:
        r43 = new C0304k0(r02.t(), null, r02);
        goto L6
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(boolean r22, boolean r32, c r42) {
        return ((v0) this.zza).invokeOnCompletion(r22, r32, r42);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r22) {
        return this.zza.plus(r22);
    }

    @InterfaceC1501a
    public final /* synthetic */ void cancel() {
        ((v0) this.zza).cancel(null);
    }
}
