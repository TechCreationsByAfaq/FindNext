package i5;

import B.K;

/* renamed from: i5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1211a {

    /* renamed from: a, reason: collision with root package name */
    public final String f12620a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12621b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12622c;

    public C1211a(K r42) {
        String r02 = (String) r42.f295c;
        this.f12620a = (String) r42.f296d;
        int r12 = r42.f294b;
        if (r12 == (-1)) goto L6;
    L13:
        this.f12621b = r12;
        this.f12622c = r42.toString();
        return;
    L6:
        if (r02.equals("http") == false) goto L10;
        int r03 = 80;
    L8:
        r12 = r03;
        goto L13
    L10:
        if (r02.equals("https") == false) goto L12;
        r03 = 443;
        goto L8
    L12:
        r12 = -1;
        goto L13
    }

    public static int a(char r22) {
        if (r22 < '0') goto L9;
        if (r22 > '9') goto L9;
        return r22 - '0';
    L9:
        if (r22 < 'a') goto L15;
        if (r22 > 'f') goto L15;
        return r22 - 'W';
    L15:
        if (r22 >= 'A') goto L17;
        return -1;
    L17:
        if (r22 <= 'F') goto L19;
        return -1;
    L19:
        return r22 - '7';
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C1211a) == true) goto L5;
    L7:
        return false;
    L5:
        if (((C1211a) r22).f12622c.equals(this.f12622c) == false) goto L7;
        return true;
    }

    public final int hashCode() {
        return this.f12622c.hashCode();
    }

    public final String toString() {
        return this.f12622c;
    }
}
