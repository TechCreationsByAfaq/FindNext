package o;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m1 implements n.y {

    /* renamed from: a, reason: collision with root package name */
    public n.l f13868a;

    /* renamed from: b, reason: collision with root package name */
    public n.n f13869b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f13870c;

    public m1(Toolbar r12) {
        this.f13870c = r12;
    }

    @Override // n.y
    public final void d() {
        if (this.f13869b == null) goto L16;
        n.l r02 = this.f13868a;
        if (r02 == null) goto L12;
        int r03 = r02.f13525f.size();
        int r12 = 0;
    L7:
        if (r12 >= r03) goto L12;
        if (this.f13868a.getItem(r12) == this.f13869b) goto L17;
        r12 = r12 + 1;
        goto L7
    L17:
        return;
    L12:
        k(this.f13869b);
        return;
    }

    @Override // n.y
    public final boolean f(n.n r7) {
        Toolbar r02 = this.f13870c;
        r02.c();
        ViewParent r12 = r02.f8900m.getParent();
        if (r12 != r02) goto L5;
    L8:
        View r13 = r7.getActionView();
        r02.f8901n = r13;
        this.f13869b = r7;
        ViewParent r14 = r13.getParent();
        if (r14 != r02) goto L11;
    L14:
        int r15 = r02.getChildCount() - 1;
    L15:
        if (r15 < 0) goto L22;
        View r42 = r02.getChildAt(r15);
        if (((n1) r42.getLayoutParams()).f13878b == 2) goto L21;
        if (r42 == r02.f8893a) goto L21;
        r02.removeViewAt(r15);
        r02.f8883J.add(r42);
    L21:
        r15 = r15 - 1;
        goto L15
    L22:
        r02.requestLayout();
        r7.f13547C = true;
        r7.f13559n.p(false);
        KeyEvent.Callback r72 = r02.f8901n;
        if ((r72 instanceof m.b) == false) goto L25;
        ((m.b) r72).a();
    L25:
        r02.u();
        return true;
    L11:
        if ((r14 instanceof ViewGroup) == false) goto L13;
        ((ViewGroup) r14).removeView(r02.f8901n);
    L13:
        n1 r16 = Toolbar.h();
        r16.f13877a = (r02.f8906s & 112) | 8388611;
        r16.f13878b = 2;
        r02.f8901n.setLayoutParams(r16);
        r02.addView(r02.f8901n);
        goto L14
    L5:
        if ((r12 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r12).removeView(r02.f8900m);
    L7:
        r02.addView(r02.f8900m);
        goto L8
    }

    @Override // n.y
    public final void g(Context r22, n.l r32) {
        n.l r23 = this.f13868a;
        if (r23 == null) goto L7;
        n.n r02 = this.f13869b;
        if (r02 == null) goto L7;
        r23.d(r02);
    L7:
        this.f13868a = r32;
    }

    @Override // n.y
    public final boolean h(n.E r12) {
        return false;
    }

    @Override // n.y
    public final boolean i() {
        return false;
    }

    @Override // n.y
    public final boolean k(n.n r7) {
        Toolbar r02 = this.f13870c;
        KeyEvent.Callback r12 = r02.f8901n;
        if ((r12 instanceof m.b) == false) goto L5;
        ((m.b) r12).d();
    L5:
        r02.removeView(r02.f8901n);
        r02.removeView(r02.f8900m);
        r02.f8901n = null;
        ArrayList r22 = r02.f8883J;
        int r32 = r22.size() - 1;
    L6:
        if (r32 < 0) goto L8;
        r02.addView((View) r22.get(r32));
        r32 = r32 - 1;
        goto L6
    L8:
        r22.clear();
        this.f13869b = null;
        r02.requestLayout();
        r7.f13547C = false;
        r7.f13559n.p(false);
        r02.u();
        return true;
    }

    @Override // n.y
    public final void b(n.l r12, boolean r22) {
    }
}
