package L5;

import java.util.concurrent.CancellationException;

/* renamed from: L5.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0317v {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3642a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0303k f3643b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.f f3644c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3645d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f3646e;

    public C0317v(Object r12, InterfaceC0303k r22, B5.f r32, Object r42, Throwable r52) {
        this.f3642a = r12;
        this.f3643b = r22;
        this.f3644c = r32;
        this.f3645d = r42;
        this.f3646e = r52;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0317v a(C0317v r6, InterfaceC0303k r7, CancellationException r8, int r9) {
        Object r12 = r6.f3642a;
        if ((r9 & 2) == 0) goto L5;
        r7 = r6.f3643b;
    L5:
        InterfaceC0303k r22 = r7;
        B5.f r32 = r6.f3644c;
        Object r42 = r6.f3645d;
        CancellationException r82 = r8;
        if ((r9 & 16) == 0) goto L8;
        r82 = r6.f3646e;
    L8:
        r6.getClass();
        return new C0317v(r12, r22, r32, r42, r82);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0317v) == true) goto L8;
        return false;
    L8:
        C0317v r53 = (C0317v) r52;
        Object r12 = r53.f3642a;
        if (kotlin.jvm.internal.l.c(this.f3642a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3643b, r53.f3643b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f3644c, r53.f3644c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3645d, r53.f3645d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f3646e, r53.f3646e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f3642a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = r13 * 31;
        InterfaceC0303k r22 = this.f3643b;
        if (r22 != null) goto L9;
        int r23 = 0;
    L10:
        int r15 = (r14 + r23) * 31;
        B5.f r24 = this.f3644c;
        if (r24 != null) goto L13;
        int r25 = 0;
    L14:
        int r16 = (r15 + r25) * 31;
        Object r26 = this.f3645d;
        if (r26 != null) goto L17;
        int r27 = 0;
    L18:
        int r17 = (r16 + r27) * 31;
        Throwable r28 = this.f3646e;
        if (r28 == null) goto L23;
        r02 = r28.hashCode();
    L23:
        return r17 + r02;
    L17:
        r27 = r26.hashCode();
        goto L18
    L13:
        r25 = r24.hashCode();
        goto L14
    L9:
        r23 = r22.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f3642a + ", cancelHandler=" + this.f3643b + ", onCancellation=" + this.f3644c + ", idempotentResume=" + this.f3645d + ", cancelCause=" + this.f3646e + ')';
    }

    public /* synthetic */ C0317v(Object r9, InterfaceC0303k r10, B5.f r11, CancellationException r12, int r13) {
        if ((r13 & 2) == 0) goto L5;
        InterfaceC0303k r42 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        B5.f r52 = null;
    L11:
        if ((r13 & 16) == 0) goto L13;
        CancellationException r7 = null;
    L14:
        this(r9, r42, r52, null, r7);
        return;
    L13:
        r7 = r12;
        goto L14
    L9:
        r52 = r11;
        goto L11
    L5:
        r42 = r10;
        goto L7
    }
}
