package G;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: c, reason: collision with root package name */
    public static final V f2378c = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2379a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2380b;

    static {
        f2378c = new V(127);
    }

    public V(int r22) {
        if ((r22 & 4) == 0) goto L5;
        int r02 = 0;
    L7:
        if ((r22 & 8) == 0) goto L9;
        int r23 = -1;
    L10:
        this.f2379a = r02;
        this.f2380b = r23;
        return;
    L9:
        r23 = 7;
        goto L10
    L5:
        r02 = 4;
        goto L7
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof V) == true) goto L8;
        return false;
    L8:
        V r62 = (V) r6;
        r62.getClass();
        if (S0.n.a(-1, -1) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L15;
        return false;
    L15:
        if (S0.o.a(this.f2379a, r62.f2379a) == true) goto L18;
        return false;
    L18:
        if (S0.l.a(this.f2380b, r62.f2380b) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L24;
        return false;
    L24:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L27;
        return false;
    L27:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        return (((((-31) * 31) + this.f2379a) * 31) + this.f2380b) * 29791;
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + S0.n.b(-1) + ", autoCorrectEnabled=null, keyboardType=" + S0.o.b(this.f2379a) + ", imeAction=" + S0.l.b(this.f2380b) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }
}
