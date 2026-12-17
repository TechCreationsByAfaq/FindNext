package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0680v f9201a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9202b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f9203c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9204d;

    public W(AbstractC0680v r42, String r52, Object[] r6) {
        this.f9201a = r42;
        this.f9202b = r52;
        this.f9203c = r6;
        char r43 = r52.charAt(0);
        if (r43 >= 55296) goto L5;
        this.f9204d = r43;
        return;
    L5:
        int r44 = r43 & 8191;
        int r02 = 1;
        int r12 = 13;
    L6:
        int r22 = r02 + 1;
        char r03 = r52.charAt(r02);
        if (r03 < 55296) goto L9;
        r44 = r44 | ((r03 & 8191) << r12);
        r12 = r12 + 13;
        r02 = r22;
        goto L6
    L9:
        this.f9204d = r44 | (r03 << r12);
    }

    public final AbstractC0660a a() {
        return this.f9201a;
    }

    public final Object[] b() {
        return this.f9203c;
    }

    public final String c() {
        return this.f9202b;
    }

    public final int d() {
        int r02 = this.f9204d;
        if ((r02 & 1) == 0) goto L7;
        return 1;
    L7:
        if ((r02 & 4) != 4) goto L10;
        return 3;
    L10:
        return 2;
    }
}
