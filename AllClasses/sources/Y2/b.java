package Y2;

import S.N;
import androidx.appcompat.widget.ActionBarContextView;
import c5.C0815c;
import d4.AbstractC0984a;
import java.util.Arrays;
import r1.W;

/* loaded from: classes.dex */
public final class b implements W {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7447a;

    /* renamed from: b, reason: collision with root package name */
    public int f7448b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7449c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7450d;

    public /* synthetic */ b() {
        this.f7447a = 0;
    }

    public static int e(int r12, int r22) {
        if (r22 < 0) goto L10;
        int r13 = (r12 + (r12 >> 1)) + 1;
        if (r13 >= r22) goto L6;
        r13 = Integer.highestOneBit(r22 - 1) << 1;
    L6:
        if (r13 >= 0) goto L11;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L11:
        return r13;
    L10:
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }

    @Override // r1.W
    public void a() {
        if (this.f7449c == false) goto L5;
        return;
    L5:
        ActionBarContextView r02 = (ActionBarContextView) this.f7450d;
        r02.f8766f = null;
        ActionBarContextView.b(r02, this.f7448b);
    }

    @Override // r1.W
    public void b() {
        this.f7449c = true;
    }

    @Override // r1.W
    public void c() {
        ActionBarContextView.a((ActionBarContextView) this.f7450d);
        this.f7449c = false;
    }

    public void d(Object r42) {
        r42.getClass();
        f(this.f7448b + 1);
        Object[] r02 = (Object[]) this.f7450d;
        int r12 = this.f7448b;
        this.f7448b = r12 + 1;
        r02[r12] = r42;
    }

    public void f(int r42) {
        Object[] r02 = (Object[]) this.f7450d;
        if (r02.length >= r42) goto L6;
        this.f7450d = Arrays.copyOf(r02, e(r02.length, r42));
        this.f7449c = false;
        return;
    L6:
        if (this.f7449c == false) goto L10;
        this.f7450d = (Object[]) r02.clone();
        this.f7449c = false;
        return;
    }

    public String toString() {
        switch(this.f7447a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        N r02 = AbstractC0984a.W(this);
        r02.a((C0815c) this.f7450d, "callOptions");
        r02.d("previousAttempts", String.valueOf(this.f7448b));
        r02.c("isTransparentRetry", this.f7449c);
        return r02.toString();
    L5:
        return super.toString();
    }

    public b(C0815c r22, int r32, boolean r42) {
        this.f7447a = 1;
        v0.c.t(r22, "callOptions");
        this.f7450d = r22;
        this.f7448b = r32;
        this.f7449c = r42;
    }

    public b(ActionBarContextView r22) {
        this.f7447a = 2;
        this.f7450d = r22;
        this.f7449c = false;
    }
}
