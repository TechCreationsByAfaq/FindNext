package A2;

import android.util.Log;
import com.google.android.gms.common.internal.I;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f256a;

    /* renamed from: b, reason: collision with root package name */
    public final String f257b;

    /* renamed from: c, reason: collision with root package name */
    public final int f258c;

    public a(String r9, String... r10) {
        int r02 = 2;
        int r12 = r10.length;
        boolean r22 = false;
        if (r12 != 0) goto L5;
        String r102 = "";
    L12:
        this.f257b = r102;
        this.f256a = r9;
        Object[] r52 = {r9, 23};
        if (r9.length() > 23) goto L15;
        r22 = true;
    L15:
        I.c(r22, "tag \"%s\" is longer than the %d character maximum", r52);
    L17:
        if (r02 > 7) goto L21;
        if (Log.isLoggable(this.f256a, r02) == true) goto L21;
        r02 = r02 + 1;
    L21:
        this.f258c = r02;
        return;
    L5:
        StringBuilder r42 = new StringBuilder();
        r42.append('[');
        int r53 = 0;
    L6:
        if (r53 >= r12) goto L11;
        String r6 = r10[r53];
        if (r42.length() <= 1) goto L10;
        r42.append(",");
    L10:
        r42.append(r6);
        r53 = r53 + 1;
        goto L6
    L11:
        r42.append("] ");
        r102 = r42.toString();
        goto L12
    }

    public final void a(String r32, Object... r42) {
        if (this.f258c > 3) goto L6;
        Log.d(this.f256a, d(r32, r42));
        return;
    }

    public final void b(String r22, Exception r32, Object... r42) {
        Log.e(this.f256a, d(r22, r42), r32);
    }

    public final void c(String r22, Object... r32) {
        Log.e(this.f256a, d(r22, r32));
    }

    public final String d(String r22, Object... r32) {
        if (r32.length <= 0) goto L6;
        r22 = String.format(Locale.US, r22, r32);
    L6:
        return this.f257b.concat(r22);
    }

    public final void e(String r32, Object... r42) {
        if (this.f258c > 2) goto L6;
        Log.v(this.f256a, d(r32, r42));
        return;
    }

    public final void f(String r22, Object... r32) {
        Log.w(this.f256a, d(r22, r32));
    }
}
