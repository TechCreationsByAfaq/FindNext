package h4;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* renamed from: h4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1143b {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f12239a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f12240b = null;

    static {
        f12239a = Charset.defaultCharset();
        Charset r02 = null;
        Charset r12 = Charset.forName("SJIS");     // Catch: UnsupportedCharsetException -> L5
    L6:
        f12240b = r12;
        Charset.forName("GB2312");     // Catch: UnsupportedCharsetException -> L16
    L20:
        r02 = Charset.forName("EUC_JP");     // Catch: UnsupportedCharsetException -> L17
    L9:
        Charset r13 = f12240b;
        if (r13 != null) goto L12;
    L13:
        if (r02 == null) goto L25;
        r02.equals(f12239a);
        return;
    L25:
        return;
    L12:
        if (r13.equals(f12239a) == false) goto L13;
        return;
    L5:
        r12 = null;
        goto L6
    }
}
