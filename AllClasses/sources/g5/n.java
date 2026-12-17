package g5;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f12202a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f12203b = null;

    static {
        f12202a = new String[0];
        f12203b = Charset.forName("UTF-8");
    }

    public static Object[] a(Object[] r9, Object[] r10) {
        ArrayList r02 = new ArrayList();
        int r12 = r9.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L12;
        Object r42 = r9[r32];
        int r52 = r10.length;
        int r6 = 0;
    L5:
        if (r6 >= r52) goto L10;
        Object r7 = r10[r6];
        if (r42.equals(r7) == true) goto L8;
        r6 = r6 + 1;
        goto L5
    L8:
        r02.add(r7);
    L10:
        r32 = r32 + 1;
        goto L3
    L12:
        return r02.toArray((Object[]) Array.newInstance(String.class, r02.size()));
    }
}
