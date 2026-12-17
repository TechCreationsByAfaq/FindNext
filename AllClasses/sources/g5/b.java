package g5;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12154a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12155b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12156c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f12157d;

    public b(boolean r12) {
        this.f12154a = r12;
    }

    public void a(EnumC1132a... r42) {
        if (this.f12154a == false) goto L11;
        String[] r02 = new String[r42.length];
        int r12 = 0;
    L6:
        if (r12 >= r42.length) goto L8;
        r02[r12] = r42[r12].f12153a;
        r12 = r12 + 1;
        goto L6
    L8:
        this.f12156c = r02;
        return;
    L11:
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.String[]] */
    public void b(m... r42) {
        if (this.f12154a == false) goto L15;
        if (r42.length == 0) goto L13;
        ?? r02 = new String[r42.length];
        int r12 = 0;
    L8:
        if (r12 >= r42.length) goto L10;
        r02[r12] = r42[r12].f12201a;
        r12 = r12 + 1;
        goto L8
    L10:
        this.f12157d = r02;
        return;
    L13:
        throw new IllegalArgumentException("At least one TlsVersion is required");
    L15:
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.String[]] */
    public b(c r22) {
        this.f12154a = r22.f12159a;
        this.f12156c = r22.f12160b;
        this.f12157d = r22.f12161c;
        this.f12155b = r22.f12162d;
    }
}
