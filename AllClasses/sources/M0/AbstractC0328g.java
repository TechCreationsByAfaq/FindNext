package M0;

import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: M0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0328g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0327f f3743a = null;

    static {
        f3743a = new C0327f(6, "", null);
    }

    public static final ArrayList a(List r9, int r10, int r11) {
        if (r10 > r11) goto L21;
        if (r9 == null) goto L26;
        ArrayList r12 = new ArrayList(r9.size());
        int r22 = r9.size();
        int r32 = 0;
        int r42 = 0;
    L7:
        if (r42 >= r22) goto L12;
        Object r52 = r9.get(r42);
        C0325d r6 = (C0325d) r52;
        if (c(r10, r11, r6.f3736b, r6.f3737c) == false) goto L11;
        r12.add(r52);
    L11:
        r42 = r42 + 1;
        goto L7
    L12:
        ArrayList r92 = new ArrayList(r12.size());
        int r23 = r12.size();
    L13:
        if (r32 >= r23) goto L16;
        C0325d r43 = (C0325d) r12.get(r32);
        r92.add(new C0325d(r43.f3735a, Math.max(r10, r43.f3736b) - r10, Math.min(r11, r43.f3737c) - r10, r43.f3738d));
        r32 = r32 + 1;
        goto L13
    L16:
        if (r92.isEmpty() == false) goto L19;
        return null;
    L19:
        return r92;
    L26:
        return null;
    L21:
        throw new IllegalArgumentException(("start (" + r10 + ") should be less than or equal to end (" + r11 + ')').toString());
    }

    public static final List b(C0327f r7, int r8, int r9) {
        if (r8 != r9) goto L5;
        return null;
    L5:
        List r12 = r7.f3740b;
        if (r12 != null) goto L8;
        return null;
    L8:
        if (r8 == 0) goto L10;
    L12:
        ArrayList r72 = new ArrayList(r12.size());
        int r02 = r12.size();
        int r22 = 0;
        int r32 = 0;
    L13:
        if (r32 >= r02) goto L18;
        Object r42 = r12.get(r32);
        C0325d r52 = (C0325d) r42;
        if (c(r8, r9, r52.f3736b, r52.f3737c) == false) goto L17;
        r72.add(r42);
    L17:
        r32 = r32 + 1;
        goto L13
    L18:
        ArrayList r03 = new ArrayList(r72.size());
        int r13 = r72.size();
    L19:
        if (r22 >= r13) goto L21;
        C0325d r33 = (C0325d) r72.get(r22);
        r03.add(new C0325d(r33.f3735a, AbstractC0984a.w(r33.f3736b, r8, r9) - r8, AbstractC0984a.w(r33.f3737c, r8, r9) - r8));
        r22 = r22 + 1;
        goto L19
    L21:
        return r03;
    L10:
        if (r9 < r7.f3739a.length()) goto L12;
        return r12;
    }

    public static final boolean c(int r42, int r52, int r6, int r7) {
        if (Math.max(r42, r6) >= Math.min(r52, r7)) goto L5;
        return true;
    L5:
        if (r42 > r6) goto L16;
        if (r7 > r52) goto L16;
        if (r52 != r7) goto L30;
        if (r6 != r7) goto L10;
        boolean r12 = true;
    L11:
        if (r42 != r52) goto L13;
        boolean r32 = true;
    L14:
        if (r12 != r32) goto L16;
        return true;
    L13:
        r32 = false;
        goto L14
    L10:
        r12 = false;
        goto L11
    L30:
        return true;
    L16:
        if (r6 > r42) goto L28;
        if (r52 > r7) goto L28;
        if (r7 != r52) goto L31;
        if (r42 != r52) goto L21;
        boolean r43 = true;
    L22:
        if (r6 != r7) goto L24;
        boolean r53 = true;
    L25:
        if (r43 != r53) goto L28;
        return true;
    L24:
        r53 = false;
        goto L25
    L21:
        r43 = false;
        goto L22
    L31:
        return true;
    L28:
        return false;
    }
}
