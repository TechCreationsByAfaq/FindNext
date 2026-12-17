package B3;

import A.AbstractC0028w;
import K.C0272m;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.widget.TextView;
import com.google.protobuf.AbstractC0911k;
import d4.AbstractC0984a;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.text.BreakIterator;
import java.util.Locale;
import java.util.WeakHashMap;
import o.AbstractC1431Z;
import o.C1433a0;
import o.RunnableC1426U;
import p5.AbstractC1544j;

/* renamed from: B3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0089n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f637a;

    /* renamed from: b, reason: collision with root package name */
    public int f638b;

    /* renamed from: c, reason: collision with root package name */
    public int f639c;

    /* renamed from: d, reason: collision with root package name */
    public Object f640d;

    /* renamed from: e, reason: collision with root package name */
    public Object f641e;

    public /* synthetic */ C0089n() {
        this.f637a = 2;
    }

    public static C0089n c(AbstractC0911k r22, int r32, int r42) {
        if (r32 < 0) goto L24;
        if (r32 >= 8) goto L24;
        if (r42 < 0) goto L22;
        if (r22.size() <= 0) goto L14;
        if (r42 != 0) goto L14;
        throw new C0088m(f5.f.q(r42, "Invalid hash count: "));
    L14:
        if (r22.size() != 0) goto L20;
        if (r32 == 0) goto L20;
        throw new C0088m(f5.f.q(r32, "Expected padding of 0 when bitmap length is 0, but got "));
    L20:
        return new C0089n(r22, r32, r42);
    L22:
        throw new C0088m(f5.f.q(r42, "Invalid hash count: "));
    L24:
        throw new C0088m(f5.f.q(r32, "Invalid padding: "));
    }

    public static long e(byte[] r7, int r8) {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 8) goto L6;
        r02 = r02 | ((r7[r8 + r22] & 255) << (r22 * 8));
        r22 = r22 + 1;
        goto L4
    L6:
        return r02;
    }

    public void a(int r32) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0079d(this, r32));
    }

    public void b(int r52) {
        int r02 = this.f638b;
        int r12 = this.f639c;
        if (r52 > r12) goto L6;
        if (r02 > r52) goto L6;
        return;
    L6:
        StringBuilder r22 = new StringBuilder("Invalid offset: ");
        r22.append(r52);
        r22.append(". Valid range is [");
        r22.append(r02);
        r22.append(" , ");
        throw new IllegalArgumentException(S0.r.t(r22, r12, ']').toString());
    }

    public int d() {
        C0272m r02 = (C0272m) this.f641e;
        if (r02 == null) goto L5;
        int r12 = ((String) this.f640d).length() - (this.f639c - this.f638b);
        return (r02.f3276b - r02.b()) + r12;
    L5:
        return ((String) this.f640d).length();
    }

    public boolean f(int r42) {
        int r02 = this.f638b + 1;
        if (r42 > this.f639c) goto L8;
        if (r02 <= r42) goto L6;
        return false;
    L6:
        if (Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f640d, r42)) == false) goto L11;
        return true;
    L11:
        return false;
    L8:
        return false;
    }

    public boolean g(int r32) {
        int r02 = this.f638b + 1;
        if (r32 > this.f639c) goto L7;
        if (r02 <= r32) goto L6;
        return false;
    L6:
        return AbstractC0984a.I(Character.codePointBefore((CharSequence) this.f640d, r32));
    L7:
        return false;
    }

    public boolean h(int r22) {
        if (r22 < this.f639c) goto L5;
        return false;
    L5:
        if (this.f638b <= r22) goto L7;
        return false;
    L7:
        if (Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f640d, r22)) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean i(int r22) {
        if (r22 < this.f639c) goto L5;
        return false;
    L5:
        if (this.f638b <= r22) goto L7;
        return false;
    L7:
        return AbstractC0984a.I(Character.codePointAt((CharSequence) this.f640d, r22));
    }

    public void j(Typeface r42) {
        if (Build.VERSION.SDK_INT < 28) goto L11;
        int r12 = this.f638b;
        if (r12 == (-1)) goto L11;
        if ((this.f639c & 2) == 0) goto L9;
        boolean r02 = true;
    L10:
        r42 = AbstractC1431Z.a(r42, r12, r02);
        goto L11
    L9:
        r02 = false;
    L11:
        C1433a0 r03 = (C1433a0) this.f641e;
        if (r03.f13770m == false) goto L20;
        r03.f13769l = r42;
        TextView r13 = (TextView) ((WeakReference) this.f640d).get();
        if (r13 == null) goto L21;
        WeakHashMap r22 = r1.N.f15274a;
        if (r13.isAttachedToWindow() == false) goto L18;
        r13.post(new RunnableC1426U(r13, r42, r03.j));
        return;
    L18:
        r13.setTypeface(r42, r03.j);
        return;
    L21:
        return;
    }

    public void k(int r9, int r10, String r11) {
        if (r9 > r10) goto L36;
        if (r9 < 0) goto L34;
        C0272m r02 = (C0272m) this.f641e;
        if (r02 != null) goto L8;
        int r03 = Math.max(255, r11.length() + 128);
        char[] r22 = new char[r03];
        int r42 = Math.min(r9, 64);
        int r32 = Math.min(((String) this.f640d).length() - r10, 64);
        String r52 = (String) this.f640d;
        int r6 = r9 - r42;
        kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type java.lang.String");
        r52.getChars(r6, r9, r22, 0);
        String r92 = (String) this.f640d;
        int r53 = r03 - r32;
        int r33 = r32 + r10;
        kotlin.jvm.internal.l.e(r92, "null cannot be cast to non-null type java.lang.String");
        r92.getChars(r10, r33, r22, r53);
        r11.getChars(0, r11.length(), r22, r42);
        int r102 = r11.length() + r42;
        C0272m r93 = new C0272m();
        r93.f3276b = r03;
        r93.f3279e = r22;
        r93.f3277c = r102;
        r93.f3278d = r53;
        this.f641e = r93;
        this.f638b = r6;
        this.f639c = r33;
        return;
    L8:
        int r23 = this.f638b;
        int r34 = r9 - r23;
        int r24 = r10 - r23;
        if (r34 >= 0) goto L11;
    L31:
        this.f640d = toString();
        this.f641e = null;
        this.f638b = -1;
        this.f639c = -1;
        k(r9, r10, r11);
        return;
    L11:
        if (r24 > (r02.f3276b - r02.b())) goto L31;
        int r94 = r11.length() - (r24 - r34);
        if (r94 <= r02.b()) goto L21;
        int r95 = r94 - r02.b();
        int r103 = r02.f3276b;
    L17:
        r103 = r103 * 2;
        if ((r103 - r02.f3276b) < r95) goto L17;
        char[] r96 = new char[r103];
        AbstractC1544j.X((char[]) r02.f3279e, r96, 0, 0, r02.f3277c);
        int r43 = r02.f3276b;
        int r54 = r02.f3278d;
        int r44 = r43 - r54;
        int r62 = r103 - r44;
        AbstractC1544j.X((char[]) r02.f3279e, r96, r62, r54, r44 + r54);
        r02.f3279e = r96;
        r02.f3276b = r103;
        r02.f3278d = r62;
    L21:
        int r97 = r02.f3277c;
        if (r34 >= r97) goto L25;
        if (r24 > r97) goto L25;
        int r104 = r97 - r24;
        char[] r45 = (char[]) r02.f3279e;
        AbstractC1544j.X(r45, r45, r02.f3278d - r104, r24, r97);
        r02.f3277c = r34;
        r02.f3278d -= r104;
    L29:
        r11.getChars(0, r11.length(), (char[]) r02.f3279e, r02.f3277c);
        r02.f3277c = r11.length() + r02.f3277c;
        return;
    L25:
        if (r34 >= r97) goto L28;
        if (r24 < r97) goto L28;
        r02.f3278d = r02.b() + r24;
        r02.f3277c = r34;
    L28:
        int r98 = r02.b() + r34;
        int r105 = r02.b() + r24;
        int r25 = r02.f3278d;
        char[] r46 = (char[]) r02.f3279e;
        AbstractC1544j.X(r46, r46, r02.f3277c, r25, r98);
        r02.f3277c += r98 - r25;
        r02.f3278d = r105;
        goto L29
    L34:
        throw new IllegalArgumentException(f5.f.q(r9, "start must be non-negative, but was ").toString());
    L36:
        throw new IllegalArgumentException(AbstractC0028w.n("start index must be less than or equal to end index: ", r9, r10, " > ").toString());
    }

    public String toString() {
        switch(this.f637a) {
            case 0: goto L12;
            case 1: goto L5;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        C0272m r02 = (C0272m) this.f641e;
        if (r02 == null) goto L13;
        StringBuilder r12 = new StringBuilder();
        r12.append((String) this.f640d, 0, this.f638b);
        r12.append((char[]) r02.f3279e, 0, r02.f3277c);
        char[] r22 = (char[]) r02.f3279e;
        int r32 = r02.f3278d;
        r12.append(r22, r32, r02.f3276b - r32);
        String r03 = (String) this.f640d;
        r12.append(r03, this.f639c, r03.length());
        return r12.toString();
    L13:
        return (String) this.f640d;
    L5:
        return super.toString();
    L12:
        return "BloomFilter{hashCount=" + this.f639c + ", size=" + this.f638b + ", bitmap=\"" + Base64.encodeToString(((AbstractC0911k) this.f640d).u(), 2) + "\"}";
    }

    public C0089n(CharSequence r32, int r42, Locale r52) {
        this.f637a = 1;
        this.f640d = r32;
        if (r32.length() < 0) goto L12;
        if (r42 < 0) goto L10;
        if (r42 > r32.length()) goto L10;
        BreakIterator r53 = BreakIterator.getWordInstance(r52);
        this.f641e = r53;
        this.f638b = Math.max(0, -50);
        this.f639c = Math.min(r32.length(), r42 + 50);
        r53.setText(new N0.k(r32, r42));
        return;
    L10:
        throw new IllegalArgumentException("input end index is outside the CharSequence");
    L12:
        throw new IllegalArgumentException("input start index is outside the CharSequence");
    }

    public C0089n(AbstractC0911k r42, int r52, int r6) {
        this.f637a = 0;
        if (r52 < 0) goto L30;
        if (r52 >= 8) goto L30;
        if (r6 < 0) goto L28;
        if (r42.size() <= 0) goto L15;
        if (r6 != 0) goto L15;
        throw new IllegalArgumentException(f5.f.q(r6, "Invalid hash count: "));
    L15:
        if (r42.size() != 0) goto L20;
        if (r52 == 0) goto L20;
        throw new IllegalArgumentException(f5.f.q(r52, "Expected padding of 0 when bitmap length is 0, but got "));
    L20:
        this.f640d = r42;
        this.f639c = r6;
        this.f638b = (r42.size() * 8) - r52;
        this.f641e = MessageDigest.getInstance("MD5");
        return;
    L24:
        e = move-exception;
        throw new RuntimeException("Missing MD5 MessageDigest provider: ", e);
    L28:
        throw new IllegalArgumentException(f5.f.q(r6, "Invalid hash count: "));
    L30:
        throw new IllegalArgumentException(f5.f.q(r52, "Invalid padding: "));
    }

    public C0089n(C1433a0 r22, int r32, int r42, WeakReference r52) {
        this.f637a = 3;
        this.f641e = r22;
        this.f638b = r32;
        this.f639c = r42;
        this.f640d = r52;
    }
}
