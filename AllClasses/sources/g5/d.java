package g5;

import javax.security.auth.x500.X500Principal;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f12163a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12164b;

    /* renamed from: c, reason: collision with root package name */
    public int f12165c;

    /* renamed from: d, reason: collision with root package name */
    public int f12166d;

    /* renamed from: e, reason: collision with root package name */
    public int f12167e;

    /* renamed from: f, reason: collision with root package name */
    public int f12168f;
    public char[] g;

    public d(X500Principal r22) {
        String r23 = r22.getName("RFC2253");
        this.f12163a = r23;
        this.f12164b = r23.length();
    }

    public final int a(int r11) {
        int r02 = r11 + 1;
        int r12 = this.f12164b;
        String r22 = this.f12163a;
        if (r02 >= r12) goto L31;
        char[] r13 = this.g;
        char r112 = r13[r11];
        if (r112 < '0') goto L8;
        if (r112 > '9') goto L8;
        int r113 = r112 - '0';
    L14:
        char r03 = r13[r02];
        if (r03 < '0') goto L18;
        if (r03 > '9') goto L18;
        int r04 = r03 - '0';
    L25:
        return (r113 << 4) + r04;
    L18:
        if (r03 < 'a') goto L21;
        if (r03 > 'f') goto L21;
        r04 = r03 - 'W';
    L21:
        if (r03 < 'A') goto L27;
        if (r03 > 'F') goto L27;
        r04 = r03 - '7';
    L27:
        throw new IllegalStateException("Malformed DN: " + r22);
    L8:
        if (r112 < 'a') goto L11;
        if (r112 > 'f') goto L11;
        r113 = r112 - 'W';
    L11:
        if (r112 < 'A') goto L29;
        if (r112 > 'F') goto L29;
        r113 = r112 - '7';
    L29:
        throw new IllegalStateException("Malformed DN: " + r22);
    L31:
        throw new IllegalStateException("Malformed DN: " + r22);
    }

    public final char b() {
        int r02 = this.f12165c + 1;
        this.f12165c = r02;
        int r22 = this.f12164b;
        if (r02 == r22) goto L46;
        char r32 = this.g[r02];
        if (r32 != ' ') goto L7;
    L44:
        return r32;
    L7:
        if (r32 == '%') goto L44;
        if (r32 == '\\') goto L44;
        if (r32 == '_') goto L44;
        if (r32 == '\"') goto L44;
        if (r32 == '#') goto L44;
        switch(r32) {
            case 42: goto L44;
            case 43: goto L44;
            case 44: goto L44;
            default: goto L17;
        };
    L17:
        switch(r32) {
            case 59: goto L44;
            case 60: goto L44;
            case 61: goto L44;
            case 62: goto L44;
            default: goto L18;
        };
    L18:
        int r03 = a(r02);
        this.f12165c++;
        if (r03 >= 128) goto L22;
    L43:
        return (char) r03;
    L22:
        if (r03 < 192) goto L51;
        if (r03 > 247) goto L51;
        if (r03 > 223) goto L29;
        r03 = r03 & 31;
        int r6 = 1;
    L32:
        int r7 = 0;
    L33:
        if (r7 >= r6) goto L43;
        int r8 = this.f12165c;
        int r9 = r8 + 1;
        this.f12165c = r9;
        if (r9 == r22) goto L51;
        if (this.g[r9] != '\\') goto L51;
        int r82 = r8 + 2;
        this.f12165c = r82;
        int r83 = a(r82);
        this.f12165c++;
        if ((r83 & 192) != 128) goto L51;
        r03 = (r03 << 6) + (r83 & 63);
        r7 = r7 + 1;
        goto L33
    L29:
        if (r03 > 239) goto L31;
        r03 = r03 & 15;
        r6 = 2;
        goto L32
    L31:
        r03 = r03 & 7;
        r6 = 3;
    L51:
        return '?';
    L46:
        throw new IllegalStateException("Unexpected end of DN: " + this.f12163a);
    }

    public final String c() {
    L2:
        int r02 = this.f12165c;
        int r12 = this.f12164b;
        if (r02 >= r12) goto L7;
        if (this.g[r02] != ' ') goto L7;
        this.f12165c = r02 + 1;
    L7:
        if (r02 != r12) goto L10;
        return null;
    L10:
        this.f12166d = r02;
        this.f12165c = r02 + 1;
    L11:
        int r03 = this.f12165c;
        if (r03 >= r12) goto L17;
        char r42 = this.g[r03];
        if (r42 == '=') goto L17;
        if (r42 == ' ') goto L17;
        this.f12165c = r03 + 1;
    L17:
        String r43 = this.f12163a;
        if (r03 >= r12) goto L59;
        this.f12167e = r03;
        if (this.g[r03] != ' ') goto L33;
    L21:
        int r04 = this.f12165c;
        if (r04 >= r12) goto L28;
        char r6 = this.g[r04];
        if (r6 == '=') goto L28;
        if (r6 != ' ') goto L28;
        this.f12165c = r04 + 1;
    L28:
        if (this.g[r04] != '=') goto L32;
        if (r04 != r12) goto L33;
    L32:
        throw new IllegalStateException("Unexpected end of DN: " + r43);
    L33:
        this.f12165c++;
    L34:
        int r05 = this.f12165c;
        if (r05 >= r12) goto L39;
        if (this.g[r05] != ' ') goto L39;
        this.f12165c = r05 + 1;
    L39:
        int r06 = this.f12167e;
        int r13 = this.f12166d;
        if ((r06 - r13) <= 4) goto L56;
        char[] r22 = this.g;
        if (r22[r13 + 3] != '.') goto L56;
        char r44 = r22[r13];
        if (r44 == 'O') goto L48;
        if (r44 != 'o') goto L56;
    L48:
        if (r22[r13 + 1] == 'I') goto L52;
        if (r22[r13 + 1] != 'i') goto L56;
    L52:
        if (r22[r13 + 2] != 'D') goto L54;
    L55:
        this.f12166d = r13 + 4;
        goto L56
    L54:
        if (r22[r13 + 2] == 'd') goto L55;
    L56:
        char[] r23 = this.g;
        int r32 = this.f12166d;
        return new String(r23, r32, r06 - r32);
    L59:
        throw new IllegalStateException("Unexpected end of DN: " + r43);
    }
}
