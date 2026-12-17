package r1;

import E0.AbstractC0192i;
import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class J {
    public static String[] a(View r02) {
        return r02.getReceiveContentMimeTypes();
    }

    public static C1649g b(View r12, C1649g r22) {
        ContentInfo r02 = r22.f15313a.g();
        Objects.requireNonNull(r02);
        ContentInfo r03 = AbstractC0192i.f(r02);
        ContentInfo r13 = r12.performReceiveContent(r03);
        if (r13 != null) goto L6;
        return null;
    L6:
        if (r13 != r03) goto L9;
        return r22;
    L9:
        return new C1649g(new L3.c(r13));
    }

    public static void c(View r12, String[] r22, InterfaceC1659q r32) {
        if (r32 != null) goto L4;
        r12.setOnReceiveContentListener(r22, null);
        return;
    L4:
        r12.setOnReceiveContentListener(r22, new K(r32));
    }
}
