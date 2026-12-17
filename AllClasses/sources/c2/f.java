package C2;

import A3.k;
import B.O;
import B0.InterfaceC0066p;
import B3.H;
import B3.RunnableC0079d;
import D1.C0147d;
import D1.b0;
import D1.d0;
import D1.k0;
import I1.o;
import K.K;
import L5.C0;
import O5.S;
import S.C0464d;
import S.C0467e0;
import S.P0;
import S.Q;
import S.Q0;
import T3.C0522b0;
import T3.C0536p;
import T3.C0543x;
import T3.M;
import T3.g0;
import T3.j0;
import T3.l0;
import T3.u0;
import T3.w0;
import android.R;
import android.content.Intent;
import android.os.Build;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import c3.C0797i;
import c3.C0803o;
import c4.C0804a;
import c4.C0806c;
import c5.Z;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.codescanner.internal.GmsBarcodeScanningDelegateActivity;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import d1.AbstractFutureC0976h;
import d1.C0971c;
import d4.AbstractC0984a;
import f.InterfaceC1101b;
import g2.InterfaceC1128b;
import i.LayoutInflaterFactory2C1170s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import k2.C1255a;
import k2.C1262h;
import k2.C1265k;
import kotlin.jvm.internal.l;
import m5.AbstractC1379b;
import m5.C1380c;
import n.E;
import n.x;
import o.C1448i;
import p5.AbstractC1547m;
import r.C1604m;
import r0.AbstractC1624b;
import r0.C1613A;
import r0.C1631i;
import r0.C1632j;
import r0.C1633k;
import r0.C1634l;
import r0.C1635m;
import r0.C1636n;
import r0.C1637o;
import r0.C1638p;
import r0.C1639q;
import r0.r;
import r0.s;
import r0.t;
import r0.u;
import r0.v;
import r0.w;
import r0.y;
import r0.z;
import t.AbstractC1706h;
import t.C1703e;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.AbstractC1756i;
import u.C1745D;
import u.C1770x;
import u.InterfaceC1744C;
import u.InterfaceC1765s;
import v3.C1824A;
import v3.C1827c;
import v3.C1828d;
import v3.C1830f;
import v3.EnumC1829e;
import x.C1894n0;
import x0.C1917f;
import x3.n;
import y.C1951a;
import y.InterfaceC1952b;
import y3.C1965d;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;
import y3.C1973l;
import y3.C1974m;
import y3.C1975n;

/* loaded from: classes.dex */
public /* synthetic */ class f implements InterfaceC0862w, o, InterfaceC1101b, SuccessContinuation, x, OnFailureListener, InterfaceC1128b, n.j, InterfaceC1765s, InterfaceC1952b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f897a;

    /* renamed from: b, reason: collision with root package name */
    public Object f898b;

    public /* synthetic */ f(int r12, boolean r22) {
        this.f897a = r12;
    }

    public static ArrayList j(S3.d r52) {
        ArrayList r02 = new ArrayList();
        Iterator r53 = r52.v().iterator();
    L4:
        if (r53.hasNext() == false) goto L12;
        S3.c r12 = (S3.c) r53.next();
        C1971j r22 = C1971j.k(r12.v());
        int r42 = 2;
        if (AbstractC1756i.c(r12.x(), 2) == false) goto L9;
        r42 = 3;
    L11:
        r02.add(new C1965d(r42, r22));
        goto L4
    L9:
        if (r12.w().equals(S3.b.f6734c) == false) goto L11;
        r42 = 1;
        goto L11
    L12:
        return r02;
    }

    public static ArrayList s(f r38, String r39) {
        f r02 = r38;
        ArrayList r22 = new ArrayList();
        int r32 = r39.length();
        int r52 = 0;
    L3:
        int r6 = 32;
        if (r52 >= r32) goto L8;
        if (l.h(r39.charAt(r52), 32) > 0) goto L8;
        r52 = r52 + 1;
    L8:
        if (r32 <= r52) goto L12;
        if (l.h(r39.charAt(r32 - 1), 32) > 0) goto L12;
        r32 = r32 - 1;
    L12:
        int r7 = 0;
    L13:
        if (r52 >= r32) goto L344;
    L14:
        int r8 = r52 + 1;
        char r53 = r39.charAt(r52);
        int r9 = r53 | ' ';
        if (((r9 - 122) * (r9 - 97)) > 0) goto L18;
        if (r9 == 101) goto L18;
    L20:
        if (r53 != 0) goto L22;
        r52 = r8;
        goto L13
    L22:
        if ((r53 | ' ') == 122) goto L220;
        r7 = 0;
    L24:
        if (r8 >= r32) goto L29;
        if (l.h(r39.charAt(r8), r6) > 0) goto L29;
        r8 = r8 + 1;
    L29:
        if (r8 != r32) goto L32;
        char r17 = r53;
        long r42 = r8 << r6;
        int r82 = Float.floatToRawIntBits(Float.NaN);
    L31:
        ArrayList r33 = r22;
        int r92 = r32;
        long r23 = r42 | (r82 & 4294967295L);
        int r43 = r6;
        int r322 = r7;
        long r72 = 4294967295L;
    L203:
        int r03 = (int) (r23 >>> r43);
        float r24 = Float.intBitsToFloat((int) (r23 & r72));
        if (Float.isNaN(r24) == true) goto L209;
        f r34 = r38;
        float[] r54 = (float[]) r34.f898b;
        r7 = r322 + 1;
        r54[r322] = r24;
        if (r7 < r54.length) goto L208;
        float[] r62 = new float[r7 * 2];
        r34.f898b = r62;
        System.arraycopy(r54, 0, r62, 0, r54.length);
    L208:
        r8 = r03;
    L210:
        if (r8 >= r92) goto L214;
        if (r39.charAt(r8) != ',') goto L214;
        r8 = r8 + 1;
    L214:
        if (r8 >= r92) goto L219;
        if (Float.isNaN(r24) == true) goto L219;
        r6 = r43;
        r32 = r92;
        r53 = r17;
        r22 = r33;
    L219:
        r52 = r8;
        float[] r04 = (float[]) r34.f898b;
        char r25 = r17;
        if (r25 != 'z') goto L225;
    L226:
        ArrayList r63 = r33;
        r63.add(C1632j.f15217c);
    L338:
        r02 = r34;
        r22 = r63;
        r32 = r92;
        r6 = r43;
        goto L13
    L225:
        if (r25 == 'Z') goto L226;
        r63 = r33;
        int r10 = 2;
        if (r25 != 'm') goto L236;
        int r26 = r7 - 2;
        if (r26 < 0) goto L338;
        r63.add(new v(r04[0], r04[1]));
    L233:
        if (r10 > r26) goto L338;
        r63.add(new u(r04[r10], r04[r10 + 1]));
        r10 = r10 + 2;
        goto L233
    L236:
        if (r25 != 'M') goto L243;
        int r27 = r7 - 2;
        if (r27 < 0) goto L338;
        r63.add(new C1636n(r04[0], r04[1]));
    L240:
        if (r10 > r27) goto L338;
        r63.add(new C1635m(r04[r10], r04[r10 + 1]));
        r10 = r10 + 2;
        goto L240
    L243:
        if (r25 != 'l') goto L248;
        int r28 = r7 - 2;
        int r102 = 0;
    L245:
        if (r102 > r28) goto L338;
        r63.add(new u(r04[r102], r04[r102 + 1]));
        r102 = r102 + 2;
        goto L245
    L248:
        if (r25 != 'L') goto L253;
        int r29 = r7 - 2;
        int r103 = 0;
    L250:
        if (r103 > r29) goto L338;
        r63.add(new C1635m(r04[r103], r04[r103 + 1]));
        r103 = r103 + 2;
        goto L250
    L253:
        if (r25 != 'h') goto L258;
        int r210 = r7 - 1;
        int r104 = 0;
    L255:
        if (r104 > r210) goto L338;
        r63.add(new t(r04[r104]));
        r104 = r104 + 1;
        goto L255
    L258:
        if (r25 != 'H') goto L263;
        int r211 = r7 - 1;
        int r105 = 0;
    L260:
        if (r105 > r211) goto L338;
        r63.add(new C1634l(r04[r105]));
        r105 = r105 + 1;
        goto L260
    L263:
        if (r25 != 'v') goto L268;
        int r212 = r7 - 1;
        int r106 = 0;
    L265:
        if (r106 > r212) goto L338;
        r63.add(new z(r04[r106]));
        r106 = r106 + 1;
        goto L265
    L268:
        if (r25 != 'V') goto L273;
        int r213 = r7 - 1;
        int r107 = 0;
    L270:
        if (r107 > r213) goto L338;
        r63.add(new C1613A(r04[r107]));
        r107 = r107 + 1;
        goto L270
    L273:
        if (r25 != 'c') goto L278;
        int r214 = r7 - 6;
        int r108 = 0;
    L275:
        if (r108 > r214) goto L338;
        r63.add(new s(r04[r108], r04[r108 + 1], r04[r108 + 2], r04[r108 + 3], r04[r108 + 4], r04[r108 + 5]));
        r108 = r108 + 6;
        goto L275
    L278:
        if (r25 != 'C') goto L283;
        int r215 = r7 - 6;
        int r109 = 0;
    L280:
        if (r109 > r215) goto L338;
        r63.add(new C1633k(r04[r109], r04[r109 + 1], r04[r109 + 2], r04[r109 + 3], r04[r109 + 4], r04[r109 + 5]));
        r109 = r109 + 6;
        goto L280
    L283:
        if (r25 != 's') goto L288;
        int r216 = r7 - 4;
        int r1010 = 0;
    L285:
        if (r1010 > r216) goto L338;
        r63.add(new r0.x(r04[r1010], r04[r1010 + 1], r04[r1010 + 2], r04[r1010 + 3]));
        r1010 = r1010 + 4;
        goto L285
    L288:
        if (r25 != 'S') goto L293;
        int r217 = r7 - 4;
        int r1011 = 0;
    L290:
        if (r1011 > r217) goto L338;
        r63.add(new C1638p(r04[r1011], r04[r1011 + 1], r04[r1011 + 2], r04[r1011 + 3]));
        r1011 = r1011 + 4;
        goto L290
    L293:
        if (r25 != 'q') goto L298;
        int r218 = r7 - 4;
        int r1012 = 0;
    L295:
        if (r1012 > r218) goto L338;
        r63.add(new w(r04[r1012], r04[r1012 + 1], r04[r1012 + 2], r04[r1012 + 3]));
        r1012 = r1012 + 4;
        goto L295
    L298:
        if (r25 != 'Q') goto L303;
        int r219 = r7 - 4;
        int r1013 = 0;
    L300:
        if (r1013 > r219) goto L338;
        r63.add(new C1637o(r04[r1013], r04[r1013 + 1], r04[r1013 + 2], r04[r1013 + 3]));
        r1013 = r1013 + 4;
        goto L300
    L303:
        if (r25 != 't') goto L308;
        int r220 = r7 - 2;
        int r1014 = 0;
    L305:
        if (r1014 > r220) goto L338;
        r63.add(new y(r04[r1014], r04[r1014 + 1]));
        r1014 = r1014 + 2;
        goto L305
    L308:
        if (r25 != 'T') goto L313;
        int r221 = r7 - 2;
        int r1015 = 0;
    L310:
        if (r1015 > r221) goto L338;
        r63.add(new C1639q(r04[r1015], r04[r1015 + 1]));
        r1015 = r1015 + 2;
        goto L310
    L313:
        if (r25 != 'a') goto L326;
        int r222 = r7 - 7;
        int r1016 = 0;
    L315:
        if (r1016 > r222) goto L338;
        float r20 = r04[r1016];
        float r21 = r04[r1016 + 1];
        float r223 = r04[r1016 + 2];
        if (Float.compare(r04[r1016 + 3], 0.0f) == 0) goto L319;
        boolean r232 = true;
    L321:
        if (Float.compare(r04[r1016 + 4], 0.0f) == 0) goto L323;
        boolean r242 = true;
    L324:
        r63.add(new r(r20, r21, r223, r232, r242, r04[r1016 + 5], r04[r1016 + 6]));
        r1016 = r1016 + 7;
        goto L315
    L323:
        r242 = false;
        goto L324
    L319:
        r232 = false;
        goto L321
    L326:
        if (r25 != 'A') goto L340;
        int r224 = r7 - 7;
        int r1017 = 0;
    L328:
        if (r1017 > r224) goto L338;
        float r202 = r04[r1017];
        float r2110 = r04[r1017 + 1];
        float r225 = r04[r1017 + 2];
        if (Float.compare(r04[r1017 + 3], 0.0f) == 0) goto L332;
        boolean r233 = true;
    L334:
        if (Float.compare(r04[r1017 + 4], 0.0f) == 0) goto L336;
        boolean r243 = true;
    L337:
        r63.add(new C1631i(r202, r2110, r225, r233, r243, r04[r1017 + 5], r04[r1017 + 6]));
        r1017 = r1017 + 7;
        goto L328
    L336:
        r243 = false;
        goto L337
    L332:
        r233 = false;
        goto L334
    L340:
        throw new IllegalArgumentException("Unknown command for: " + r25);
    L209:
        r34 = r38;
        r8 = r03;
        r7 = r322;
        goto L210
    L32:
        r17 = r53;
        char r44 = r39.charAt(r8);
        if (r44 != '-') goto L35;
        boolean r18 = true;
    L37:
        if (r18 == false) goto L46;
        int r45 = r8 + 1;
        if (r45 != r32) goto L41;
        r42 = r45 << r6;
        r82 = Float.floatToRawIntBits(Float.NaN);
        goto L31
    L41:
        char r12 = r39.charAt(r45);
        if (((char) (r12 - '0')) < '\n') goto L47;
        if (r12 == '.') goto L47;
        r42 = r45 << r6;
        r82 = Float.floatToRawIntBits(Float.NaN);
    L47:
        int r55 = r39.length();
        long r226 = 0;
        int r1018 = r45;
        long r252 = 0;
    L49:
        if (r1018 == r32) goto L57;
        int r14 = r12 - '0';
        if (((char) r14) >= '\n') goto L57;
        r252 = (r252 * 10) + r14;
        r1018 = r1018 + 1;
        if (r1018 >= r55) goto L55;
        r12 = r39.charAt(r1018);
        goto L49
    L55:
        r12 = 0;
    L57:
        int r142 = r1018 - r45;
        if (r1018 == r32) goto L80;
        if (r12 != '.') goto L80;
        int r122 = r1018 + 1;
        int r11 = r122;
    L62:
        if ((r32 - r11) < 4) goto L69;
        r322 = r7;
        int r332 = r142;
        long r64 = ((r39.charAt(r11) | (r39.charAt(r11 + 1) << 16)) | (r39.charAt(r11 + 2) << 32)) | (r39.charAt(r11 + 3) << 48);
        long r13 = r64 - 13511005043687472L;
        if ((((r64 + 19703549022044230L) | r13) & (-35747867511423104L)) == 0) goto L66;
        int r65 = -1;
    L67:
        if (r65 < 0) goto L70;
        r252 = (r252 * 10000) + r65;
        r11 = r11 + 4;
        r7 = r322;
        r142 = r332;
    L70:
        if (r11 >= r55) goto L72;
        char r66 = r39.charAt(r11);
    L73:
        if (r11 == r32) goto L79;
        int r73 = r66 - '0';
        if (((char) r73) >= '\n') goto L79;
        r252 = (r252 * 10) + r73;
        r11 = r11 + 1;
        if (r11 >= r55) goto L72;
        r66 = r39.charAt(r11);
        goto L73
    L72:
        r66 = 0;
    L79:
        int r74 = r122 - r11;
        int r143 = r332 - r74;
        r12 = r66;
        int r67 = r122;
    L81:
        if (r143 != 0) goto L84;
        r33 = r22;
        r72 = 4294967295L;
        r92 = r32;
        r23 = (r11 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
        r43 = 32;
        goto L203
    L84:
        if ((r12 | ' ') != 101) goto L112;
        int r123 = r11 + 1;
        if (r123 >= r55) goto L88;
        char r132 = r39.charAt(r123);
        char r93 = '-';
    L89:
        if (r132 != r93) goto L91;
        boolean r94 = true;
    L92:
        if (r94 == false) goto L94;
    L95:
        r123 = r11 + 2;
    L96:
        char r133 = r39.charAt(r123);
        int r15 = 0;
    L97:
        if (r123 == r32) goto L108;
        int r134 = r133 - '0';
        r33 = r22;
        if (((char) r134) >= '\n') goto L109;
        if (r15 >= 1024) goto L103;
        r15 = (r15 * 10) + r134;
    L103:
        r123 = r123 + 1;
        if (r123 >= r55) goto L106;
        r133 = r39.charAt(r123);
    L107:
        r22 = r33;
        goto L97
    L106:
        r133 = 0;
    L109:
        if (r94 == false) goto L111;
        r15 = -r15;
    L111:
        r74 = r74 + r15;
    L113:
        int r05 = 19;
        if (r143 <= 19) goto L153;
        char r227 = r39.charAt(r45);
        int r95 = r45;
    L116:
        if (r123 == r32) goto L129;
        if (r227 == '0') goto L122;
        if (r227 == '.') goto L122;
        r05 = 19;
    L122:
        if (r227 != '0') goto L124;
        r143 = r143 - 1;
    L124:
        r95 = r95 + 1;
        if (r95 >= r55) goto L127;
        r227 = r39.charAt(r95);
    L128:
        r05 = 19;
        goto L116
    L127:
        r227 = 0;
    L129:
        if (r143 <= r05) goto L153;
        char r06 = r39.charAt(r45);
        long r253 = 0;
    L131:
        r92 = r32;
        if (r45 == r1018) goto L141;
        if (Long.compare(r253 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) goto L141;
        r253 = (r253 * 10) + (r06 - '0');
        r45 = r45 + 1;
        if (r45 >= r55) goto L138;
        r06 = r39.charAt(r45);
    L139:
        r32 = r92;
        goto L131
    L138:
        r06 = 0;
    L141:
        if (Long.compare(r253 ^ Long.MIN_VALUE, -8223372036854775808L) < 0) goto L144;
        r74 = (r1018 - r45) + r15;
    L143:
        long r228 = r253;
        boolean r07 = true;
    L155:
        if ((-10) > r74) goto L171;
        if (r74 >= 11) goto L171;
        if (r07 == true) goto L171;
        if (Long.compare(r228 ^ Long.MIN_VALUE, -9223372036837998592L) > 0) goto L171;
        float r08 = r228;
        float[] r229 = AbstractC1624b.f15146a;
        if (r74 >= 0) goto L164;
        float r09 = r08 / r229[-r74];
    L165:
        if (r18 == false) goto L167;
        r09 = -r09;
    L167:
        long r230 = r123 << 32;
        int r010 = Float.floatToRawIntBits(r09);
    L168:
        long r56 = r010 & 4294967295L;
    L169:
        r23 = r230 | r56;
        r43 = 32;
        r72 = 4294967295L;
        goto L203
    L164:
        r09 = r08 * r229[r74];
    L171:
        if (r228 != 0) goto L177;
        if (r18 == false) goto L174;
        float r011 = -0.0f;
    L175:
        r230 = r123 << 32;
        r010 = Float.floatToRawIntBits(r011);
        goto L168
    L174:
        r011 = 0.0f;
        goto L175
    L177:
        if ((-126) <= r74) goto L179;
    L202:
        l.f(r39.substring(r8, r123), "this as java.lang.String…ing(startIndex, endIndex)");
        r43 = 32;
        r72 = 4294967295L;
        r23 = (r123 << 32) | (Float.floatToRawIntBits(Float.parseFloat(r0)) & 4294967295L);
        goto L203
    L179:
        if (r74 >= 128) goto L202;
        long r1019 = AbstractC1624b.f15147b[r74 + 325];
        int r012 = Long.numberOfLeadingZeros(r228);
        long r231 = r228 << r012;
        long r254 = r231 & 4294967295L;
        long r234 = r231 >>> 32;
        long r272 = r1019 & 4294967295L;
        long r1020 = r1019 >>> 32;
        long r30 = r234 * r1020;
        long r1021 = r1020 * r254;
        long r302 = (r30 + ((((r234 * r272) + ((r254 * r272) >>> 32)) + (r1021 & 4294967295L)) >>> 32)) + (r1021 >>> 32);
        int r35 = (int) (r302 >>> 63);
        long r1022 = r302 >>> (r35 + 9);
        int r013 = r012 + (r35 ^ 1);
        long r255 = r302 & 511;
        if (r255 == 511) goto L201;
        if (r255 == 0) goto L185;
    L187:
        long r1023 = (r1022 + 1) >>> 1;
        if (r1023 < 9007199254740992L) goto L190;
        r013 = r013 - 1;
        r1023 = 4503599627370496L;
    L190:
        long r1024 = r1023 & (-4503599627370497L);
        long r68 = ((((r74 * 217706) >> 16) + 1024) + 63) - r013;
        if (r68 >= 1) goto L193;
    L194:
        r43 = 32;
        long r1025 = 4294967295L;
        String r014 = r39.substring(r8, r123);
        l.f(r014, "this as java.lang.String…ing(startIndex, endIndex)");
        long r235 = r123 << 32;
        long r57 = Float.floatToRawIntBits(Float.parseFloat(r014));
    L199:
        r23 = r235 | (r57 & r1025);
        r72 = r1025;
        goto L203
    L193:
        if (r68 > 2046) goto L194;
        long r236 = (r68 << 52) | r1024;
        if (r18 == false) goto L198;
        r226 = Long.MIN_VALUE;
    L198:
        float r015 = (float) Double.longBitsToDouble(r236 | r226);
        r43 = 32;
        r235 = r123 << 32;
        r57 = Float.floatToRawIntBits(r015);
        r1025 = 4294967295L;
        goto L199
    L185:
        if ((r1022 & 3) != 1) goto L187;
    L201:
        l.f(r39.substring(r8, r123), "this as java.lang.String…ing(startIndex, endIndex)");
        r230 = r123 << 32;
        r56 = Float.floatToRawIntBits(Float.parseFloat(r0)) & 4294967295L;
        goto L169
    L144:
        char r016 = r39.charAt(r67);
        int r237 = r67;
    L145:
        if (r237 == r11) goto L152;
        if (Long.compare(r253 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) goto L152;
        r253 = (r253 * 10) + (r016 - '0');
        r237 = r237 + 1;
        if (r237 < r55) goto L150;
        r016 = 0;
        goto L145
    L150:
        r016 = r39.charAt(r237);
    L152:
        r74 = (r67 - r237) + r15;
    L153:
        r92 = r32;
        r228 = r252;
        r07 = false;
        goto L155
    L108:
        r33 = r22;
        goto L109
    L94:
        if (r132 != '+') goto L96;
    L91:
        r94 = false;
        goto L92
    L88:
        r93 = '-';
        r132 = 0;
        goto L89
    L112:
        r33 = r22;
        r123 = r11;
        r15 = 0;
        goto L113
    L345:
        r66 = 0;
        goto L73
    L66:
        r65 = (int) ((r13 * 281475406208040961L) >>> 48);
        goto L67
    L69:
        r322 = r7;
        r332 = r142;
    L80:
        r322 = r7;
        r67 = r1018;
        r11 = r67;
        r143 = r142;
        r74 = 0;
        goto L81
    L46:
        r12 = r44;
        r45 = r8;
        goto L47
    L35:
        r18 = false;
        goto L37
    L220:
        r33 = r22;
        r92 = r32;
        r17 = r53;
        r43 = r6;
        r34 = r02;
    L18:
        if (r8 >= r32) goto L19;
        r52 = r8;
        goto L14
    L19:
        r53 = 0;
        goto L20
    L344:
        return r22;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public void accept(Object r32, Object r42) {
        h r02 = new h(0, (TaskCompletionSource) r42);
        e r33 = (e) ((j) r32).getService();
        Parcel r43 = r33.zaa();
        zac.zad(r43, r02);
        zac.zac(r43, (a) this.f898b);
        r33.zac(1, r43);
    }

    @Override // n.x
    public void b(n.l r32, boolean r42) {
        switch(this.f897a) {
            case 15: goto L11;
            default: goto L5;
        };
    L11:
        ((LayoutInflaterFactory2C1170s) this.f898b).g(r32);
        return;
    L5:
        if ((r32 instanceof E) == false) goto L7;
        ((E) r32).f13458z.k().c(false);
    L7:
        x r02 = ((C1448i) this.f898b).f13824e;
        if (r02 == null) goto L13;
        r02.b(r32, r42);
        return;
    }

    @Override // y.InterfaceC1952b
    public Object c(C1894n0 r7, Float r8, Float r9, y.d r10, y.g r11) {
        Object r72 = y.l.a(r7, r8.floatValue(), AbstractC1751d.b(0.0f, r9.floatValue()), (C1770x) this.f898b, r10, r11);
        if (r72 != EnumC1740a.f15587a) goto L6;
        return r72;
    L6:
        return (C1951a) r72;
    }

    public void d(C1830f r9) {
        C1972k r02 = r9.f16191b;
        C1969h r12 = r02.f17077a;
        HashMap r22 = (HashMap) this.f898b;
        C1830f r32 = (C1830f) r22.get(r12);
        if (r32 != null) goto L6;
        r22.put(r12, r9);
        return;
    L6:
        EnumC1829e r42 = EnumC1829e.f16186b;
        EnumC1829e r52 = EnumC1829e.f16188d;
        EnumC1829e r6 = r32.f16190a;
        EnumC1829e r7 = r9.f16190a;
        if (r7 == r42) goto L10;
        if (r6 != r52) goto L10;
        r22.put(r12, r9);
        return;
    L10:
        EnumC1829e r92 = EnumC1829e.f16185a;
        if (r7 != r52) goto L14;
        if (r6 == r92) goto L14;
        r22.put(r12, new C1830f(r6, r02));
        return;
    L14:
        EnumC1829e r53 = EnumC1829e.f16187c;
        if (r7 != r53) goto L18;
        if (r6 != r53) goto L18;
        r22.put(r12, new C1830f(r53, r02));
        return;
    L18:
        if (r7 != r53) goto L21;
        if (r6 != r42) goto L21;
        r22.put(r12, new C1830f(r42, r02));
        return;
    L21:
        if (r7 != r92) goto L24;
        if (r6 != r42) goto L24;
        r22.remove(r12);
        return;
    L24:
        if (r7 != r92) goto L27;
        if (r6 != r53) goto L27;
        r22.put(r12, new C1830f(r92, r32.f16191b));
        return;
    L27:
        if (r7 != r42) goto L31;
        if (r6 != r92) goto L31;
        r22.put(r12, new C1830f(r53, r02));
        return;
    L31:
        D5.b.r("Unsupported combination of changes %s after %s", new Object[]{r7, r6});
        throw null;
    }

    @Override // I1.o
    public boolean e(CharSequence r12, int r22, int r32, I1.w r42) {
        if (TextUtils.equals(r12.subSequence(r22, r32), (String) this.f898b) == false) goto L6;
        r42.f2987c = (r42.f2987c & 3) | 4;
        return false;
    L6:
        return true;
    }

    @Override // f.InterfaceC1101b
    public void f(Object r52) {
        Map r53 = (Map) r52;
        String[] r02 = (String[]) r53.keySet().toArray(new String[0]);
        ArrayList r03 = new ArrayList(r53.values());
        int[] r54 = new int[r03.size()];
        int r22 = 0;
    L4:
        if (r22 >= r03.size()) goto L10;
        if (((Boolean) r03.get(r22)).booleanValue() == false) goto L8;
        int r32 = 0;
    L9:
        r54[r22] = r32;
        r22 = r22 + 1;
        goto L4
    L8:
        r32 = -1;
        goto L9
    L10:
        M1.z r55 = (M1.z) this.f898b;
        M1.w r04 = (M1.w) r55.f4038w.pollFirst();
        if (r04 != null) goto L13;
        Log.w("FragmentManager", "No permissions were requested for " + this);
        return;
    L13:
        O r56 = r55.f4020c;
        String r05 = r04.f4007a;
        if (r56.q(r05) != null) goto L21;
        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + r05);
        return;
    }

    public boolean g(C1604m r7, InterfaceC0066p r8, K r9, boolean r10) {
        U.d r02 = (U.d) this.f898b;
        int r12 = r02.f6956c;
        if (r12 <= 0) goto L17;
        Object[] r03 = r02.f6954a;
        int r32 = 0;
        boolean r42 = false;
    L6:
        if (((C1917f) r03[r32]).g(r7, r8, r9, r10) == true) goto L10;
        if (r42 == true) goto L10;
        r42 = false;
    L11:
        r32 = r32 + 1;
        if (r32 < r12) goto L6;
        return r42;
    L10:
        r42 = true;
        goto L11
    L17:
        return false;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new C1262h(new C1380c(), new Z3.a(13), C1255a.f12887f, (C1265k) ((f2.e) this.f898b).get());
    }

    public void h(K r32) {
        U.d r33 = (U.d) this.f898b;
        int r02 = r33.f6956c;
    L3:
        r02 = r02 - 1;
        if ((-1) >= r02) goto L9;
        if (((C1917f) r33.f6954a[r02]).f16727d.f657b != 0) goto L3;
        r33.o(r02);
        goto L3
    }

    @Override // n.x
    public boolean i(n.l r42) {
        switch(this.f897a) {
            case 15: goto L11;
            default: goto L4;
        };
    L4:
        C1448i r02 = (C1448i) this.f898b;
        if (r42 == r02.f13822c) goto L17;
        ((E) r42).f13457A.getClass();
        r02.getClass();
        x r03 = r02.f13824e;
        if (r03 != null) goto L10;
        return false;
    L10:
        return r03.i(r42);
    L17:
        return false;
    L11:
        Window.Callback r04 = ((LayoutInflaterFactory2C1170s) this.f898b).f12436f.getCallback();
        if (r04 == null) goto L18;
        r04.onMenuOpened(108, r42);
        return true;
    L18:
        return true;
    }

    public C1972k k(A3.b r6) {
        int r12 = AbstractC1756i.e(r6.A());
        H r22 = (H) this.f898b;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L10;
        if (r12 != 2) goto L8;
        A3.i r62 = r6.D();
        C1969h r02 = r22.b(r62.y());
        C1975n r63 = H.f(r62.z());
        C1972k r13 = new C1972k(r02);
        r13.f17079c = r63;
        r13.f17078b = 4;
        r13.f17081e = new C1973l();
        r13.f17082f = 2;
        return r13;
    L8:
        D5.b.r("Unknown MaybeDocument %s", new Object[]{r6});
        throw null;
    L10:
        C0536p r03 = r6.z();
        boolean r64 = r6.B();
        C1969h r14 = r22.b(r03.A());
        C1975n r23 = H.f(r03.B());
        C1973l r04 = C1973l.g(r03.z());
        C1972k r42 = new C1972k(r14);
        r42.a(r23, r04);
        if (r64 == false) goto L13;
        r42.f17082f = 2;
    L13:
        return r42;
    L14:
        A3.d r05 = r6.C();
        boolean r65 = r6.B();
        C1972k r06 = C1972k.h(r22.b(r05.y()), H.f(r05.z()));
        if (r65 == false) goto L17;
        r06.f17082f = 2;
    L17:
        return r06;
    }

    public z3.i l(k r12) {
        int r02 = r12.B();
        A0 r13 = r12.C();
        H r22 = (H) this.f898b;
        C0803o r32 = new C0803o(r13.y(), r13.z());
        int r14 = r12.A();
        ArrayList r42 = new ArrayList(r14);
        int r6 = 0;
    L3:
        if (r6 >= r14) goto L5;
        r42.add(r22.c(r12.z(r6)));
        r6 = r6 + 1;
        goto L3
    L5:
        ArrayList r15 = new ArrayList(r12.E());
        int r62 = 0;
    L7:
        if (r62 >= r12.E()) goto L20;
        w0 r7 = r12.D(r62);
        int r8 = r62 + 1;
        if (r8 < r12.E()) goto L11;
    L17:
        r15.add(r22.c(r7));
    L18:
        r62 = r62 + 1;
        goto L7
    L11:
        if (r12.D(r8).K() == false) goto L17;
        D5.b.B(r12.D(r62).L(), "TransformMutation should be preceded by a patch or set mutation", new Object[0]);
        u0 r63 = w0.O(r7);
        Iterator r72 = r12.D(r8).E().w().iterator();
    L14:
        if (r72.hasNext() == false) goto L16;
        C0543x r9 = (C0543x) r72.next();
        r63.f();
        w0.w((w0) r63.f10708b, r9);
        goto L14
    L16:
        r15.add(r22.c((w0) r63.b()));
        r62 = r8;
        goto L18
    L20:
        return new z3.i(r02, r32, r42, r15);
    }

    public x3.H m(A3.g r21) {
        int r12 = 1;
        int r42 = r21.J();
        C1975n r8 = H.f(r21.I());
        C1975n r9 = H.f(r21.E());
        AbstractC0911k r10 = r21.H();
        long r52 = r21.F();
        int r22 = r21.K().ordinal();
        if (r22 == 0) goto L16;
        if (r22 != 1) goto L14;
        j0 r23 = r21.D();
        int r7 = r23.y();
        if (r7 != 1) goto L8;
        boolean r11 = true;
    L9:
        D5.b.B(r11, "DocumentsTarget contained other than 1 document %d", new Object[]{Integer.valueOf(r7)});
        C1974m r02 = H.e(r23.x());
        if (r02.f17066a.size() != 4) goto L12;
        C1974m r03 = C1974m.f17087b;
    L13:
        C1824A r32 = v3.u.a(r03).f();
    L76:
        return new x3.H(r32, r42, r52, n.f16924a, r8, r9, r10, null);
    L12:
        r03 = H.o(r02);
        goto L13
    L8:
        r11 = false;
        goto L9
    L14:
        D5.b.r("Unknown targetType %d", new Object[]{r21.K()});
        throw null;
    L16:
        l0 r24 = r21.G();
        String r112 = r24.y();
        g0 r25 = r24.z();
        C1974m r113 = H.e(r112);
        if (r113.f17066a.size() != 4) goto L19;
        C1974m r33 = C1974m.f17087b;
    L20:
        int r114 = r25.E();
        if (r114 <= 0) goto L29;
        if (r114 != 1) goto L24;
        boolean r115 = true;
    L25:
        D5.b.B(r115, "StructuredQuery.from with more than one collection is not supported.", new Object[0]);
        M r116 = r25.D();
        if (r116.x() == false) goto L28;
        C1974m r122 = r33;
        String r13 = r116.y();
    L31:
        if (r25.N() == false) goto L46;
        v3.k r34 = H.a(r25.J());
        if ((r34 instanceof C1828d) == false) goto L44;
        C1828d r117 = (C1828d) r34;
        ArrayList r14 = r117.f16182a;
        Iterator r15 = r14.iterator();
    L36:
        if (r15.hasNext() == false) goto L42;
        if ((((v3.k) r15.next()) instanceof C1828d) == false) goto L36;
    L42:
        if (r117.e() == false) goto L44;
        List r35 = Collections.unmodifiableList(r14);
    L45:
        List r142 = r35;
        int r36 = r25.H();
        if (r36 <= 0) goto L61;
        ArrayList r72 = new ArrayList(r36);
        int r118 = 0;
    L50:
        if (r118 >= r36) goto L60;
        C0522b0 r152 = r25.G(r118);
        C1971j r04 = C1971j.k(r152.y().x());
        int r212 = r36;
        int r37 = r152.x().ordinal();
        if (r37 != r12) goto L54;
        int r38 = r12;
    L59:
        r72.add(new v3.t(r38, r04));
        r118 = r118 + r12;
        r36 = r212;
        goto L50
    L54:
        if (r37 != 2) goto L56;
        r38 = 2;
        r12 = 1;
        goto L59
    L56:
        D5.b.r("Unrecognized direction %d", new Object[]{r152.x()});
        throw null;
    L60:
        List r153 = r72;
    L63:
        if (r25.L() == false) goto L65;
        long r05 = r25.F().x();
    L67:
        if (r25.M() == false) goto L69;
        C1827c r18 = new C1827c(r25.I().a(), r25.I().x());
    L71:
        if (r25.K() == false) goto L73;
        C1827c r19 = new C1827c(r25.C().a(), !r25.C().x());
    L74:
        r32 = new C1824A(r122, r13, r142, r153, r05, r18, r19);
        goto L76
    L73:
        r19 = null;
        goto L74
    L69:
        r18 = null;
        goto L71
    L65:
        r05 = -1;
        goto L67
    L61:
        r153 = Collections.emptyList();
    L44:
        r35 = Collections.singletonList(r34);
        goto L45
    L46:
        r35 = Collections.emptyList();
        goto L45
    L28:
        r33 = (C1974m) r33.a(r116.y());
        goto L29
    L24:
        r115 = false;
    L29:
        r122 = r33;
        r13 = null;
        goto L31
    L19:
        r33 = H.o(r113);
        goto L20
    }

    public k0 n() {
        return (k0) ((S) this.f898b).getValue();
    }

    @Override // n.j
    public boolean o(n.l r12, MenuItem r22) {
        ((Toolbar) this.f898b).getClass();
        return false;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r9) {
        if ((r9 instanceof C0797i) == false) goto L21;
        A2.a r92 = j3.h.f12752f;
        r92.e("Failure to refresh token; scheduling refresh after failure", new Object[0]);
        j3.h r12 = (j3.h) ((C0) this.f898b).f3535c;
        int r22 = (int) r12.f12754b;
        if (r22 != 30) goto L7;
    L18:
        long r23 = 2 * r12.f12754b;
    L19:
        r12.f12754b = r23;
        long r24 = System.currentTimeMillis();
        r12.f12753a = (r12.f12754b * 1000) + r24;
        r92.e(S0.r.p("Scheduling refresh for ", r12.f12753a), new Object[0]);
        r12.f12756d.postDelayed(r12.f12757e, r12.f12754b * 1000);
        return;
    L7:
        if (r22 == 60) goto L18;
        if (r22 == 120) goto L18;
        if (r22 == 240) goto L18;
        if (r22 == 480) goto L18;
        if (r22 == 960) goto L17;
        r23 = 30;
        goto L19
    L17:
        r23 = 960;
        goto L19
    }

    @Override // n.j
    public void p(n.l r22) {
        Toolbar r23 = (Toolbar) this.f898b;
        C1448i r02 = r23.f8893a.f8818y;
        if (r02 != null) goto L5;
    L7:
        Iterator r24 = ((CopyOnWriteArrayList) r23.L.f877b).iterator();
        if (r24.hasNext() == true) goto L11;
        return;
    L11:
        throw S0.r.o(r24);
    L5:
        if (r02.e() == false) goto L7;
    }

    public Q0 q() {
        I1.j r02 = I1.j.a();
        if (r02.b() == 1) goto L7;
        C0467e0 r12 = C0464d.M(Boolean.FALSE, Q.f6396f);
        r02.g(new K1.c(r12, this));
        return r12;
    L7:
        return new U0.j(true);
    }

    public void r() {
        View r02 = (View) this.f898b;
        if (r02 == null) goto L6;
        ((InputMethodManager) r02.getContext().getSystemService("input_method")).hideSoftInputFromWindow(r02.getWindowToken(), 0);
        return;
    }

    public void t() {
        int r02 = 0;
    L3:
        U.d r12 = (U.d) this.f898b;
        if (r02 >= r12.f6956c) goto L9;
        C1917f r22 = (C1917f) r12.f6954a[r02];
        if (r22.f16726c.f11180r == false) goto L7;
        r02 = r02 + 1;
        r22.t();
        goto L3
    L7:
        r22.y();
        r12.o(r02);
        goto L3
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object r12) {
        C0806c r22 = (C0806c) this.f898b;
        if (((B2.a) r12).f502a == true) goto L5;
    L7:
        boolean r122 = false;
    L8:
        Object r7 = C0806c.f9865f;
        monitor-enter(r7);
        long r32 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L15
        long r52 = System.currentTimeMillis();     // Catch: Throwable -> L15
        if (r122 == false) goto L13;
        AtomicReference r123 = C0806c.f9864e;     // Catch: Throwable -> L15
        Pair r8 = (Pair) r123.getAndSet(null);     // Catch: Throwable -> L15
        if (r8 == null) goto L23;
        ((CancellationTokenSource) r8.second).cancel();     // Catch: Throwable -> L15
    L23:
        CancellationTokenSource r82 = new CancellationTokenSource();     // Catch: Throwable -> L15
        TaskCompletionSource r9 = new TaskCompletionSource(r82.getToken());     // Catch: Throwable -> L15
        r123.set(new Pair(r9, r82));     // Catch: Throwable -> L15
        Intent r124 = new Intent(r22.f9866a, GmsBarcodeScanningDelegateActivity.class);     // Catch: Throwable -> L15
        r124.putExtra("extra_supported_formats", r22.f9867b.f9545a);     // Catch: Throwable -> L15
        r22.f9867b.getClass();     // Catch: Throwable -> L15
        r124.putExtra("extra_allow_manual_input", false);     // Catch: Throwable -> L15
        r22.f9867b.getClass();     // Catch: Throwable -> L15
        r124.putExtra("extra_enable_auto_zoom", true);     // Catch: Throwable -> L15
        r124.setFlags(268435456);     // Catch: Throwable -> L15
        r22.f9866a.startActivity(r124);     // Catch: Throwable -> L15
        Task r125 = r9.getTask().addOnCompleteListener(new C0804a(r22, r32, r52));     // Catch: Throwable -> L15
        monitor-exit(r7);     // Catch: Throwable -> L15
    L25:
        return r125;
    L13:
        if (C0806c.g == true) goto L17;
        Y3.j.a(r22.f9866a);     // Catch: Throwable -> L15
        C0806c.g = true;     // Catch: Throwable -> L15
    L17:
        r22.b(200, r32, r52);     // Catch: Throwable -> L15
        r125 = Tasks.forException(new U3.a("Waiting for the Barcode UI module to be downloaded.", 200));     // Catch: Throwable -> L15
        monitor-exit(r7);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L5:
        if (new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE").resolveActivity(r22.f9866a.getApplicationContext().getPackageManager()) == null) goto L7;
        r122 = true;
        goto L8
    }

    public String toString() {
        switch(this.f897a) {
            case 14: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder();
        String[] r12 = (String[]) this.f898b;
        int r22 = r12.length / 2;
        int r32 = 0;
    L7:
        if (r32 >= r22) goto L23;
        int r42 = r32 * 2;
        String r52 = null;
        if (r42 >= 0) goto L11;
    L14:
        String r6 = null;
    L15:
        r02.append(r6);
        r02.append(": ");
        int r43 = r42 + 1;
        if (r43 < 0) goto L21;
        if (r43 >= r12.length) goto L21;
        r52 = r12[r43];
    L21:
        r02.append(r52);
        r02.append("\n");
        r32 = r32 + 1;
        goto L7
    L11:
        if (r42 >= r12.length) goto L14;
        r6 = r12[r42];
        goto L15
    L23:
        return r02.toString();
    L5:
        return super.toString();
    }

    public void u(Exception r42) {
        l3.i r02 = (l3.i) this.f898b;
        r02.getClass();
        C0971c r12 = new C0971c(r42);
        if (AbstractFutureC0976h.f11041f.j(r02, null, r12) == false) goto L6;
        AbstractFutureC0976h.c(r02);
        return;
    }

    public void v() {
        View r02 = (View) this.f898b;
        if (r02 != null) goto L6;
        return;
    L6:
        if (r02.isInEditMode() == false) goto L8;
    L11:
        r02.requestFocus();
        View r12 = r02;
    L12:
        if (r12 != null) goto L14;
        r12 = r02.getRootView().findViewById(R.id.content);
    L14:
        if (r12 != null) goto L16;
        return;
    L16:
        if (r12.hasWindowFocus() == false) goto L20;
        r12.post(new RunnableC0079d(r12, 27));
        return;
    L20:
        return;
    L8:
        if (r02.onCheckIsTextEditor() == true) goto L11;
        r12 = r02.getRootView().findFocus();
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [C.y] */
    public void w(k0 r6) {
        l.g(r6, "newState");
    L3:
        S r02 = (S) this.f898b;
        Object r12 = r02.getValue();
        k0 r22 = (k0) r12;
        if ((r22 instanceof d0) == false) goto L6;
        boolean r32 = true;
    L7:
        if (r32 == false) goto L10;
    L13:
        r22 = r6;
    L16:
        ?? r33 = P5.c.f5608b;
        if (r12 != null) goto L19;
        r12 = r33;
    L19:
        if (r22 != null) goto L22;
        r22 = r33;
    L22:
        if (r02.h(r12, r22) == false) goto L3;
        return;
    L10:
        if ((r22 instanceof C0147d) == false) goto L15;
        int r34 = r22.f1498a;
        if (r6.f1498a <= r34) goto L16;
    L15:
        if ((r22 instanceof b0) == true) goto L16;
        throw new I0.f();
    L6:
        r32 = l.c(r22, D1.l0.f1503b);
        goto L7
    }

    public void x(Z r42, byte[] r52) {
        AbstractC1379b.c();
        String r02 = "/" + ((String) ((f5.k) this.f898b).j.f724d);     // Catch: Throwable -> L6
        if (r52 == null) goto L8;
        ((f5.k) this.f898b).f12040q = true;     // Catch: Throwable -> L6
        r02 = r02 + "?" + Z2.e.f7619c.c(r52);     // Catch: Throwable -> L6
    L8:
        Object r53 = ((f5.k) this.f898b).f12037n.f12029w;     // Catch: Throwable -> L6
        monitor-enter(r53);     // Catch: Throwable -> L6
        f5.j.k(((f5.k) this.f898b).f12037n, r42, r02);     // Catch: Throwable -> L14
        monitor-exit(r53);     // Catch: Throwable -> L14
        AbstractC1379b.f13436a.getClass();
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L19
    L21:
        throw th;
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    }

    public /* synthetic */ f(i r12, a r22) {
        this.f897a = 0;
        this.f898b = r22;
    }

    public /* synthetic */ f(Object r12, int r22) {
        this.f897a = r22;
        this.f898b = r12;
    }

    public f(int r22) {
        this.f897a = r22;
        switch(r22) {
            case 6: goto L11;
            case 26: goto L8;
            case 27: goto L6;
            default: goto L4;
        };
    L4:
        this.f898b = O5.H.b(D1.l0.f1503b);
        return;
    L6:
        this.f898b = new U.d(new C1917f[16]);
        return;
    L8:
        this.f898b = new HashMap();
        return;
    L11:
        if (Build.VERSION.SDK_INT < 28) goto L13;
        Object r23 = new Z3.a(5);
    L14:
        this.f898b = r23;
        return;
    L13:
        r23 = new C1380c();
        goto L14
    }

    @Override // u.InterfaceC1765s
    public InterfaceC1744C get(int r22) {
        return (C1745D) ((ArrayList) this.f898b).get(r22);
    }

    public f(Y0.b r32) {
        this.f897a = 24;
        this.f898b = new C1703e(AbstractC1706h.f15482a, r32);
    }

    public f(P0 r22) {
        this.f897a = 14;
        ArrayList r23 = r22.f6391b;
        this.f898b = (String[]) r23.toArray(new String[r23.size()]);
    }

    @Override // I1.o
    public Object a() {
        return this;
    }

    public f(E3.b r22) {
        this.f897a = 5;
        Collections.synchronizedMap(new HashMap());
        this.f898b = r22;
    }

    public f(TextView r22) {
        this.f897a = 3;
        this.f898b = new K1.g(r22);
    }

    public f(float r52, float r6, u.r r7) {
        this.f897a = 25;
        H5.g r02 = AbstractC0984a.X(0, r7.b());
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r03 = r02.iterator();
    L4:
        if (((H5.f) r03).f2836c == false) goto L6;
        r12.add(new C1745D(r52, r6, r7.a(((H5.f) r03).b())));
        goto L4
    L6:
        this.f898b = r12;
    }
}
