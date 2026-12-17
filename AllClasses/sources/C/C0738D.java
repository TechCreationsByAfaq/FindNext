package c;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* renamed from: c.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0738D implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0735A f9552a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0735A f9553b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0736B f9554c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0736B f9555d;

    public C0738D(C0735A r12, C0735A r22, C0736B r32, C0736B r42) {
        this.f9552a = r12;
        this.f9553b = r22;
        this.f9554c = r32;
        this.f9555d = r42;
    }

    public final void onBackCancelled() {
        this.f9555d.invoke();
    }

    public final void onBackInvoked() {
        this.f9554c.invoke();
    }

    public final void onBackProgressed(BackEvent r32) {
        kotlin.jvm.internal.l.g(r32, "backEvent");
        this.f9553b.invoke(new C0746b(r32));
    }

    public final void onBackStarted(BackEvent r32) {
        kotlin.jvm.internal.l.g(r32, "backEvent");
        this.f9552a.invoke(new C0746b(r32));
    }
}
