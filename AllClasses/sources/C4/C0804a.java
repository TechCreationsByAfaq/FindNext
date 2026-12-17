package c4;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import u.o0;
import u.p0;
import u.r;

/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0804a implements OnCompleteListener, o0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f9860a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9861b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9862c;

    public /* synthetic */ C0804a(C0806c r12, long r22, long r42) {
        this.f9862c = r12;
        this.f9860a = r22;
        this.f9861b = r42;
    }

    public long a(long r52) {
        long r53 = r52 + this.f9861b;
        if (r53 > 0) goto L5;
        return 0;
    L5:
        long r02 = this.f9860a;
        long r22 = r53 / r02;
        Long.signum(r22);
        return r53 - (r22 * r02);
    }

    @Override // u.o0
    public boolean b() {
        return true;
    }

    public r c(long r11, r r13, r r14, r r15) {
        long r02 = this.f9861b;
        long r112 = r11 + r02;
        long r22 = this.f9860a;
        if (r112 > r22) goto L5;
        return r14;
    L5:
        return ((p0) this.f9862c).p(r22 - r02, r13, r15, r14);
    }

    @Override // u.o0
    public r g(long r10, r r12, r r13, r r14) {
        long r15 = a(r10);
        r r52 = c(r10, r12, r14, r13);
        return ((p0) this.f9862c).g(r15, r12, r13, r52);
    }

    @Override // u.o0
    public long m(r r12, r r22, r r32) {
        return Long.MAX_VALUE;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r7) {
        if (r7.isCanceled() == false) goto L7;
        int r72 = 201;
    L5:
        int r12 = r72;
        ((C0806c) this.f9862c).b(r12, this.f9860a, this.f9861b);
        return;
    L7:
        if (r7.isSuccessful() == true) goto L9;
        U3.a r73 = (U3.a) r7.getException();
        I.g(r73);
        r72 = r73.f7045a;
        goto L5
    L9:
        r72 = 0;
        goto L5
    }

    @Override // u.o0
    public r p(long r10, r r12, r r13, r r14) {
        long r15 = a(r10);
        r r52 = c(r10, r12, r14, r13);
        return ((p0) this.f9862c).p(r15, r12, r13, r52);
    }

    @Override // u.o0
    public r r(r r7, r r8, r r9) {
        return p(Long.MAX_VALUE, r7, r8, r9);
    }

    public C0804a(p0 r52, long r6) {
        this.f9862c = r52;
        int r02 = r52.h();
        this.f9860a = (r52.o() + r02) * 1000000;
        this.f9861b = r6 * 1000000;
    }
}
