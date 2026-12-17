package S4;

import U2.e;
import U2.f;
import U2.g;
import android.accounts.Account;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C0872g;
import com.google.android.gms.common.internal.C0875j;
import com.google.android.gms.common.internal.C0876k;
import com.google.android.gms.common.internal.C0884t;
import com.google.android.gms.common.internal.C0886v;
import com.google.android.gms.common.internal.C0887w;
import com.google.android.gms.common.internal.E;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.Q;
import com.google.android.gms.internal.p002firebaseauthapi.zzaiz;
import f.C1100a;
import f.j;
import i3.B;
import i3.C1200a;
import i3.D;
import i3.n;
import i3.o;
import i3.r;
import i3.s;
import i3.v;
import i3.w;
import i3.y;
import i3.z;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6752a;

    public /* synthetic */ c(int r12) {
        this.f6752a = r12;
    }

    public static void a(C0876k r52, Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(r52.f10407a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(r52.f10408b);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(r52.f10409c);
        AbstractC1812s.m(r6, 4, r52.f10410d, false);
        AbstractC1812s.h(r6, 5, r52.f10411e);
        AbstractC1812s.p(r6, 6, r52.f10412f, r7);
        AbstractC1812s.e(r6, 7, r52.f10413l, false);
        AbstractC1812s.l(r6, 8, r52.f10414m, r7, false);
        AbstractC1812s.p(r6, 10, r52.f10415n, r7);
        AbstractC1812s.p(r6, 11, r52.f10416o, r7);
        AbstractC1812s.r(r6, 12, 4);
        r6.writeInt(r52.f10417p ? 1 : 0);
        AbstractC1812s.r(r6, 13, 4);
        r6.writeInt(r52.f10418q);
        boolean r72 = r52.f10419r;
        AbstractC1812s.r(r6, 14, 4);
        r6.writeInt(r72 ? 1 : 0);
        AbstractC1812s.m(r6, 15, r52.f10420s, false);
        AbstractC1812s.t(r02, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r26) {
        switch(this.f6752a) {
            case 0: goto L409;
            case 1: goto L394;
            case 2: goto L382;
            case 3: goto L370;
            case 4: goto L355;
            case 5: goto L348;
            case 6: goto L330;
            case 7: goto L329;
            case 8: goto L316;
            case 9: goto L304;
            case 10: goto L287;
            case 11: goto L269;
            case 12: goto L248;
            case 13: goto L227;
            case 14: goto L209;
            case 15: goto L195;
            case 16: goto L173;
            case 17: goto L167;
            case 18: goto L165;
            case 19: goto L146;
            case 20: goto L137;
            case 21: goto L125;
            case 22: goto L110;
            case 23: goto L89;
            case 24: goto L71;
            case 25: goto L62;
            case 26: goto L44;
            case 27: goto L32;
            case 28: goto L10;
            default: goto L4;
        };
    L4:
        int r22 = u4.c.A(r26);
    L6:
        if (r26.dataPosition() >= r22) goto L8;
        u4.c.z(r26.readInt(), r26);
        goto L6
    L8:
        u4.c.n(r22, r26);
        return new s();
    L10:
        int r23 = u4.c.A(r26);
        Uri r32 = null;
        boolean r42 = false;
        String r6 = null;
        String r7 = null;
        boolean r52 = false;
    L12:
        if (r26.dataPosition() >= r23) goto L26;
        int r8 = r26.readInt();
        char r9 = (char) r8;
        if (r9 != 2) goto L16;
        r6 = u4.c.h(r8, r26);
        goto L12
    L16:
        if (r9 != 3) goto L18;
        r7 = u4.c.h(r8, r26);
        goto L12
    L18:
        if (r9 != 4) goto L20;
        r42 = u4.c.p(r8, r26);
        goto L12
    L20:
        if (r9 != 5) goto L21;
        r52 = u4.c.p(r8, r26);
        goto L12
    L21:
        u4.c.z(r8, r26);
        goto L12
    L26:
        u4.c.n(r23, r26);
        B r12 = new B();
        r12.f12536a = r6;
        r12.f12537b = r7;
        r12.f12538c = r42;
        r12.f12539d = r52;
        if (TextUtils.isEmpty(r7) == true) goto L30;
        r32 = Uri.parse(r7);
    L30:
        r12.f12540e = r32;
        return r12;
    L32:
        int r24 = u4.c.A(r26);
        String r33 = null;
        String r43 = null;
    L34:
        if (r26.dataPosition() >= r24) goto L42;
        int r53 = r26.readInt();
        char r62 = (char) r53;
        if (r62 != 1) goto L38;
        r33 = u4.c.h(r53, r26);
        goto L34
    L38:
        if (r62 != 2) goto L39;
        r43 = u4.c.h(r53, r26);
        goto L34
    L39:
        u4.c.z(r53, r26);
        goto L34
    L42:
        u4.c.n(r24, r26);
        return new z(r33, r43);
    L44:
        int r25 = u4.c.A(r26);
        String r72 = null;
        String r82 = null;
        zzaiz r11 = null;
        long r92 = 0;
    L46:
        if (r26.dataPosition() >= r25) goto L60;
        int r34 = r26.readInt();
        char r44 = (char) r34;
        if (r44 != 1) goto L50;
        r72 = u4.c.h(r34, r26);
        goto L46
    L50:
        if (r44 != 2) goto L52;
        r82 = u4.c.h(r34, r26);
        goto L46
    L52:
        if (r44 != 3) goto L54;
        r92 = u4.c.w(r34, r26);
        goto L46
    L54:
        if (r44 != 4) goto L55;
        r11 = (zzaiz) u4.c.g(r26, r34, zzaiz.CREATOR);
        goto L46
    L55:
        u4.c.z(r34, r26);
        goto L46
    L60:
        u4.c.n(r25, r26);
        return new y(r72, r82, r92, r11);
    L62:
        int r27 = u4.c.A(r26);
        String r35 = null;
    L64:
        if (r26.dataPosition() >= r27) goto L69;
        int r45 = r26.readInt();
        if (((char) r45) != 1) goto L67;
        r35 = u4.c.h(r45, r26);
        goto L64
    L67:
        u4.c.z(r45, r26);
        goto L64
    L69:
        u4.c.n(r27, r26);
        return new w(r35);
    L71:
        int r28 = u4.c.A(r26);
        String r73 = null;
        String r83 = null;
        String r112 = null;
        long r93 = 0;
    L73:
        if (r26.dataPosition() >= r28) goto L87;
        int r36 = r26.readInt();
        char r46 = (char) r36;
        if (r46 != 1) goto L77;
        r73 = u4.c.h(r36, r26);
        goto L73
    L77:
        if (r46 != 2) goto L79;
        r83 = u4.c.h(r36, r26);
        goto L73
    L79:
        if (r46 != 3) goto L81;
        r93 = u4.c.w(r36, r26);
        goto L73
    L81:
        if (r46 != 4) goto L82;
        r112 = u4.c.h(r36, r26);
        goto L73
    L82:
        u4.c.z(r36, r26);
        goto L73
    L87:
        u4.c.n(r28, r26);
        return new v(r73, r83, r93, r112);
    L89:
        int r29 = u4.c.A(r26);
        String r63 = null;
        String r74 = null;
        String r84 = null;
        String r94 = null;
        boolean r10 = false;
    L91:
        if (r26.dataPosition() >= r29) goto L108;
        int r37 = r26.readInt();
        char r47 = (char) r37;
        if (r47 != 1) goto L95;
        r63 = u4.c.h(r37, r26);
        goto L91
    L95:
        if (r47 != 2) goto L97;
        r74 = u4.c.h(r37, r26);
        goto L91
    L97:
        if (r47 != 4) goto L99;
        r84 = u4.c.h(r37, r26);
        goto L91
    L99:
        if (r47 != 5) goto L101;
        r10 = u4.c.p(r37, r26);
        goto L91
    L101:
        if (r47 != 6) goto L102;
        r94 = u4.c.h(r37, r26);
        goto L91
    L102:
        u4.c.z(r37, r26);
        goto L91
    L108:
        u4.c.n(r29, r26);
        return new r(r63, r74, r84, r94, r10);
    L110:
        int r210 = u4.c.A(r26);
        String r38 = null;
        String r48 = null;
        String r54 = null;
    L112:
        if (r26.dataPosition() >= r210) goto L123;
        int r64 = r26.readInt();
        char r75 = (char) r64;
        if (r75 != 1) goto L116;
        r38 = u4.c.h(r64, r26);
        goto L112
    L116:
        if (r75 != 2) goto L118;
        r48 = u4.c.h(r64, r26);
        goto L112
    L118:
        if (r75 != 3) goto L119;
        r54 = u4.c.h(r64, r26);
        goto L112
    L119:
        u4.c.z(r64, r26);
        goto L112
    L123:
        u4.c.n(r210, r26);
        return new D(r38, r48, r54);
    L125:
        int r211 = u4.c.A(r26);
        String r39 = null;
        String r49 = null;
    L127:
        if (r26.dataPosition() >= r211) goto L135;
        int r55 = r26.readInt();
        char r65 = (char) r55;
        if (r65 != 1) goto L131;
        r39 = u4.c.h(r55, r26);
        goto L127
    L131:
        if (r65 != 2) goto L132;
        r49 = u4.c.h(r55, r26);
        goto L127
    L132:
        u4.c.z(r55, r26);
        goto L127
    L135:
        u4.c.n(r211, r26);
        return new o(r39, r49);
    L137:
        int r212 = u4.c.A(r26);
        String r310 = null;
    L139:
        if (r26.dataPosition() >= r212) goto L144;
        int r410 = r26.readInt();
        if (((char) r410) != 1) goto L142;
        r310 = u4.c.h(r410, r26);
        goto L139
    L142:
        u4.c.z(r410, r26);
        goto L139
    L144:
        u4.c.n(r212, r26);
        return new n(r310);
    L146:
        int r213 = u4.c.A(r26);
        String r66 = null;
        String r76 = null;
        String r85 = null;
        String r95 = null;
        String r113 = null;
        String r13 = null;
        String r15 = null;
        String r16 = null;
        boolean r102 = false;
        boolean r122 = false;
        int r14 = 0;
    L148:
        if (r26.dataPosition() >= r213) goto L163;
        int r311 = r26.readInt();
        switch(((char) r311)) {
            case 1: goto L162;
            case 2: goto L161;
            case 3: goto L160;
            case 4: goto L159;
            case 5: goto L158;
            case 6: goto L157;
            case 7: goto L156;
            case 8: goto L155;
            case 9: goto L154;
            case 10: goto L153;
            case 11: goto L152;
            default: goto L151;
        };
    L152:
        r16 = u4.c.h(r311, r26);
        goto L148
    L153:
        r15 = u4.c.h(r311, r26);
        goto L148
    L154:
        r14 = u4.c.u(r311, r26);
        goto L148
    L155:
        r13 = u4.c.h(r311, r26);
        goto L148
    L156:
        r122 = u4.c.p(r311, r26);
        goto L148
    L157:
        r113 = u4.c.h(r311, r26);
        goto L148
    L158:
        r102 = u4.c.p(r311, r26);
        goto L148
    L159:
        r95 = u4.c.h(r311, r26);
        goto L148
    L160:
        r85 = u4.c.h(r311, r26);
        goto L148
    L161:
        r76 = u4.c.h(r311, r26);
        goto L148
    L162:
        r66 = u4.c.h(r311, r26);
        goto L148
    L151:
        u4.c.z(r311, r26);
        goto L148
    L163:
        u4.c.n(r213, r26);
        return new C1200a(r66, r76, r85, r95, r102, r113, r122, r13, r14, r15, r16);
    L165:
        l.g(r26, "inParcel");
        Parcelable r312 = r26.readParcelable(IntentSender.class.getClassLoader());
        l.d(r312);
        return new j((IntentSender) r312, (Intent) r26.readParcelable(Intent.class.getClassLoader()), r26.readInt(), r26.readInt());
    L167:
        l.g(r26, "parcel");
        int r313 = r26.readInt();
        if (r26.readInt() != 0) goto L170;
        Intent r17 = null;
    L172:
        return new C1100a(r17, r313);
    L170:
        r17 = (Intent) Intent.CREATOR.createFromParcel(r26);
        goto L172
    L173:
        int r214 = u4.c.A(r26);
        Scope[] r314 = C0876k.f10405t;
        Scope[] r142 = r314;
        Bundle r152 = new Bundle();
        com.google.android.gms.common.c[] r172 = C0876k.f10406u;
        com.google.android.gms.common.c[] r18 = r172;
        String r123 = null;
        IBinder r132 = null;
        Account r162 = null;
        String r222 = null;
        int r96 = 0;
        int r103 = 0;
        int r114 = 0;
        boolean r19 = false;
        int r20 = 0;
        boolean r21 = false;
    L175:
        if (r26.dataPosition() >= r214) goto L193;
        int r315 = r26.readInt();
        switch(((char) r315)) {
            case 1: goto L192;
            case 2: goto L191;
            case 3: goto L190;
            case 4: goto L189;
            case 5: goto L188;
            case 6: goto L187;
            case 7: goto L186;
            case 8: goto L185;
            case 9: goto L178;
            case 10: goto L184;
            case 11: goto L183;
            case 12: goto L182;
            case 13: goto L181;
            case 14: goto L180;
            case 15: goto L179;
            default: goto L178;
        };
    L179:
        r222 = u4.c.h(r315, r26);
        goto L175
    L180:
        r21 = u4.c.p(r315, r26);
        goto L175
    L181:
        r20 = u4.c.u(r315, r26);
        goto L175
    L182:
        r19 = u4.c.p(r315, r26);
        goto L175
    L183:
        r18 = (com.google.android.gms.common.c[]) u4.c.k(r26, r315, com.google.android.gms.common.c.CREATOR);
        goto L175
    L184:
        r172 = (com.google.android.gms.common.c[]) u4.c.k(r26, r315, com.google.android.gms.common.c.CREATOR);
        goto L175
    L185:
        r162 = (Account) u4.c.g(r26, r315, Account.CREATOR);
        goto L175
    L186:
        r152 = u4.c.d(r315, r26);
        goto L175
    L187:
        r142 = (Scope[]) u4.c.k(r26, r315, Scope.CREATOR);
        goto L175
    L188:
        r132 = u4.c.t(r315, r26);
        goto L175
    L189:
        r123 = u4.c.h(r315, r26);
        goto L175
    L190:
        r114 = u4.c.u(r315, r26);
        goto L175
    L191:
        r103 = u4.c.u(r315, r26);
        goto L175
    L192:
        r96 = u4.c.u(r315, r26);
        goto L175
    L178:
        u4.c.z(r315, r26);
        goto L175
    L193:
        u4.c.n(r214, r26);
        return new C0876k(r96, r103, r114, r123, r132, r142, r152, r162, r172, r18, r19, r20, r21, r222);
    L195:
        int r215 = u4.c.A(r26);
        C0886v r67 = null;
        int[] r97 = null;
        int[] r115 = null;
        boolean r77 = false;
        boolean r86 = false;
        int r104 = 0;
    L197:
        if (r26.dataPosition() >= r215) goto L207;
        int r316 = r26.readInt();
        switch(((char) r316)) {
            case 1: goto L206;
            case 2: goto L205;
            case 3: goto L204;
            case 4: goto L203;
            case 5: goto L202;
            case 6: goto L201;
            default: goto L200;
        };
    L201:
        r115 = u4.c.f(r316, r26);
        goto L197
    L202:
        r104 = u4.c.u(r316, r26);
        goto L197
    L203:
        r97 = u4.c.f(r316, r26);
        goto L197
    L204:
        r86 = u4.c.p(r316, r26);
        goto L197
    L205:
        r77 = u4.c.p(r316, r26);
        goto L197
    L206:
        r67 = (C0886v) u4.c.g(r26, r316, C0886v.CREATOR);
        goto L197
    L200:
        u4.c.z(r316, r26);
        goto L197
    L207:
        u4.c.n(r215, r26);
        return new C0875j(r67, r77, r86, r97, r104, r115);
    L209:
        int r216 = u4.c.A(r26);
        Bundle r317 = null;
        C0875j r56 = null;
        int r68 = 0;
        com.google.android.gms.common.c[] r411 = null;
    L211:
        if (r26.dataPosition() >= r216) goto L225;
        int r78 = r26.readInt();
        char r87 = (char) r78;
        if (r87 != 1) goto L215;
        r317 = u4.c.d(r78, r26);
        goto L211
    L215:
        if (r87 != 2) goto L217;
        r411 = (com.google.android.gms.common.c[]) u4.c.k(r26, r78, com.google.android.gms.common.c.CREATOR);
        goto L211
    L217:
        if (r87 != 3) goto L219;
        r68 = u4.c.u(r78, r26);
        goto L211
    L219:
        if (r87 != 4) goto L220;
        r56 = (C0875j) u4.c.g(r26, r78, C0875j.CREATOR);
        goto L211
    L220:
        u4.c.z(r78, r26);
        goto L211
    L225:
        u4.c.n(r216, r26);
        Q r110 = new Q();
        r110.f10365a = r317;
        r110.f10366b = r411;
        r110.f10367c = r68;
        r110.f10368d = r56;
        return r110;
    L227:
        int r217 = u4.c.A(r26);
        int r57 = 0;
        boolean r69 = false;
        boolean r79 = false;
        int r88 = 0;
        int r98 = 0;
    L229:
        if (r26.dataPosition() >= r217) goto L246;
        int r318 = r26.readInt();
        char r412 = (char) r318;
        if (r412 != 1) goto L233;
        r57 = u4.c.u(r318, r26);
        goto L229
    L233:
        if (r412 != 2) goto L235;
        r69 = u4.c.p(r318, r26);
        goto L229
    L235:
        if (r412 != 3) goto L237;
        r79 = u4.c.p(r318, r26);
        goto L229
    L237:
        if (r412 != 4) goto L239;
        r88 = u4.c.u(r318, r26);
        goto L229
    L239:
        if (r412 != 5) goto L240;
        r98 = u4.c.u(r318, r26);
        goto L229
    L240:
        u4.c.z(r318, r26);
        goto L229
    L246:
        u4.c.n(r217, r26);
        return new C0886v(r57, r69, r79, r88, r98);
    L248:
        int r218 = u4.c.A(r26);
        int r610 = 0;
        boolean r99 = false;
        boolean r105 = false;
        IBinder r710 = null;
        com.google.android.gms.common.a r89 = null;
    L250:
        if (r26.dataPosition() >= r218) goto L267;
        int r319 = r26.readInt();
        char r413 = (char) r319;
        if (r413 != 1) goto L254;
        r610 = u4.c.u(r319, r26);
        goto L250
    L254:
        if (r413 != 2) goto L256;
        r710 = u4.c.t(r319, r26);
        goto L250
    L256:
        if (r413 != 3) goto L258;
        r89 = (com.google.android.gms.common.a) u4.c.g(r26, r319, com.google.android.gms.common.a.CREATOR);
        goto L250
    L258:
        if (r413 != 4) goto L260;
        r99 = u4.c.p(r319, r26);
        goto L250
    L260:
        if (r413 != 5) goto L261;
        r105 = u4.c.p(r319, r26);
        goto L250
    L261:
        u4.c.z(r319, r26);
        goto L250
    L267:
        u4.c.n(r218, r26);
        return new F(r610, r710, r89, r99, r105);
    L269:
        int r219 = u4.c.A(r26);
        Account r320 = null;
        int r58 = 0;
        int r611 = 0;
        GoogleSignInAccount r414 = null;
    L271:
        if (r26.dataPosition() >= r219) goto L285;
        int r711 = r26.readInt();
        char r810 = (char) r711;
        if (r810 != 1) goto L275;
        r58 = u4.c.u(r711, r26);
        goto L271
    L275:
        if (r810 != 2) goto L277;
        r320 = (Account) u4.c.g(r26, r711, Account.CREATOR);
        goto L271
    L277:
        if (r810 != 3) goto L279;
        r611 = u4.c.u(r711, r26);
        goto L271
    L279:
        if (r810 != 4) goto L280;
        r414 = (GoogleSignInAccount) u4.c.g(r26, r711, GoogleSignInAccount.CREATOR);
        goto L271
    L280:
        u4.c.z(r711, r26);
        goto L271
    L285:
        u4.c.n(r219, r26);
        return new E(r58, r320, r611, r414);
    L287:
        int r220 = u4.c.A(r26);
        int r192 = -1;
        int r910 = 0;
        int r106 = 0;
        int r116 = 0;
        int r182 = 0;
        String r163 = null;
        String r173 = null;
        long r124 = 0;
        long r143 = 0;
    L289:
        if (r26.dataPosition() >= r220) goto L302;
        int r321 = r26.readInt();
        switch(((char) r321)) {
            case 1: goto L301;
            case 2: goto L300;
            case 3: goto L299;
            case 4: goto L298;
            case 5: goto L297;
            case 6: goto L296;
            case 7: goto L295;
            case 8: goto L294;
            case 9: goto L293;
            default: goto L292;
        };
    L293:
        r192 = u4.c.u(r321, r26);
        goto L289
    L294:
        r182 = u4.c.u(r321, r26);
        goto L289
    L295:
        r173 = u4.c.h(r321, r26);
        goto L289
    L296:
        r163 = u4.c.h(r321, r26);
        goto L289
    L297:
        r143 = u4.c.w(r321, r26);
        goto L289
    L298:
        r124 = u4.c.w(r321, r26);
        goto L289
    L299:
        r116 = u4.c.u(r321, r26);
        goto L289
    L300:
        r106 = u4.c.u(r321, r26);
        goto L289
    L301:
        r910 = u4.c.u(r321, r26);
        goto L289
    L292:
        u4.c.z(r321, r26);
        goto L289
    L302:
        u4.c.n(r220, r26);
        return new C0884t(r910, r106, r116, r124, r143, r163, r173, r182, r192);
    L304:
        int r221 = u4.c.A(r26);
        ArrayList r322 = null;
        int r415 = 0;
    L306:
        if (r26.dataPosition() >= r221) goto L314;
        int r59 = r26.readInt();
        char r612 = (char) r59;
        if (r612 != 1) goto L310;
        r415 = u4.c.u(r59, r26);
        goto L306
    L310:
        if (r612 != 2) goto L311;
        r322 = u4.c.l(r26, r59, C0884t.CREATOR);
        goto L306
    L311:
        u4.c.z(r59, r26);
        goto L306
    L314:
        u4.c.n(r221, r26);
        return new C0887w(r415, r322);
    L316:
        int r223 = u4.c.A(r26);
        String r323 = null;
        int r416 = 0;
    L318:
        if (r26.dataPosition() >= r223) goto L326;
        int r510 = r26.readInt();
        char r613 = (char) r510;
        if (r613 != 1) goto L322;
        r416 = u4.c.u(r510, r26);
        goto L318
    L322:
        if (r613 != 2) goto L323;
        r323 = u4.c.h(r510, r26);
        goto L318
    L323:
        u4.c.z(r510, r26);
        goto L318
    L326:
        u4.c.n(r223, r26);
        return new C0872g(r416, r323);
    L330:
        l.g(r26, "parcel");
        if (r26.readInt() == 0) goto L333;
        boolean r614 = true;
    L334:
        int r712 = r26.readInt();
        float r811 = r26.readFloat();
        float r911 = r26.readFloat();
        float r107 = r26.readFloat();
        float r117 = r26.readFloat();
        int r125 = r26.readInt();
        int r133 = r26.readInt();
        int r144 = r26.readInt();
        float r153 = r26.readFloat();
        float r164 = r26.readFloat();
        float r174 = r26.readFloat();
        float r183 = r26.readFloat();
        float r193 = r26.readFloat();
        if (r26.readInt() == 0) goto L337;
        boolean r202 = true;
    L338:
        long r2110 = r26.readLong();
        if (r26.readInt() == 0) goto L341;
        boolean r232 = true;
    L342:
        float r242 = r26.readFloat();
        if (r26.readInt() == 0) goto L345;
        boolean r111 = true;
    L347:
        return new X4.b(r614, r712, r811, r911, r107, r117, r125, r133, r144, r153, r164, r174, r183, r193, r202, r2110, r232, r242, r111);
    L345:
        r111 = false;
        goto L347
    L341:
        r232 = false;
        goto L342
    L337:
        r202 = false;
        goto L338
    L333:
        r614 = false;
        goto L334
    L348:
        l.g(r26, "parcel");
        if (r26.readInt() == 0) goto L352;
        boolean r324 = true;
    L354:
        return new U4.b(r324, r26.readInt(), r26.readFloat(), r26.readFloat(), r26.readFloat(), r26.readFloat());
    L352:
        r324 = false;
        goto L354
    L355:
        int r224 = u4.c.A(r26);
        com.google.android.gms.common.a r325 = null;
        int r511 = 0;
        F r417 = null;
    L357:
        if (r26.dataPosition() >= r224) goto L368;
        int r615 = r26.readInt();
        char r713 = (char) r615;
        if (r713 != 1) goto L361;
        r511 = u4.c.u(r615, r26);
        goto L357
    L361:
        if (r713 != 2) goto L363;
        r325 = (com.google.android.gms.common.a) u4.c.g(r26, r615, com.google.android.gms.common.a.CREATOR);
        goto L357
    L363:
        if (r713 != 3) goto L364;
        r417 = (F) u4.c.g(r26, r615, F.CREATOR);
        goto L357
    L364:
        u4.c.z(r615, r26);
        goto L357
    L368:
        u4.c.n(r224, r26);
        return new g(r511, r325, r417);
    L370:
        int r225 = u4.c.A(r26);
        E r326 = null;
        int r418 = 0;
    L372:
        if (r26.dataPosition() >= r225) goto L380;
        int r512 = r26.readInt();
        char r616 = (char) r512;
        if (r616 != 1) goto L376;
        r418 = u4.c.u(r512, r26);
        goto L372
    L376:
        if (r616 != 2) goto L377;
        r326 = (E) u4.c.g(r26, r512, E.CREATOR);
        goto L372
    L377:
        u4.c.z(r512, r26);
        goto L372
    L380:
        u4.c.n(r225, r26);
        return new f(r418, r326);
    L382:
        int r226 = u4.c.A(r26);
        ArrayList r327 = null;
        String r419 = null;
    L384:
        if (r26.dataPosition() >= r226) goto L392;
        int r513 = r26.readInt();
        char r617 = (char) r513;
        if (r617 != 1) goto L388;
        r327 = u4.c.j(r513, r26);
        goto L384
    L388:
        if (r617 != 2) goto L389;
        r419 = u4.c.h(r513, r26);
        goto L384
    L389:
        u4.c.z(r513, r26);
        goto L384
    L392:
        u4.c.n(r226, r26);
        return new e(r419, r327);
    L394:
        int r227 = u4.c.A(r26);
        Intent r328 = null;
        int r420 = 0;
        int r514 = 0;
    L396:
        if (r26.dataPosition() >= r227) goto L407;
        int r618 = r26.readInt();
        char r714 = (char) r618;
        if (r714 != 1) goto L400;
        r420 = u4.c.u(r618, r26);
        goto L396
    L400:
        if (r714 != 2) goto L402;
        r514 = u4.c.u(r618, r26);
        goto L396
    L402:
        if (r714 != 3) goto L403;
        r328 = (Intent) u4.c.g(r26, r618, Intent.CREATOR);
        goto L396
    L403:
        u4.c.z(r618, r26);
        goto L396
    L407:
        u4.c.n(r227, r26);
        return new U2.b(r420, r514, r328);
    L409:
        l.g(r26, "parcel");
        if (r26.readInt() == 0) goto L412;
        boolean r619 = true;
    L414:
        if (r26.readInt() == 0) goto L416;
        boolean r715 = true;
    L417:
        int r812 = r26.readInt();
        float r912 = r26.readFloat();
        if (r26.readInt() == 0) goto L420;
        boolean r108 = true;
    L421:
        int r118 = r26.readInt();
        int r126 = r26.readInt();
        String r134 = r26.readString();
        String r145 = r26.readString();
        if (r26.readInt() == 0) goto L424;
        boolean r154 = true;
    L426:
        return new d(r619, r715, r812, r912, r108, r118, r126, r134, r145, r154, C4.s.valueOf(r26.readString()), r26.readString(), (C4.g) r26.readParcelable(d.class.getClassLoader()));
    L424:
        r154 = false;
        goto L426
    L420:
        r108 = false;
        goto L421
    L416:
        r715 = false;
        goto L417
    L412:
        r619 = false;
        goto L414
    L329:
        return new ParcelImpl(r26);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f6752a) {
            case 0: goto L63;
            case 1: goto L61;
            case 2: goto L59;
            case 3: goto L57;
            case 4: goto L55;
            case 5: goto L53;
            case 6: goto L51;
            case 7: goto L49;
            case 8: goto L47;
            case 9: goto L45;
            case 10: goto L43;
            case 11: goto L41;
            case 12: goto L39;
            case 13: goto L37;
            case 14: goto L35;
            case 15: goto L33;
            case 16: goto L31;
            case 17: goto L29;
            case 18: goto L27;
            case 19: goto L25;
            case 20: goto L23;
            case 21: goto L21;
            case 22: goto L19;
            case 23: goto L17;
            case 24: goto L15;
            case 25: goto L13;
            case 26: goto L11;
            case 27: goto L9;
            case 28: goto L7;
            default: goto L5;
        };
    L5:
        return new s[r22];
    L7:
        return new B[r22];
    L9:
        return new z[r22];
    L11:
        return new y[r22];
    L13:
        return new w[r22];
    L15:
        return new v[r22];
    L17:
        return new r[r22];
    L19:
        return new D[r22];
    L21:
        return new o[r22];
    L23:
        return new n[r22];
    L25:
        return new C1200a[r22];
    L27:
        return new j[r22];
    L29:
        return new C1100a[r22];
    L31:
        return new C0876k[r22];
    L33:
        return new C0875j[r22];
    L35:
        return new Q[r22];
    L37:
        return new C0886v[r22];
    L39:
        return new F[r22];
    L41:
        return new E[r22];
    L43:
        return new C0884t[r22];
    L45:
        return new C0887w[r22];
    L47:
        return new C0872g[r22];
    L49:
        return new ParcelImpl[r22];
    L51:
        return new X4.b[r22];
    L53:
        return new U4.b[r22];
    L55:
        return new g[r22];
    L57:
        return new f[r22];
    L59:
        return new e[r22];
    L61:
        return new U2.b[r22];
    L63:
        return new d[r22];
    }
}
