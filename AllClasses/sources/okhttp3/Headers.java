package okhttp3;

import C5.a;
import K5.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import o5.C1507g;
import okhttp3.internal.Util;
import p5.AbstractC1551q;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class Headers implements Iterable<C1507g>, a {

    /* renamed from: b, reason: collision with root package name */
    public static final Companion f14232b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String[] f14233a;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f14234a;

        public Builder() {
            this.f14234a = new ArrayList(20);
        }

        public final void a(String r22, String r32) {
            l.g(r22, "name");
            l.g(r32, "value");
            Headers.f14232b.getClass();
            Companion.a(r22);
            Companion.b(r32, r22);
            b(r22, r32);
        }

        public final void b(String r22, String r32) {
            l.g(r22, "name");
            l.g(r32, "value");
            ArrayList r02 = this.f14234a;
            r02.add(r22);
            r02.add(f.C0(r32).toString());
        }

        public final Headers c() {
            Object[] r12 = this.f14234a.toArray(new String[0]);
            if (r12 == null) goto L7;
            return new Headers((String[]) r12);
        L7:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public final void d(String r42) {
            l.g(r42, "name");
            int r02 = 0;
        L3:
            ArrayList r12 = this.f14234a;
            if (r02 >= r12.size()) goto L9;
            if (r42.equalsIgnoreCase((String) r12.get(r02)) == false) goto L8;
            r12.remove(r02);
            r12.remove(r02);
            r02 = r02 - 2;
        L8:
            r02 = r02 + 2;
            goto L3
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static void a(String r7) {
            if (r7.length() <= 0) goto L15;
            int r22 = r7.length();
            int r32 = 0;
        L5:
            if (r32 >= r22) goto L13;
            int r42 = r32 + 1;
            char r52 = r7.charAt(r32);
            if ('!' > r52) goto L12;
            if (r52 >= 127) goto L12;
            r32 = r42;
        L12:
            throw new IllegalArgumentException(Util.i("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r52), Integer.valueOf(r32), r7}).toString());
        L13:
            return;
        L15:
            throw new IllegalArgumentException("name is empty");
        }

        public static void b(String r7, String r8) {
            int r12 = r7.length();
            int r32 = 0;
        L3:
            if (r32 >= r12) goto L18;
            int r42 = r32 + 1;
            char r52 = r7.charAt(r32);
            if (r52 == '\t') goto L17;
            if (' ' > r52) goto L11;
            if (r52 < 127) goto L17;
        L11:
            String r02 = Util.i("Unexpected char %#04x at %d in %s value", new Object[]{Integer.valueOf(r52), Integer.valueOf(r32), r8});
            if (Util.q(r8) == false) goto L14;
            String r72 = "";
        L16:
            throw new IllegalArgumentException(l.k(r72, r02).toString());
        L14:
            r72 = l.k(r7, ": ");
        L17:
            r32 = r42;
            goto L3
        }

        public static Headers c(String... r6) {
            if ((r6.length % 2) != 0) goto L20;
            String[] r62 = (String[]) r6.clone();
            int r02 = r62.length;
            int r22 = 0;
            int r32 = 0;
        L5:
            if (r32 >= r02) goto L11;
            int r42 = r32 + 1;
            String r52 = r62[r32];
            if (r52 == null) goto L10;
            r62[r32] = f.C0(r52).toString();
            r32 = r42;
            goto L5
        L10:
            throw new IllegalArgumentException("Headers cannot be null");
        L11:
            int r03 = AbstractC1812s.c(0, r62.length - 1, 2);
            if (r03 < 0) goto L18;
        L13:
            int r12 = r22 + 2;
            String r33 = r62[r22];
            String r43 = r62[r22 + 1];
            a(r33);
            b(r43, r33);
            if (r22 == r03) goto L18;
            r22 = r12;
        L18:
            return new Headers(r62);
        L20:
            throw new IllegalArgumentException("Expected alternating header names and values");
        }

        private Companion() {
        }
    }

    static {
        f14232b = new Companion(0);
    }

    public Headers(String[] r12) {
        this.f14233a = r12;
    }

    public final String c(String r6) {
        l.g(r6, "name");
        f14232b.getClass();
        String[] r02 = this.f14233a;
        int r12 = r02.length - 2;
        int r22 = AbstractC1812s.c(r12, 0, -2);
        if (r22 > r12) goto L10;
    L4:
        int r32 = r12 - 2;
        if (r6.equalsIgnoreCase(r02[r12]) == true) goto L14;
        if (r12 == r22) goto L10;
        r12 = r32;
        goto L4
    L14:
        return r02[r12 + 1];
    L10:
        return null;
    }

    public final String e(int r22) {
        String[] r02 = this.f14233a;
        return r02[r22 * 2];
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof Headers) == false) goto L7;
        String[] r23 = ((Headers) r22).f14233a;
        if (Arrays.equals(this.f14233a, r23) == false) goto L7;
        return true;
    L7:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14233a);
    }

    @Override // java.lang.Iterable
    public final Iterator<C1507g> iterator() {
        int r02 = size();
        C1507g[] r12 = new C1507g[r02];
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L6;
        r12[r22] = new C1507g(e(r22), l(r22));
        r22 = r22 + 1;
        goto L3
    L6:
        return l.i(r12);
    }

    public final Builder k() {
        Builder r02 = new Builder();
        AbstractC1551q.l0(r02.f14234a, this.f14233a);
        return r02;
    }

    public final String l(int r22) {
        String[] r02 = this.f14233a;
        return r02[(r22 * 2) + 1];
    }

    public final int size() {
        return this.f14233a.length / 2;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        int r12 = size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        int r32 = r22 + 1;
        String r42 = e(r22);
        String r23 = l(r22);
        r02.append(r42);
        r02.append(": ");
        if (Util.q(r42) == false) goto L7;
        r23 = "██";
    L7:
        r02.append(r23);
        r02.append("\n");
        r22 = r32;
        goto L3
    L8:
        String r03 = r02.toString();
        l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    }
}
