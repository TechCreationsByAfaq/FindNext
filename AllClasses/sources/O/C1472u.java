package o;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import d4.AbstractC0984a;
import h.AbstractC1133a;

/* renamed from: o.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1472u {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f13927a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.f f13928b;

    public C1472u(TextView r22) {
        this.f13927a = r22;
        this.f13928b = new C2.f(r22);
    }

    public final void a(AttributeSet r42, int r52) {
        TypedArray r43 = this.f13927a.getContext().obtainStyledAttributes(r42, AbstractC1133a.f12212i, r52, 0);
        boolean r12 = true;
        if (r43.hasValue(14) == false) goto L9;
        r12 = r43.getBoolean(14, true);     // Catch: Throwable -> L7
    L9:
        r43.recycle();
        c(r12);
        return;
    L7:
        th = move-exception;
        r43.recycle();
        throw th;
    }

    public final void b(boolean r22) {
        ((AbstractC0984a) this.f13928b.f898b).Q(r22);
    }

    public final void c(boolean r22) {
        ((AbstractC0984a) this.f13928b.f898b).R(r22);
    }
}
