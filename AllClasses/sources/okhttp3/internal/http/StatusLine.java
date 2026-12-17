package okhttp3.internal.http;

import K5.m;
import java.net.ProtocolException;
import kotlin.jvm.internal.l;
import okhttp3.Protocol;

/* loaded from: classes.dex */
public final class StatusLine {

    /* renamed from: d, reason: collision with root package name */
    public static final Companion f14524d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Protocol f14525a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14526b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14527c;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static StatusLine a(String r8) {
            l.g(r8, "statusLine");
            if (m.i0(r8, "HTTP/1.", false) == false) goto L19;
            int r12 = 9;
            if (r8.length() < 9) goto L17;
            if (r8.charAt(8) != ' ') goto L17;
            int r02 = r8.charAt(7) - '0';
            if (r02 != 0) goto L11;
            Protocol r03 = Protocol.f14314c;
        L21:
            int r6 = r12 + 3;
            if (r8.length() < r6) goto L37;
            String r52 = r8.substring(r12, r6);     // Catch: NumberFormatException -> L34
            l.f(r52, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: NumberFormatException -> L34
            int r53 = Integer.parseInt(r52);     // Catch: NumberFormatException -> L34
            if (r8.length() > r6) goto L27;
            String r82 = "";
        L33:
            return new StatusLine(r03, r53, r82);
        L27:
            if (r8.charAt(r6) != ' ') goto L30;
            r82 = r8.substring(r12 + 4);
            l.f(r82, "this as java.lang.String).substring(startIndex)");
            goto L33
        L30:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        L35:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        L37:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        L11:
            if (r02 != 1) goto L14;
            r03 = Protocol.f14315d;
            goto L21
        L14:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        L17:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        L19:
            if (m.i0(r8, "ICY ", false) == false) goto L39;
            r03 = Protocol.f14314c;
            r12 = 4;
            goto L21
        L39:
            throw new ProtocolException(l.k(r8, "Unexpected status line: "));
        }

        private Companion() {
        }
    }

    static {
        f14524d = new Companion(0);
    }

    public StatusLine(Protocol r22, int r32, String r42) {
        l.g(r22, "protocol");
        l.g(r42, "message");
        this.f14525a = r22;
        this.f14526b = r32;
        this.f14527c = r42;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        Protocol r12 = Protocol.f14314c;
        if (this.f14525a != r12) goto L5;
        r02.append("HTTP/1.0");
    L6:
        r02.append(' ');
        r02.append(this.f14526b);
        r02.append(' ');
        r02.append(this.f14527c);
        String r03 = r02.toString();
        l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    L5:
        r02.append("HTTP/1.1");
        goto L6
    }
}
