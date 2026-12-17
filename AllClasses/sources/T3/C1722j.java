package t3;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import y3.C1971j;

/* renamed from: t3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1722j {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f15553b = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1971j f15554a;

    static {
        f15553b = Pattern.compile("[~*/\\[\\]]");
        C1971j r02 = C1971j.f17075b;
    }

    public C1722j(List r22) {
        C1971j r02 = C1971j.f17075b;
        if (r22.isEmpty() == false) goto L5;
        C1971j r23 = C1971j.f17076c;
    L6:
        this.f15554a = r23;
        return;
    L5:
        r23 = new C1971j(r22);
        goto L6
    }

    public static C1722j a(String r32) {
        if (f15553b.matcher(r32).find() == true) goto L9;
        return b(r32.split("\\.", -1));
    L7:
        throw new IllegalArgumentException(f5.f.s("Invalid field path (", r32, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
    L9:
        throw new IllegalArgumentException("Use FieldPath.of() for field names containing '~*/[]'.");
    }

    public static C1722j b(String... r6) {
        if (r6.length <= 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L24;
        int r03 = 0;
    L9:
        if (r03 >= r6.length) goto L22;
        String r32 = r6[r03];
        if (r32 != null) goto L13;
    L15:
        boolean r33 = false;
    L16:
        StringBuilder r42 = new StringBuilder("Invalid field name at argument ");
        r03 = r03 + 1;
        r42.append(r03);
        r42.append(". Field names must not be null or empty.");
        String r43 = r42.toString();
        Object[] r52 = new Object[0];
        if (r33 == true) goto L9;
        throw new IllegalArgumentException(String.format(r43, r52));
    L13:
        if (r32.isEmpty() == true) goto L15;
        r33 = true;
        goto L16
    L22:
        return new C1722j(Arrays.asList(r6));
    L24:
        throw new IllegalArgumentException("Invalid field path. Provided path must not be empty.");
    L5:
        r02 = false;
        goto L6
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (C1722j.class == r32.getClass()) goto L10;
        return false;
    L10:
        return this.f15554a.equals(((C1722j) r32).f15554a);
    }

    public final int hashCode() {
        return this.f15554a.hashCode();
    }

    public final String toString() {
        return this.f15554a.c();
    }
}
