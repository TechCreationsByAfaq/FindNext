package K5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class c implements Iterator, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3502a;

    /* renamed from: b, reason: collision with root package name */
    public int f3503b;

    /* renamed from: c, reason: collision with root package name */
    public int f3504c;

    /* renamed from: d, reason: collision with root package name */
    public int f3505d;

    /* renamed from: e, reason: collision with root package name */
    public int f3506e;

    public c(String r22) {
        kotlin.jvm.internal.l.g(r22, "string");
        this.f3502a = r22;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r02 = this.f3503b;
        if (r02 == 0) goto L7;
        if (r02 == 1) goto L6;
        return false;
    L6:
        return true;
    L7:
        int r32 = 2;
        if (this.f3506e >= 0) goto L11;
        this.f3503b = 2;
        return false;
    L11:
        String r03 = this.f3502a;
        int r12 = r03.length();
        int r42 = this.f3504c;
        int r52 = r03.length();
    L12:
        if (r42 >= r52) goto L25;
        char r6 = r03.charAt(r42);
        if (r6 == '\n') goto L17;
        if (r6 == '\r') goto L17;
        r42 = r42 + 1;
    L17:
        if (r6 != '\r') goto L23;
        int r13 = r42 + 1;
        if (r13 >= r03.length()) goto L23;
        if (r03.charAt(r13) != '\n') goto L23;
    L24:
        r12 = r42;
    L26:
        this.f3503b = 1;
        this.f3506e = r32;
        this.f3505d = r12;
        return true;
    L23:
        r32 = 1;
        goto L24
    L25:
        r32 = -1;
        goto L26
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.f3503b = 0;
        int r02 = this.f3505d;
        int r12 = this.f3504c;
        this.f3504c = this.f3506e + r02;
        return this.f3502a.subSequence(r12, r02).toString();
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
