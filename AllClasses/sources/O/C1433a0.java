package o;

import B3.C0089n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import g1.AbstractC1126h;
import h.AbstractC1133a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import l0.C1278f;
import v.AbstractC1818y;

/* renamed from: o.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433a0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f13760a;

    /* renamed from: b, reason: collision with root package name */
    public g5.b f13761b;

    /* renamed from: c, reason: collision with root package name */
    public g5.b f13762c;

    /* renamed from: d, reason: collision with root package name */
    public g5.b f13763d;

    /* renamed from: e, reason: collision with root package name */
    public g5.b f13764e;

    /* renamed from: f, reason: collision with root package name */
    public g5.b f13765f;
    public g5.b g;

    /* renamed from: h, reason: collision with root package name */
    public g5.b f13766h;

    /* renamed from: i, reason: collision with root package name */
    public final C1453k0 f13767i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f13768k;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f13769l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13770m;

    public C1433a0(TextView r22) {
        this.j = 0;
        this.f13768k = -1;
        this.f13760a = r22;
        this.f13767i = new C1453k0(r22);
    }

    public static g5.b c(Context r12, C1466r r22, int r32) {
        monitor-enter(r22);
        ColorStateList r13 = r22.f13898a.i(r12, r32);     // Catch: Throwable -> L10
        monitor-exit(r22);
        if (r13 == null) goto L8;
        g5.b r23 = new g5.b();
        r23.f12155b = true;
        r23.f12156c = r13;
        return r23;
    L8:
        return null;
    L10:
        th = move-exception;
        throw th;
    }

    public final void a(Drawable r22, g5.b r32) {
        if (r22 == null) goto L6;
        if (r32 == null) goto L7;
        C1466r.d(r22, r32, this.f13760a.getDrawableState());
        return;
    L7:
        return;
    }

    public final void b() {
        g5.b r02 = this.f13761b;
        TextView r32 = this.f13760a;
        if (r02 == null) goto L5;
    L10:
        Drawable[] r03 = r32.getCompoundDrawables();
        a(r03[0], this.f13761b);
        a(r03[1], this.f13762c);
        a(r03[2], this.f13763d);
        a(r03[3], this.f13764e);
    L12:
        if (this.f13765f == null) goto L14;
    L15:
        Drawable[] r04 = AbstractC1427V.a(r32);
        a(r04[0], this.f13765f);
        a(r04[2], this.g);
        return;
    L14:
        if (this.g != null) goto L15;
        return;
    L5:
        if (this.f13762c != null) goto L10;
        if (this.f13763d != null) goto L10;
        if (this.f13764e == null) goto L12;
        goto L10
    }

    public final ColorStateList d() {
        g5.b r02 = this.f13766h;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (ColorStateList) r02.f12156c;
    }

    public final PorterDuff.Mode e() {
        g5.b r02 = this.f13766h;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (PorterDuff.Mode) r02.f12157d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(AttributeSet r25, int r26) {
        TextView r9 = this.f13760a;
        Context r10 = r9.getContext();
        C1466r r11 = C1466r.a();
        int[] r32 = AbstractC1133a.f12211h;
        C1278f r12 = C1278f.A(r10, r25, r32, r26);
        r1.N.g(r9, r9.getContext(), r32, r25, (TypedArray) r12.f13046b, r26);
        TypedArray r13 = (TypedArray) r12.f13046b;
        int r22 = r13.getResourceId(0, -1);
        if (r13.hasValue(3) == false) goto L6;
        this.f13761b = c(r10, r11, r13.getResourceId(3, 0));
    L6:
        if (r13.hasValue(1) == false) goto L9;
        this.f13762c = c(r10, r11, r13.getResourceId(1, 0));
    L9:
        if (r13.hasValue(4) == false) goto L12;
        this.f13763d = c(r10, r11, r13.getResourceId(4, 0));
    L12:
        if (r13.hasValue(2) == false) goto L14;
        this.f13764e = c(r10, r11, r13.getResourceId(2, 0));
    L14:
        int r33 = Build.VERSION.SDK_INT;
        if (r13.hasValue(5) == false) goto L18;
        this.f13765f = c(r10, r11, r13.getResourceId(5, 0));
    L18:
        if (r13.hasValue(6) == false) goto L20;
        this.g = c(r10, r11, r13.getResourceId(6, 0));
    L20:
        r12.G();
        boolean r14 = r9.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] r122 = AbstractC1133a.f12225w;
        if (r22 == (-1)) goto L38;
        TypedArray r23 = r10.obtainStyledAttributes(r22, r122);
        C1278f r6 = new C1278f(r10, r23);
        if (r14 == false) goto L25;
    L27:
        boolean r21 = false;
        boolean r222 = false;
    L28:
        m(r10, r6);
        if (r23.hasValue(15) == false) goto L31;
        String r232 = r23.getString(15);
    L32:
        if (r33 >= 26) goto L34;
    L36:
        String r24 = null;
    L37:
        r6.G();
    L39:
        TypedArray r123 = r10.obtainStyledAttributes(r25, r122, r26, 0);
        C1278f r62 = new C1278f(r10, r123);
        if (r14 == false) goto L42;
    L44:
        boolean r52 = r21;
    L46:
        if (r123.hasValue(15) == false) goto L48;
        r232 = r123.getString(15);
    L48:
        String r142 = r232;
        if (r33 < 26) goto L54;
        if (r123.hasValue(13) == false) goto L54;
        r24 = r123.getString(13);
    L54:
        if (r33 >= 28) goto L56;
    L60:
        m(r10, r62);
        r62.G();
        if (r14 == true) goto L64;
        if (r222 == false) goto L64;
        r9.setAllCaps(r52);
    L64:
        Typeface r15 = this.f13769l;
        if (r15 != null) goto L67;
    L70:
        if (r24 == null) goto L73;
        AbstractC1430Y.d(r9, r24);
    L73:
        if (r142 == null) goto L77;
        if (r33 < 24) goto L76;
        AbstractC1429X.b(r9, AbstractC1429X.a(r142));
        goto L77
    L76:
        AbstractC1427V.c(r9, AbstractC1428W.a(r142.split(",")[0]));
    L77:
        int[] r143 = AbstractC1133a.f12212i;
        C1453k0 r63 = this.f13767i;
        Context r53 = r63.j;
        TypedArray r42 = r53.obtainStyledAttributes(r25, r143, r26, 0);
        TextView r16 = r63.f13857i;
        r1.N.g(r16, r16.getContext(), r143, r25, r42, r26);
        if (r42.hasValue(5) == false) goto L81;
        r63.f13850a = r42.getInt(5, 0);
    L81:
        if (r42.hasValue(4) == false) goto L84;
        float r17 = r42.getDimension(4, -1.0f);
    L86:
        if (r42.hasValue(2) == false) goto L89;
        float r54 = r42.getDimension(2, -1.0f);
    L91:
        if (r42.hasValue(1) == false) goto L94;
        float r64 = r42.getDimension(1, -1.0f);
    L96:
        if (r42.hasValue(3) == false) goto L106;
        int r124 = r42.getResourceId(3, 0);
        if (r124 <= 0) goto L106;
        TypedArray r8 = r42.getResources().obtainTypedArray(r124);
        int r125 = r8.length();
        int[] r132 = new int[r125];
        if (r125 <= 0) goto L105;
        int r34 = 0;
    L102:
        if (r34 >= r125) goto L104;
        r132[r34] = r8.getDimensionPixelSize(r34, -1);
        r34 = r34 + 1;
        goto L102
    L104:
        r63.f13855f = C1453k0.b(r132);
        r63.i();
    L105:
        r8.recycle();
    L106:
        r42.recycle();
        if (r63.j() == true) goto L109;
        r63.f13850a = 0;
    L126:
        if (y1.f13983b == true) goto L128;
    L135:
        TypedArray r18 = r10.obtainStyledAttributes(r25, r143);
        int r27 = r18.getResourceId(8, -1);
        if (r27 == (-1)) goto L139;
        Drawable r28 = r11.b(r10, r27);
    L140:
        int r55 = r18.getResourceId(13, -1);
        if (r55 == (-1)) goto L143;
        Drawable r56 = r11.b(r10, r55);
    L144:
        int r65 = r18.getResourceId(9, -1);
        if (r65 == (-1)) goto L148;
        Drawable r66 = r11.b(r10, r65);
    L149:
        int r7 = r18.getResourceId(6, -1);
        if (r7 == (-1)) goto L152;
        Drawable r72 = r11.b(r10, r7);
    L153:
        int r82 = r18.getResourceId(10, -1);
        if (r82 == (-1)) goto L156;
        Drawable r83 = r11.b(r10, r82);
    L157:
        int r126 = r18.getResourceId(7, -1);
        if (r126 == (-1)) goto L160;
        Drawable r43 = r11.b(r10, r126);
    L161:
        if (r83 != null) goto L195;
        if (r43 != null) goto L195;
        if (r28 != null) goto L168;
        if (r56 != null) goto L168;
        if (r66 != null) goto L168;
        if (r72 != null) goto L168;
    L210:
        if (r18.hasValue(11) == false) goto L226;
        if (r18.hasValue(11) == false) goto L218;
        int r44 = r18.getResourceId(11, 0);
        if (r44 == 0) goto L218;
        ColorStateList r45 = AbstractC1126h.getColorStateList(r10, r44);
        if (r45 == null) goto L218;
    L220:
        if (Build.VERSION.SDK_INT < 24) goto L223;
        x1.m.f(r9, r45);
        goto L226
    L223:
        if ((r9 instanceof x1.r) == false) goto L226;
        ((x1.r) r9).setSupportCompoundDrawablesTintList(r45);
    L218:
        r45 = r18.getColorStateList(11);
    L226:
        if (r18.hasValue(12) == false) goto L233;
        PorterDuff.Mode r29 = AbstractC1463p0.b(r18.getInt(12, -1), null);
        if (Build.VERSION.SDK_INT < 24) goto L231;
        x1.m.g(r9, r29);
        goto L233
    L231:
        if ((r9 instanceof x1.r) == false) goto L233;
        ((x1.r) r9).setSupportCompoundDrawablesTintMode(r29);
    L233:
        int r46 = r18.getDimensionPixelSize(15, -1);
        int r57 = r18.getDimensionPixelSize(18, -1);
        int r67 = r18.getDimensionPixelSize(19, -1);
        r18.recycle();
        if (r46 == (-1)) goto L236;
        AbstractC1818y.f(r9, r46);
    L236:
        if (r57 == (-1)) goto L238;
        AbstractC1818y.g(r9, r57);
    L238:
        if (r67 == (-1)) goto L245;
        if (r67 < 0) goto L244;
        if (r67 == r9.getPaint().getFontMetricsInt(null)) goto L247;
        r9.setLineSpacing(r67 - r1, 1.0f);
        return;
    L247:
        return;
    L244:
        throw new IllegalArgumentException();
    L245:
        return;
    L168:
        Drawable[] r47 = AbstractC1427V.a(r9);
        Drawable r112 = r47[0];
        if (r112 == null) goto L171;
    L187:
        if (r56 != null) goto L190;
        r56 = r47[1];
    L190:
        Drawable r210 = r47[2];
        if (r72 != null) goto L194;
        r72 = r47[3];
    L194:
        AbstractC1427V.b(r9, r112, r56, r210, r72);
        goto L210
    L171:
        if (r47[2] != null) goto L187;
        Drawable[] r48 = r9.getCompoundDrawables();
        if (r28 != null) goto L177;
        r28 = r48[0];
    L177:
        if (r56 != null) goto L180;
        r56 = r48[1];
    L180:
        if (r66 != null) goto L183;
        r66 = r48[2];
    L183:
        if (r72 != null) goto L186;
        r72 = r48[3];
    L186:
        r9.setCompoundDrawablesWithIntrinsicBounds(r28, r56, r66, r72);
    L195:
        Drawable[] r211 = AbstractC1427V.a(r9);
        if (r83 != null) goto L199;
        r83 = r211[0];
    L199:
        if (r56 != null) goto L202;
        r56 = r211[1];
    L202:
        if (r43 != null) goto L205;
        r43 = r211[2];
    L205:
        if (r72 != null) goto L208;
        r72 = r211[3];
    L208:
        AbstractC1427V.b(r9, r83, r56, r43, r72);
        goto L210
    L160:
        r43 = null;
        goto L161
    L156:
        r83 = null;
        goto L157
    L152:
        r72 = null;
        goto L153
    L148:
        r66 = null;
        goto L149
    L143:
        r56 = null;
        goto L144
    L139:
        r28 = null;
        goto L140
    L128:
        if (r63.f13850a == 0) goto L135;
        int[] r19 = r63.f13855f;
        if (r19.length <= 0) goto L135;
        if (AbstractC1430Y.a(r9) == (-1.0f)) goto L134;
        AbstractC1430Y.b(r9, Math.round(r63.f13853d), Math.round(r63.f13854e), Math.round(r63.f13852c), 0);
        goto L135
    L134:
        AbstractC1430Y.c(r9, r19, 0);
        goto L135
    L109:
        if (r63.f13850a != 1) goto L126;
        if (r63.g == true) goto L123;
        DisplayMetrics r212 = r53.getResources().getDisplayMetrics();
        if (r54 != (-1.0f)) goto L115;
        int r84 = 2;
        r54 = TypedValue.applyDimension(2, 12.0f, r212);
    L117:
        if (r64 != (-1.0f)) goto L120;
        r64 = TypedValue.applyDimension(r84, 112.0f, r212);
    L120:
        if (r17 != (-1.0f)) goto L122;
        r17 = 1.0f;
    L122:
        r63.k(r54, r64, r17);
        goto L123
    L115:
        r84 = 2;
    L123:
        r63.h();
        goto L126
    L94:
        r64 = -1.0f;
        goto L96
    L89:
        r54 = -1.0f;
        goto L91
    L84:
        r17 = -1.0f;
        goto L86
    L67:
        if (this.f13768k != (-1)) goto L69;
        r9.setTypeface(r15, this.j);
        goto L70
    L69:
        r9.setTypeface(r15);
        goto L70
    L56:
        if (r123.hasValue(0) == false) goto L60;
        if (r123.getDimensionPixelSize(0, -1) != 0) goto L60;
        r9.setTextSize(0, 0.0f);
        goto L60
    L42:
        if (r123.hasValue(14) == false) goto L44;
        r52 = r123.getBoolean(14, false);
        r222 = true;
        goto L46
    L34:
        if (r23.hasValue(13) == false) goto L36;
        r24 = r23.getString(13);
        goto L37
    L31:
        r232 = null;
        goto L32
    L25:
        if (r23.hasValue(14) == false) goto L27;
        r21 = r23.getBoolean(14, false);
        r222 = true;
        goto L28
    L38:
        r21 = false;
        r222 = false;
        r24 = null;
        r232 = null;
        goto L39
    }

    public final void g(Context r6, int r7) {
        TypedArray r72 = r6.obtainStyledAttributes(r7, AbstractC1133a.f12225w);
        C1278f r12 = new C1278f(r6, r72);
        boolean r22 = r72.hasValue(14);
        TextView r32 = this.f13760a;
        if (r22 == false) goto L5;
        r32.setAllCaps(r72.getBoolean(14, false));
    L5:
        int r02 = Build.VERSION.SDK_INT;
        if (r72.hasValue(0) == true) goto L8;
    L10:
        m(r6, r12);
        if (r02 >= 26) goto L13;
    L17:
        r12.G();
        Typeface r62 = this.f13769l;
        if (r62 == null) goto L21;
        r32.setTypeface(r62, this.j);
        return;
    L21:
        return;
    L13:
        if (r72.hasValue(13) == false) goto L17;
        String r63 = r72.getString(13);
        if (r63 == null) goto L17;
        AbstractC1430Y.d(r32, r63);
        goto L17
    L8:
        if (r72.getDimensionPixelSize(0, -1) != 0) goto L10;
        r32.setTextSize(0, 0.0f);
        goto L10
    }

    public final void h(int r32, int r42, int r52, int r6) {
        C1453k0 r02 = this.f13767i;
        if (r02.j() == false) goto L8;
        DisplayMetrics r12 = r02.j.getResources().getDisplayMetrics();
        r02.k(TypedValue.applyDimension(r6, r32, r12), TypedValue.applyDimension(r6, r42, r12), TypedValue.applyDimension(r6, r52, r12));
        if (r02.h() == false) goto L9;
        r02.a();
        return;
    L9:
        return;
    }

    public final void i(int[] r7, int r8) {
        C1453k0 r02 = this.f13767i;
        if (r02.j() == false) goto L23;
        int r12 = r7.length;
        int r22 = 0;
        if (r12 <= 0) goto L17;
        int[] r32 = new int[r12];
        if (r8 != 0) goto L9;
        r32 = Arrays.copyOf(r7, r12);
    L12:
        r02.f13855f = C1453k0.b(r32);
        if (r02.i() == true) goto L19;
        throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(r7));
    L19:
        if (r02.h() == false) goto L24;
        r02.a();
        return;
    L24:
        return;
    L9:
        DisplayMetrics r42 = r02.j.getResources().getDisplayMetrics();
    L10:
        if (r22 >= r12) goto L12;
        r32[r22] = Math.round(TypedValue.applyDimension(r8, r7[r22], r42));
        r22 = r22 + 1;
        goto L10
    L17:
        r02.g = false;
        goto L19
    }

    public final void j(int r52) {
        C1453k0 r02 = this.f13767i;
        if (r02.j() == false) goto L14;
        if (r52 != 0) goto L6;
        r02.f13850a = 0;
        r02.f13853d = -1.0f;
        r02.f13854e = -1.0f;
        r02.f13852c = -1.0f;
        r02.f13855f = new int[0];
        r02.f13851b = false;
        return;
    L6:
        if (r52 != 1) goto L11;
        DisplayMetrics r53 = r02.j.getResources().getDisplayMetrics();
        r02.k(TypedValue.applyDimension(2, 12.0f, r53), TypedValue.applyDimension(2, 112.0f, r53), 1.0f);
        if (r02.h() == false) goto L15;
        r02.a();
        return;
    L15:
        return;
    L11:
        throw new IllegalArgumentException(f5.f.q(r52, "Unknown auto-size text type: "));
    }

    public final void k(ColorStateList r22) {
        if (this.f13766h != null) goto L5;
        this.f13766h = new g5.b();
    L5:
        g5.b r02 = this.f13766h;
        r02.f12156c = r22;
        if (r22 == null) goto L8;
        boolean r23 = true;
    L9:
        r02.f12155b = r23;
        this.f13761b = r02;
        this.f13762c = r02;
        this.f13763d = r02;
        this.f13764e = r02;
        this.f13765f = r02;
        this.g = r02;
        return;
    L8:
        r23 = false;
        goto L9
    }

    public final void l(PorterDuff.Mode r22) {
        if (this.f13766h != null) goto L5;
        this.f13766h = new g5.b();
    L5:
        g5.b r02 = this.f13766h;
        r02.f12157d = r22;
        if (r22 == null) goto L8;
        boolean r23 = true;
    L9:
        r02.f12154a = r23;
        this.f13761b = r02;
        this.f13762c = r02;
        this.f13763d = r02;
        this.f13764e = r02;
        this.f13765f = r02;
        this.g = r02;
        return;
    L8:
        r23 = false;
        goto L9
    }

    public final void m(Context r12, C1278f r13) {
        int r02 = this.j;
        TypedArray r14 = (TypedArray) r13.f13046b;
        this.j = r14.getInt(2, r02);
        int r03 = Build.VERSION.SDK_INT;
        if (r03 < 28) goto L7;
        int r52 = r14.getInt(11, -1);
        this.f13768k = r52;
        if (r52 == (-1)) goto L7;
        this.j &= 2;
    L7:
        int r53 = 10;
        boolean r8 = false;
        if (r14.hasValue(10) == false) goto L10;
    L24:
        this.f13769l = null;
        if (r14.hasValue(12) == false) goto L27;
        r53 = 12;
    L27:
        int r6 = this.f13768k;
        int r7 = this.j;
        if (r12.isRestricted() == true) goto L47;
        Typeface r122 = r13.v(r53, this.j, new C0089n(this, r6, r7, new WeakReference(this.f13760a)));     // Catch: Throwable -> L60
        if (r122 == null) goto L42;
        if (r03 >= 28) goto L34;
    L40:
        this.f13769l = r122;     // Catch: Throwable -> L60
        goto L42
    L34:
        if (this.f13768k == (-1)) goto L40;
        Typeface r123 = Typeface.create(r122, 0);     // Catch: Throwable -> L60
        int r132 = this.f13768k;     // Catch: Throwable -> L60
        if ((this.j & 2) == 0) goto L38;
        boolean r04 = true;
    L39:
        this.f13769l = AbstractC1431Z.a(r123, r132, r04);     // Catch: Throwable -> L60
        goto L42
    L38:
        r04 = false;
    L42:
        if (this.f13769l != null) goto L44;
        boolean r124 = true;
    L45:
        this.f13770m = r124;     // Catch: Throwable -> L60
        goto L47
    L44:
        r124 = false;
    L47:
        if (this.f13769l != null) goto L67;
        String r125 = r14.getString(r53);
        if (r125 != null) goto L51;
        return;
    L51:
        if (Build.VERSION.SDK_INT >= 28) goto L53;
    L58:
        this.f13769l = Typeface.create(r125, this.j);
        return;
    L53:
        if (this.f13768k == (-1)) goto L58;
        Typeface r126 = Typeface.create(r125, 0);
        int r133 = this.f13768k;
        if ((this.j & 2) == 0) goto L57;
        r8 = true;
    L57:
        this.f13769l = AbstractC1431Z.a(r126, r133, r8);
        return;
    L67:
        return;
    L10:
        if (r14.hasValue(12) == true) goto L24;
        if (r14.hasValue(1) == false) goto L63;
        this.f13770m = false;
        int r127 = r14.getInt(1, 1);
        if (r127 == 1) goto L22;
        if (r127 != 2) goto L18;
        this.f13769l = Typeface.SERIF;
        return;
    L18:
        if (r127 != 3) goto L66;
        this.f13769l = Typeface.MONOSPACE;
        return;
    L66:
        return;
    L22:
        this.f13769l = Typeface.SANS_SERIF;
        return;
    }
}
