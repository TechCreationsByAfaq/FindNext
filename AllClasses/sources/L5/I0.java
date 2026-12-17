package L5;

import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class I0 extends Q5.q implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public final long f3554e;

    public I0(long r22, AbstractC1783c r42) {
        super(r42, r42.getContext());
        this.f3554e = r22;
    }

    @Override // L5.v0
    public final String L() {
        return super.L() + "(timeMillis=" + this.f3554e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        F.m(this.f3579c);
        q(new H0("Timed out waiting for " + this.f3554e + " ms", this));
    }
}
