package b1;

import D0.j0;
import S.C0484n;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import b0.InterfaceC0722j;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9520a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f9521b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0484n f9522c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0722j f9523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f9525f;

    public l(Context r12, B5.c r22, C0484n r32, InterfaceC0722j r42, int r52, View r6) {
        this.f9520a = r12;
        this.f9521b = r22;
        this.f9522c = r32;
        this.f9523d = r42;
        this.f9524e = r52;
        this.f9525f = r6;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        KeyEvent.Callback r12 = this.f9525f;
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        j0 r6 = (j0) r12;
        C0484n r32 = this.f9522c;
        return new o(this.f9520a, this.f9521b, r32, this.f9523d, this.f9524e, r6).getLayoutNode();
    }
}
