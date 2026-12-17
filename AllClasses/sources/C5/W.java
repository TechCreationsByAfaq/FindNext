package c5;

import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: d, reason: collision with root package name */
    public static final BitSet f9911d = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f9912a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9913b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9914c;

    static {
        BitSet r02 = new BitSet(127);
        r02.set(45);
        r02.set(95);
        r02.set(46);
        char r12 = '0';
    L4:
        if (r12 > '9') goto L6;
        r02.set(r12);
        r12 = (char) (r12 + 1);
        goto L4
    L6:
        char r13 = 'a';
    L8:
        if (r13 > 'z') goto L10;
        r02.set(r13);
        r13 = (char) (r13 + 1);
        goto L8
    L10:
        f9911d = r02;
    }

    public W(Object r7, String r8, boolean r9) {
        String r82 = r8.toLowerCase(Locale.ROOT);
        v0.c.t(r82, "name");
        v0.c.p("token must have at least 1 tchar", !r82.isEmpty());
        if (r82.equals("connection") == false) goto L5;
        Z.f9916c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", new RuntimeException("exception to show backtrace"));
    L5:
        int r22 = 0;
    L7:
        if (r22 >= r82.length()) goto L19;
        char r32 = r82.charAt(r22);
        if (r9 == false) goto L15;
        if (r32 != ':') goto L15;
        if (r22 != 0) goto L15;
    L16:
        r22 = r22 + 1;
    L15:
        if (f9911d.get(r32) == true) goto L16;
        throw new IllegalArgumentException(D5.b.F("Invalid character '%s' in key name '%s'", new Object[]{Character.valueOf(r32), r82}));
    L19:
        this.f9912a = r82;
        this.f9913b = r82.getBytes(X2.b.f7292a);
        this.f9914c = r7;
    }

    public abstract Object a(byte[] r12);

    public abstract byte[] b(Object r12);

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (getClass() == r32.getClass()) goto L10;
        return false;
    L10:
        return this.f9912a.equals(((W) r32).f9912a);
    }

    public final int hashCode() {
        return this.f9912a.hashCode();
    }

    public final String toString() {
        return S0.r.u(new StringBuilder("Key{name='"), this.f9912a, "'}");
    }
}
