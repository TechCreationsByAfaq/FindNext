package o;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class r1 implements InterfaceC1461o0 {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f13903a;

    /* renamed from: b, reason: collision with root package name */
    public int f13904b;

    /* renamed from: c, reason: collision with root package name */
    public View f13905c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f13906d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f13907e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f13908f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f13909h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f13910i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f13911k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13912l;

    /* renamed from: m, reason: collision with root package name */
    public C1448i f13913m;

    /* renamed from: n, reason: collision with root package name */
    public int f13914n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f13915o;

    public final void a(int r52) {
        int r02 = this.f13904b ^ r52;
        this.f13904b = r52;
        if (r02 != 0) goto L5;
        return;
    L5:
        if ((r02 & 4) == 0) goto L18;
        if ((r52 & 4) == 0) goto L9;
        b();
    L9:
        int r12 = this.f13904b & 4;
        Toolbar r32 = this.f13903a;
        if (r12 == 0) goto L16;
        Drawable r13 = this.f13908f;
        if (r13 != null) goto L15;
        r13 = this.f13915o;
    L15:
        r32.setNavigationIcon(r13);
        goto L18
    L16:
        r32.setNavigationIcon(null);
    L18:
        if ((r02 & 3) == 0) goto L20;
        c();
    L20:
        int r14 = r02 & 8;
        Toolbar r33 = this.f13903a;
        if (r14 == 0) goto L27;
        if ((r52 & 8) == 0) goto L25;
        r33.setTitle(this.f13909h);
        r33.setSubtitle(this.f13910i);
        goto L27
    L25:
        r33.setTitle(null);
        r33.setSubtitle(null);
    L27:
        if ((r02 & 16) == 0) goto L36;
        View r03 = this.f13905c;
        if (r03 != null) goto L31;
        return;
    L31:
        if ((r52 & 16) == 0) goto L33;
        r33.addView(r03);
        return;
    L33:
        r33.removeView(r03);
        return;
    }

    public final void b() {
        if ((this.f13904b & 4) == 0) goto L9;
        boolean r02 = TextUtils.isEmpty(this.j);
        Toolbar r12 = this.f13903a;
        if (r02 == false) goto L7;
        r12.setNavigationContentDescription(this.f13914n);
        return;
    L7:
        r12.setNavigationContentDescription(this.j);
        return;
    }

    public final void c() {
        int r02 = this.f13904b;
        if ((r02 & 2) != 0) goto L5;
        Drawable r03 = null;
    L12:
        this.f13903a.setLogo(r03);
        return;
    L5:
        if ((r02 & 1) == 0) goto L10;
        r03 = this.f13907e;
        if (r03 != null) goto L12;
        r03 = this.f13906d;
        goto L12
    L10:
        r03 = this.f13906d;
        goto L12
    }
}
