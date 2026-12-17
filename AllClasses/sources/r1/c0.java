package r1;

import A.y0;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j1.C1226c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final A.W f15298a;

    /* renamed from: b, reason: collision with root package name */
    public List f15299b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f15300c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f15301d;

    public c0(A.W r22) {
        super(r22.f79b);
        this.f15301d = new HashMap();
        this.f15298a = r22;
    }

    public final f0 a(WindowInsetsAnimation r6) {
        f0 r02 = (f0) this.f15301d.get(r6);
        if (r02 != null) goto L8;
        r02 = new f0(0, null, 0);
        if (Build.VERSION.SDK_INT < 30) goto L7;
        r02.f15312a = new d0(r6);
    L7:
        this.f15301d.put(r6, r02);
    L8:
        return r02;
    }

    public final void onEnd(WindowInsetsAnimation r32) {
        this.f15298a.b(a(r32));
        this.f15301d.remove(r32);
    }

    public final void onPrepare(WindowInsetsAnimation r22) {
        A.W r02 = this.f15298a;
        a(r22);
        r02.f81d = true;
        r02.f82e = true;
    }

    public final WindowInsets onProgress(WindowInsets r52, List r6) {
        ArrayList r02 = this.f15300c;
        if (r02 != null) goto L5;
        ArrayList r03 = new ArrayList(r6.size());
        this.f15300c = r03;
        this.f15299b = Collections.unmodifiableList(r03);
    L6:
        int r04 = r6.size() - 1;
    L7:
        if (r04 < 0) goto L9;
        WindowInsetsAnimation r12 = N0.h.i(r6.get(r04));
        f0 r22 = a(r12);
        r22.f15312a.c(N0.h.w(r12));
        this.f15300c.add(r22);
        r04 = r04 - 1;
        goto L7
    L9:
        A.W r62 = this.f15298a;
        u0 r53 = u0.c(null, r52);
        y0 r63 = r62.f80c;
        y0.a(r63, r53);
        if (r63.f239s == false) goto L13;
        r53 = u0.f15354b;
    L13:
        return r53.b();
    L5:
        r02.clear();
        goto L6
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation r32, WindowInsetsAnimation.Bounds r42) {
        A.W r02 = this.f15298a;
        a(r32);
        C1226c r33 = C1226c.c(N0.h.z(r42));
        C1226c r43 = C1226c.c(N0.h.e(r42));
        r02.f81d = false;
        N0.h.l();
        return N0.h.g(r33.d(), r43.d());
    }
}
