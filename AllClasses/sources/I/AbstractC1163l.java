package i;

import android.content.res.Configuration;
import android.os.LocaleList;

/* renamed from: i.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1163l {
    public static void a(Configuration r12, Configuration r22, Configuration r32) {
        LocaleList r13 = AbstractC1162k.d(r12);
        LocaleList r02 = AbstractC1162k.d(r22);
        if (AbstractC1162k.n(r13, r02) == true) goto L6;
        AbstractC1162k.j(r32, r02);
        r32.locale = r22.locale;
        return;
    }

    public static n1.i b(Configuration r02) {
        return n1.i.b(AbstractC1162k.i(AbstractC1162k.d(r02)));
    }

    public static void c(n1.i r02) {
        AbstractC1162k.k(AbstractC1162k.g(r02.f13610a.a()));
    }

    public static void d(Configuration r02, n1.i r12) {
        AbstractC1162k.j(r02, AbstractC1162k.g(r12.f13610a.a()));
    }
}
