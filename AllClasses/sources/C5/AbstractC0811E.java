package c5;

import e5.e2;
import java.nio.charset.Charset;
import java.util.BitSet;

/* renamed from: c5.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0811E {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f9880a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Z2.c f9881b = null;

    static {
        f9880a = Charset.forName("US-ASCII");
        f9881b = Z.f9918e;
    }

    public static X a(String r32, e2 r42) {
        boolean r12 = false;
        if (r32.isEmpty() == false) goto L5;
    L7:
        BitSet r02 = W.f9911d;
        return new X(r32, r12, r42);
    L5:
        if (r32.charAt(0) != ':') goto L7;
        r12 = true;
        goto L7
    }
}
