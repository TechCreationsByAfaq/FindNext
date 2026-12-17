package n1;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final i f13609b = null;

    /* renamed from: a, reason: collision with root package name */
    public final k f13610a;

    static {
        f13609b = a(new Locale[0]);
    }

    public i(k r12) {
        this.f13610a = r12;
    }

    public static i a(Locale... r22) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new i(new l(h.a(r22)));
    L7:
        return new i(new j(r22));
    }

    public static i b(String r42) {
        if (r42 == null) goto L12;
        if (r42.isEmpty() == true) goto L12;
        String[] r43 = r42.split(",", -1);
        int r02 = r43.length;
        Locale[] r12 = new Locale[r02];
        int r22 = 0;
    L7:
        if (r22 >= r02) goto L10;
        r12[r22] = g.a(r43[r22]);
        r22 = r22 + 1;
        goto L7
    L10:
        return a(r12);
    L12:
        return f13609b;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof i) == false) goto L7;
        k r23 = ((i) r22).f13610a;
        if (this.f13610a.equals(r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        return this.f13610a.hashCode();
    }

    public final String toString() {
        return this.f13610a.toString();
    }
}
