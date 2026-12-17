package I;

import B.J;
import E0.i1;
import G.W;
import K.O;
import M0.I;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import o5.EnumC1506f;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final View f2840a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2841b;

    /* renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.m f2842c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.m f2843d;

    /* renamed from: e, reason: collision with root package name */
    public W f2844e;

    /* renamed from: f, reason: collision with root package name */
    public O f2845f;
    public i1 g;

    /* renamed from: h, reason: collision with root package name */
    public S0.B f2846h;

    /* renamed from: i, reason: collision with root package name */
    public S0.m f2847i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f2848k;

    /* renamed from: l, reason: collision with root package name */
    public Rect f2849l;

    /* renamed from: m, reason: collision with root package name */
    public final y f2850m;

    public B(View r52, C0256c r6, v r7) {
        this.f2840a = r52;
        this.f2841b = r7;
        this.f2842c = C0254a.f2862c;
        this.f2843d = C0254a.f2863d;
        this.f2846h = new S0.B("", I.f3712b, 4);
        this.f2847i = S0.m.g;
        this.j = new ArrayList();
        EnumC1506f[] r53 = EnumC1506f.f14125a;
        this.f2848k = I2.b.K(new J(this, 21));
        this.f2850m = new y(r6, r7);
    }

    public final D a(EditorInfo r17) {
        int r22 = 4;
        S0.B r42 = this.f2846h;
        String r52 = r42.f6625a.f3739a;
        S0.m r6 = this.f2847i;
        int r7 = r6.f6696e;
        boolean r8 = S0.l.a(r7, 1);
        boolean r15 = r6.f6692a;
        if (r8 == false) goto L8;
        if (r15 == false) goto L6;
    L5:
        int r72 = 6;
    L28:
        r17.imeOptions = r72;
        if (Build.VERSION.SDK_INT < 24) goto L31;
        C.f2851a.a(r17, r6.f6697f);
    L31:
        int r73 = r6.f6695d;
        if (S0.o.a(r73, 1) == false) goto L35;
    L33:
        int r82 = 1;
    L58:
        r17.inputType = r82;
        if (r15 == true) goto L66;
        if ((r82 & 1) != 1) goto L66;
        r17.inputType = r82 | 131072;
        if (S0.l.a(r6.f6696e, 1) == false) goto L66;
        r17.imeOptions |= 1073741824;
    L66:
        if ((r17.inputType & 1) != 1) goto L79;
        int r83 = r6.f6693b;
        if (S0.n.a(r83, 1) == false) goto L71;
        r17.inputType |= 4096;
    L77:
        if (r6.f6694c == false) goto L79;
        r17.inputType |= 32768;
        goto L79
    L71:
        if (S0.n.a(r83, 2) == false) goto L74;
        r17.inputType |= 8192;
        goto L77
    L74:
        if (S0.n.a(r83, 3) == false) goto L77;
        r17.inputType |= 16384;
    L79:
        int r62 = I.f3713c;
        long r84 = r42.f6626b;
        r17.initialSelStart = (int) (r84 >> 32);
        r17.initialSelEnd = (int) (r84 & 4294967295L);
        w1.c.a(r17, r52);
        r17.imeOptions |= 33554432;
        if (H.d.f2759a == false) goto L90;
        if (S0.o.a(r73, 7) == true) goto L90;
        if (S0.o.a(r73, 8) == true) goto L90;
        if (r17.extras != null) goto L88;
        r17.extras = new Bundle();
    L88:
        r17.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        p.f2896a.a(r17);
    L93:
        z r32 = A.f2839a;
        if (I1.j.c() == false) goto L97;
        I1.j.a().h(r17);
    L97:
        D r12 = new D(this.f2846h, new L3.c(this, r22), this.f2847i.f6694c, this.f2844e, this.f2845f, this.g);
        this.j.add(new WeakReference(r12));
        return r12;
    L90:
        if (r17.extras != null) goto L92;
        r17.extras = new Bundle();
    L92:
        r17.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        goto L93
    L35:
        if (S0.o.a(r73, 2) == false) goto L38;
        r17.imeOptions |= Integer.MIN_VALUE;
        goto L33
    L38:
        if (S0.o.a(r73, 3) == false) goto L41;
        r82 = 2;
        goto L58
    L41:
        if (S0.o.a(r73, 4) == false) goto L44;
        r82 = 3;
        goto L58
    L44:
        if (S0.o.a(r73, 5) == false) goto L47;
        r82 = 17;
        goto L58
    L47:
        if (S0.o.a(r73, 6) == false) goto L50;
        r82 = 33;
        goto L58
    L50:
        if (S0.o.a(r73, 7) == false) goto L53;
        r82 = 129;
        goto L58
    L53:
        if (S0.o.a(r73, 8) == false) goto L56;
        r82 = 18;
        goto L58
    L56:
        if (S0.o.a(r73, 9) == false) goto L100;
        r82 = 8194;
        goto L58
    L100:
        throw new IllegalStateException("Invalid Keyboard Type");
    L6:
        r72 = 0;
        goto L28
    L8:
        if (S0.l.a(r7, 0) == false) goto L11;
        r72 = 1;
        goto L28
    L11:
        if (S0.l.a(r7, 2) == false) goto L14;
        r72 = 2;
        goto L28
    L14:
        if (S0.l.a(r7, 6) == false) goto L17;
        r72 = 5;
        goto L28
    L17:
        if (S0.l.a(r7, 5) == false) goto L20;
        r72 = 7;
        goto L28
    L20:
        if (S0.l.a(r7, 3) == false) goto L23;
        r72 = 3;
        goto L28
    L23:
        if (S0.l.a(r7, 4) == false) goto L26;
        r72 = 4;
        goto L28
    L26:
        if (S0.l.a(r7, 7) == true) goto L5;
        throw new IllegalStateException("invalid ImeAction");
    }
}
