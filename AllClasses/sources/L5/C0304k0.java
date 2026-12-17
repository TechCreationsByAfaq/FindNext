package L5;

import java.util.concurrent.CancellationException;

/* renamed from: L5.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0304k0 extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0302j0 f3611a;

    public C0304k0(String r12, Throwable r22, InterfaceC0302j0 r32) {
        super(r12);
        this.f3611a = r32;
        if (r22 == null) goto L6;
        initCause(r22);
        return;
    }

    public final boolean equals(Object r32) {
        if (r32 != this) goto L4;
    L19:
        return true;
    L4:
        if ((r32 instanceof C0304k0) == false) goto L18;
        C0304k0 r33 = (C0304k0) r32;
        if (kotlin.jvm.internal.l.c(r33.getMessage(), getMessage()) == false) goto L18;
        Object r02 = r33.f3611a;
        if (r02 != null) goto L10;
        r02 = y0.f3653a;
    L10:
        Object r12 = this.f3611a;
        if (r12 != null) goto L14;
        r12 = y0.f3653a;
    L14:
        if (kotlin.jvm.internal.l.c(r02, r12) == false) goto L18;
        if (kotlin.jvm.internal.l.c(r33.getCause(), getCause()) == true) goto L19;
    L18:
        return false;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String r02 = getMessage();
        kotlin.jvm.internal.l.d(r02);
        int r03 = r02.hashCode() * 31;
        Object r12 = this.f3611a;
        if (r12 != null) goto L5;
        r12 = y0.f3653a;
    L5:
        int r22 = 0;
        if (r12 == null) goto L8;
        int r13 = r12.hashCode();
    L9:
        int r04 = (r03 + r13) * 31;
        Throwable r14 = getCause();
        if (r14 == null) goto L13;
        r22 = r14.hashCode();
    L13:
        return r04 + r22;
    L8:
        r13 = 0;
        goto L9
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        r02.append("; job=");
        Object r12 = this.f3611a;
        if (r12 != null) goto L5;
        r12 = y0.f3653a;
    L5:
        r02.append(r12);
        return r02.toString();
    }
}
