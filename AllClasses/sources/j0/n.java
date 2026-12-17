package j0;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final n f12652b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final n f12653c = null;

    /* renamed from: a, reason: collision with root package name */
    public final U.d f12654a;

    static {
        f12652b = new n();
        f12653c = new n();
    }

    public n() {
        this.f12654a = new U.d(new o[16]);
    }

    public final boolean a(B5.c r15) {
        if (this == f12652b) goto L73;
        if (this == f12653c) goto L71;
        U.d r02 = this.f12654a;
        if (r02.m() == false) goto L69;
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L67;
        Object[] r03 = r02.f6954a;
        int r32 = 0;
        boolean r42 = false;
    L11:
        AbstractC1005p r52 = ((AbstractC1005p) ((o) r03[r32])).f11168a;
        if (r52.f11180r == false) goto L66;
        U.d r6 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r8 = r52.f11173f;
        if (r8 != null) goto L16;
        AbstractC0124f.b(r6, r52);
    L18:
        if (r6.m() == false) goto L62;
        AbstractC1005p r53 = (AbstractC1005p) r6.o(r6.f6956c - 1);
        if ((r53.f11171d & 1024) == 0) goto L21;
    L22:
        if (r53 == null) goto L18;
        if ((r53.f11170c & 1024) != 0) goto L25;
        r53 = r53.f11173f;
        goto L22
    L25:
        U.d r10 = null;
    L26:
        if (r53 == null) goto L18;
        if ((r53 instanceof r) == true) goto L29;
        if ((r53.f11170c & 1024) == 0) goto L38;
        boolean r11 = true;
    L39:
        if (r11 == false) goto L60;
        if ((r53 instanceof AbstractC0132n) == false) goto L60;
        AbstractC1005p r112 = ((AbstractC0132n) r53).f1296t;
        int r122 = 0;
    L43:
        if (r112 == null) goto L58;
        if ((r112.f11170c & 1024) == 0) goto L47;
        boolean r13 = true;
    L48:
        if (r13 == false) goto L57;
        r122 = r122 + 1;
        if (r122 != 1) goto L52;
        r53 = r112;
        goto L57
    L52:
        if (r10 != null) goto L54;
        r10 = new U.d(new AbstractC1005p[16]);
    L54:
        if (r53 == null) goto L56;
        r10.b(r53);
        r53 = null;
    L56:
        r10.b(r112);
    L57:
        r112 = r112.f11173f;
        goto L43
    L47:
        r13 = false;
        goto L48
    L58:
        if (r122 == 1) goto L26;
    L60:
        r53 = AbstractC0124f.f(r10);
        goto L26
    L38:
        r11 = false;
        goto L39
    L29:
        r r54 = (r) r53;
        if (r54.u0().f12642a == false) goto L32;
        boolean r55 = ((Boolean) r15.invoke(r54)).booleanValue();
    L33:
        if (r55 == false) goto L60;
        r42 = true;
        goto L62
    L32:
        r55 = AbstractC1215d.i(r54, 7, r15);
        goto L33
    L21:
        AbstractC0124f.b(r6, r53);
    L62:
        r32 = r32 + 1;
        if (r32 < r12) goto L11;
        return r42;
    L16:
        r6.b(r8);
        goto L18
    L66:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L67:
        return false;
    L69:
        throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
    L71:
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
    L73:
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
    }
}
