package okhttp3.internal.ws;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class WebSocketExtensions {
    public static final Companion g = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14823a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f14824b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14825c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f14826d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14827e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14828f;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        g = new Companion(0);
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof WebSocketExtensions) == true) goto L8;
        return false;
    L8:
        WebSocketExtensions r53 = (WebSocketExtensions) r52;
        boolean r12 = r53.f14823a;
        if (this.f14823a == r12) goto L12;
        return false;
    L12:
        if (l.c(this.f14824b, r53.f14824b) == true) goto L15;
        return false;
    L15:
        if (this.f14825c == r53.f14825c) goto L18;
        return false;
    L18:
        if (l.c(this.f14826d, r53.f14826d) == true) goto L21;
        return false;
    L21:
        if (this.f14827e == r53.f14827e) goto L24;
        return false;
    L24:
        if (this.f14828f == r53.f14828f) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int r02 = 1;
        boolean r12 = this.f14823a;
        int r13 = r12;
        if (r12 == 0) goto L5;
        r13 = 1;
    L5:
        int r14 = r13 * 31;
        int r22 = 0;
        Integer r32 = this.f14824b;
        if (r32 != null) goto L8;
        int r33 = 0;
    L9:
        int r15 = (r14 + r33) * 31;
        boolean r34 = this.f14825c;
        int r35 = r34;
        if (r34 == 0) goto L12;
        r35 = 1;
    L12:
        int r16 = (r15 + r35) * 31;
        Integer r36 = this.f14826d;
        if (r36 == null) goto L16;
        r22 = r36.hashCode();
    L16:
        int r17 = (r16 + r22) * 31;
        boolean r23 = this.f14827e;
        int r24 = r23;
        if (r23 == 0) goto L19;
        r24 = 1;
    L19:
        int r18 = (r17 + r24) * 31;
        boolean r25 = this.f14828f;
        if (r25 == true) goto L24;
        r02 = r25 ? 1 : 0;
    L24:
        return r18 + r02;
    L8:
        r33 = r32.hashCode();
        goto L9
    }

    public final String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f14823a + ", clientMaxWindowBits=" + this.f14824b + ", clientNoContextTakeover=" + this.f14825c + ", serverMaxWindowBits=" + this.f14826d + ", serverNoContextTakeover=" + this.f14827e + ", unknownValues=" + this.f14828f + ')';
    }

    public WebSocketExtensions(boolean r12, Integer r22, boolean r32, Integer r42, boolean r52, boolean r6) {
        this.f14823a = r12;
        this.f14824b = r22;
        this.f14825c = r32;
        this.f14826d = r42;
        this.f14827e = r52;
        this.f14828f = r6;
    }
}
