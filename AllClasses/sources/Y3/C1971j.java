package y3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: y3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1971j extends AbstractC1966e {

    /* renamed from: b, reason: collision with root package name */
    public static final C1971j f17075b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1971j f17076c = null;

    static {
        f17075b = new C1971j(Collections.singletonList("__name__"));
        f17076c = new C1971j(Collections.emptyList());
    }

    public static C1971j k(String r8) {
        ArrayList r02 = new ArrayList();
        StringBuilder r12 = new StringBuilder();
        int r22 = 0;
        boolean r32 = false;
    L4:
        if (r22 >= r8.length()) goto L26;
        char r42 = r8.charAt(r22);
        if (r42 != '\\') goto L13;
        r22 = r22 + 1;
        if (r22 == r8.length()) goto L11;
        r12.append(r8.charAt(r22));
    L25:
        r22 = r22 + 1;
        goto L4
    L11:
        throw new IllegalArgumentException("Trailing escape character is not allowed");
    L13:
        if (r42 != '.') goto L22;
        if (r32 == true) goto L20;
        String r13 = r12.toString();
        if (r13.isEmpty() == true) goto L19;
        StringBuilder r43 = new StringBuilder();
        r02.add(r13);
        r12 = r43;
        goto L25
    L19:
        throw new IllegalArgumentException(f5.f.s("Invalid field path (", r8, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
    L20:
        r12.append(r42);
        goto L25
    L22:
        if (r42 != '`') goto L24;
        r32 = !r32;
        goto L25
    L24:
        r12.append(r42);
        goto L25
    L26:
        String r14 = r12.toString();
        if (r14.isEmpty() == true) goto L31;
        r02.add(r14);
        return new C1971j(r02);
    L31:
        throw new IllegalArgumentException(f5.f.s("Invalid field path (", r8, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
    }

    @Override // y3.AbstractC1966e
    public final String c() {
        StringBuilder r02 = new StringBuilder();
        int r22 = 0;
    L3:
        List r32 = this.f17066a;
        if (r22 >= r32.size()) goto L34;
        if (r22 <= 0) goto L7;
        r02.append(".");
    L7:
        String r33 = ((String) r32.get(r22)).replace("\\", "\\\\").replace("`", "\\`");
        if (r33.isEmpty() == true) goto L30;
        char r42 = r33.charAt(0);
        if (r42 == '_') goto L17;
        if (r42 < 'a') goto L14;
        if (r42 <= 'z') goto L17;
    L14:
        if (r42 < 'A') goto L30;
        if (r42 > 'Z') goto L30;
    L17:
        int r43 = 1;
    L19:
        if (r43 >= r33.length()) goto L32;
        char r11 = r33.charAt(r43);
        if (r11 == '_') goto L31;
        if (r11 < 'a') goto L24;
        if (r11 <= 'z') goto L31;
    L24:
        if (r11 < 'A') goto L27;
        if (r11 <= 'Z') goto L31;
    L27:
        if (r11 < '0') goto L30;
        if (r11 > '9') goto L30;
    L31:
        r43 = r43 + 1;
    L32:
        r02.append(r33);
        r22 = r22 + 1;
    L30:
        r33 = "`" + r33 + '`';
        goto L32
    L34:
        return r02.toString();
    }

    @Override // y3.AbstractC1966e
    public final AbstractC1966e e(List r22) {
        return new C1971j(r22);
    }
}
