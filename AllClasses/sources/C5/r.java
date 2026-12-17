package c5;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: c, reason: collision with root package name */
    public static final x2.i f10039c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final r f10040d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Map f10041a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f10042b;

    static {
        f10039c = new x2.i(String.valueOf(','));
        r r02 = new r();
        r r22 = new r(new C0820h(2), true, r02);
        f10040d = new r(C0820h.f9959b, false, r22);
    }

    public r(InterfaceC0821i r7, boolean r8, r r9) {
        String r02 = r7.g();
        v0.c.p("Comma is currently not allowed in message encoding", !r02.contains(","));
        int r12 = r9.f10041a.size();
        if (r9.f10041a.containsKey(r7.g()) == true) goto L5;
        r12 = r12 + 1;
    L5:
        LinkedHashMap r22 = new LinkedHashMap(r12);
        Iterator r92 = r9.f10041a.values().iterator();
    L7:
        if (r92.hasNext() == false) goto L11;
        C0829q r13 = (C0829q) r92.next();
        String r32 = r13.f10034a.g();
        if (r32.equals(r02) == true) goto L7;
        r22.put(r32, new C0829q(r13.f10034a, r13.f10035b));
        goto L7
    L11:
        r22.put(r02, new C0829q(r7, r8));
        Map r72 = Collections.unmodifiableMap(r22);
        this.f10041a = r72;
        HashSet r82 = new HashSet(r72.size());
        Iterator r73 = r72.entrySet().iterator();
    L13:
        if (r73.hasNext() == false) goto L17;
        Map.Entry r93 = (Map.Entry) r73.next();
        if (((C0829q) r93.getValue()).f10035b == false) goto L13;
        r82.add((String) r93.getKey());
        goto L13
    L17:
        Set r74 = Collections.unmodifiableSet(r82);
        x2.i r83 = f10039c;
        r83.getClass();
        Iterator r75 = r74.iterator();
        StringBuilder r94 = new StringBuilder();
    L35:
        e = move-exception;
        throw new AssertionError(e);
    L19:
        if (r75.hasNext() == false) goto L33;
        Object r03 = r75.next();     // Catch: IOException -> L35
        Objects.requireNonNull(r03);     // Catch: IOException -> L35
        if ((r03 instanceof CharSequence) == false) goto L23;
        CharSequence r04 = (CharSequence) r03;     // Catch: IOException -> L35
    L24:
        r94.append(r04);     // Catch: IOException -> L35
    L25:
        if (r75.hasNext() == false) goto L33;
        r94.append((String) r83.f16851b);     // Catch: IOException -> L35
        Object r05 = r75.next();     // Catch: IOException -> L35
        Objects.requireNonNull(r05);     // Catch: IOException -> L35
        if ((r05 instanceof CharSequence) == false) goto L30;
        CharSequence r06 = (CharSequence) r05;     // Catch: IOException -> L35
    L31:
        r94.append(r06);     // Catch: IOException -> L35
        goto L25
    L30:
        r06 = r05.toString();     // Catch: IOException -> L35
        goto L31
    L23:
        r04 = r03.toString();     // Catch: IOException -> L35
    L33:
        this.f10042b = r94.toString().getBytes(Charset.forName("US-ASCII"));
    }

    public r() {
        this.f10041a = new LinkedHashMap(0);
        this.f10042b = new byte[0];
    }
}
