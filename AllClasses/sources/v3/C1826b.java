package v3;

import java.util.concurrent.Executor;
import t3.C1727o;
import t3.InterfaceC1720h;

/* renamed from: v3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1826b implements InterfaceC1720h {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f16177a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1720h f16178b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f16179c;

    public C1826b(Executor r22, InterfaceC1720h r32) {
        this.f16179c = false;
        this.f16177a = r22;
        this.f16178b = r32;
    }

    @Override // t3.InterfaceC1720h
    public final void a(Object r32, C1727o r42) {
        C3.a r02 = new C3.a(this, r32, r42, 3);
        this.f16177a.execute(r02);
    }
}
