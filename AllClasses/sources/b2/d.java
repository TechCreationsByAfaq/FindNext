package B2;

import C4.e;
import E2.g;
import E2.h;
import M1.C0335b;
import M1.D;
import M1.w;
import O2.A;
import O2.C;
import O2.C0355f;
import O2.C0356g;
import O2.C0358i;
import O2.C0359j;
import O2.C0360k;
import O2.C0362m;
import O2.C0371w;
import O2.C0372x;
import O2.C0373y;
import O2.C0374z;
import O2.EnumC0352c;
import O2.F;
import O2.L;
import O2.P;
import O2.Q;
import O2.S;
import O2.T;
import O2.c0;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import com.mapbox.maps.ImageHolder;
import f5.f;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f507a;

    public /* synthetic */ d(int r12) {
        this.f507a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r28) {
        switch(this.f507a) {
            case 0: goto L374;
            case 1: goto L365;
            case 2: goto L353;
            case 3: goto L339;
            case 4: goto L291;
            case 5: goto L279;
            case 6: goto L267;
            case 7: goto L252;
            case 8: goto L237;
            case 9: goto L222;
            case 10: goto L207;
            case 11: goto L189;
            case 12: goto L179;
            case 13: goto L157;
            case 14: goto L156;
            case 15: goto L153;
            case 16: goto L151;
            case 17: goto L150;
            case 18: goto L133;
            case 19: goto L387;
            case 20: goto L118;
            case 21: goto L109;
            case 22: goto L100;
            case 23: goto L91;
            case 24: goto L82;
            case 25: goto L66;
            case 26: goto L47;
            case 27: goto L31;
            case 28: goto L16;
            default: goto L4;
        };
    L4:
        int r22 = u4.c.A(r28);
        String r32 = null;
        Integer r42 = null;
    L6:
        if (r28.dataPosition() >= r22) goto L14;
        int r52 = r28.readInt();
        char r6 = (char) r52;
        if (r6 != 2) goto L10;
        r32 = u4.c.h(r52, r28);
        goto L6
    L10:
        if (r6 != 3) goto L11;
        r42 = u4.c.v(r52, r28);
        goto L6
    L11:
        u4.c.z(r52, r28);
        goto L6
    L14:
        u4.c.n(r22, r28);
        return new A(r32, r42.intValue());
    L16:
        int r23 = u4.c.A(r28);
        String r33 = null;
        byte[] r43 = null;
        ArrayList r53 = null;
    L18:
        if (r28.dataPosition() >= r23) goto L29;
        int r62 = r28.readInt();
        char r7 = (char) r62;
        if (r7 != 2) goto L22;
        r33 = u4.c.h(r62, r28);
        goto L18
    L22:
        if (r7 != 3) goto L24;
        r43 = u4.c.e(r62, r28);
        goto L18
    L24:
        if (r7 != 4) goto L25;
        r53 = u4.c.l(r28, r62, Transport.CREATOR);
        goto L18
    L25:
        u4.c.z(r62, r28);
        goto L18
    L29:
        u4.c.n(r23, r28);
        return new C0374z(r33, r43, r53);
    L31:
        int r24 = u4.c.A(r28);
        String r54 = null;
        String r63 = null;
        byte[] r72 = null;
        C0359j r8 = null;
        C0358i r9 = null;
        C0360k r10 = null;
        C0356g r11 = null;
        String r12 = null;
    L33:
        if (r28.dataPosition() >= r24) goto L45;
        int r34 = r28.readInt();
        switch(((char) r34)) {
            case 1: goto L44;
            case 2: goto L43;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L40;
            case 6: goto L39;
            case 7: goto L38;
            case 8: goto L37;
            default: goto L36;
        };
    L37:
        r12 = u4.c.h(r34, r28);
        goto L33
    L38:
        r11 = (C0356g) u4.c.g(r28, r34, C0356g.CREATOR);
        goto L33
    L39:
        r10 = (C0360k) u4.c.g(r28, r34, C0360k.CREATOR);
        goto L33
    L40:
        r9 = (C0358i) u4.c.g(r28, r34, C0358i.CREATOR);
        goto L33
    L41:
        r8 = (C0359j) u4.c.g(r28, r34, C0359j.CREATOR);
        goto L33
    L42:
        r72 = u4.c.e(r34, r28);
        goto L33
    L43:
        r63 = u4.c.h(r34, r28);
        goto L33
    L44:
        r54 = u4.c.h(r34, r28);
        goto L33
    L36:
        u4.c.z(r34, r28);
        goto L33
    L45:
        u4.c.n(r24, r28);
        return new C0372x(r54, r63, r72, r8, r9, r10, r11, r12);
    L47:
        int r25 = u4.c.A(r28);
        C r55 = null;
        F r64 = null;
        byte[] r73 = null;
        ArrayList r82 = null;
        Double r92 = null;
        ArrayList r102 = null;
        C0362m r112 = null;
        Integer r122 = null;
        L r13 = null;
        String r14 = null;
        C0355f r15 = null;
    L49:
        if (r28.dataPosition() >= r25) goto L64;
        int r35 = r28.readInt();
        switch(((char) r35)) {
            case 2: goto L63;
            case 3: goto L62;
            case 4: goto L61;
            case 5: goto L60;
            case 6: goto L59;
            case 7: goto L58;
            case 8: goto L57;
            case 9: goto L56;
            case 10: goto L55;
            case 11: goto L54;
            case 12: goto L53;
            default: goto L52;
        };
    L53:
        r15 = (C0355f) u4.c.g(r28, r35, C0355f.CREATOR);
        goto L49
    L54:
        r14 = u4.c.h(r35, r28);
        goto L49
    L55:
        r13 = (L) u4.c.g(r28, r35, L.CREATOR);
        goto L49
    L56:
        r122 = u4.c.v(r35, r28);
        goto L49
    L57:
        r112 = (C0362m) u4.c.g(r28, r35, C0362m.CREATOR);
        goto L49
    L58:
        r102 = u4.c.l(r28, r35, C0374z.CREATOR);
        goto L49
    L59:
        r92 = u4.c.r(r35, r28);
        goto L49
    L60:
        r82 = u4.c.l(r28, r35, A.CREATOR);
        goto L49
    L61:
        r73 = u4.c.e(r35, r28);
        goto L49
    L62:
        r64 = (F) u4.c.g(r28, r35, F.CREATOR);
        goto L49
    L63:
        r55 = (C) u4.c.g(r28, r35, C.CREATOR);
        goto L49
    L52:
        u4.c.z(r35, r28);
        goto L49
    L64:
        u4.c.n(r25, r28);
        return new C0373y(r55, r64, r73, r82, r92, r102, r112, r122, r13, r14, r15);
    L66:
        int r26 = u4.c.A(r28);
    L67:
        byte[][] r44 = null;
    L69:
        if (r28.dataPosition() >= r26) goto L80;
        int r56 = r28.readInt();
        if (((char) r56) != 1) goto L72;
        int r45 = u4.c.y(r56, r28);
        int r57 = r28.dataPosition();
        if (r45 == 0) goto L67;
        int r65 = r28.readInt();
        byte[][] r74 = new byte[r65][];
        int r83 = 0;
    L77:
        if (r83 >= r65) goto L79;
        r74[r83] = r28.createByteArray();
        r83 = r83 + 1;
        goto L77
    L79:
        r28.setDataPosition(r57 + r45);
        r44 = r74;
        goto L69
    L72:
        u4.c.z(r56, r28);
        goto L69
    L80:
        u4.c.n(r26, r28);
        return new T(r44);
    L82:
        int r27 = u4.c.A(r28);
        String r36 = null;
    L84:
        if (r28.dataPosition() >= r27) goto L89;
        int r46 = r28.readInt();
        if (((char) r46) != 1) goto L87;
        r36 = u4.c.h(r46, r28);
        goto L84
    L87:
        u4.c.z(r46, r28);
        goto L84
    L89:
        u4.c.n(r27, r28);
        return new S(r36);
    L91:
        int r29 = u4.c.A(r28);
        boolean r37 = false;
    L93:
        if (r28.dataPosition() >= r29) goto L98;
        int r47 = r28.readInt();
        if (((char) r47) != 1) goto L96;
        r37 = u4.c.p(r47, r28);
        goto L93
    L96:
        u4.c.z(r47, r28);
        goto L93
    L98:
        u4.c.n(r29, r28);
        return new C0371w(r37);
    L100:
        int r210 = u4.c.A(r28);
        boolean r38 = false;
    L102:
        if (r28.dataPosition() >= r210) goto L107;
        int r48 = r28.readInt();
        if (((char) r48) != 1) goto L105;
        r38 = u4.c.p(r48, r28);
        goto L102
    L105:
        u4.c.z(r48, r28);
        goto L102
    L107:
        u4.c.n(r210, r28);
        return new Q(r38);
    L109:
        int r211 = u4.c.A(r28);
        long r39 = 0;
    L111:
        if (r28.dataPosition() >= r211) goto L116;
        int r58 = r28.readInt();
        if (((char) r58) != 1) goto L114;
        r39 = u4.c.w(r58, r28);
        goto L111
    L114:
        u4.c.z(r58, r28);
        goto L111
    L116:
        u4.c.n(r211, r28);
        return new P(r39);
    L118:
        int r212 = u4.c.A(r28);
        boolean r310 = false;
    L120:
        if (r28.dataPosition() >= r212) goto L125;
        int r49 = r28.readInt();
        if (((char) r49) != 1) goto L123;
        r310 = u4.c.p(r49, r28);
        goto L120
    L123:
        u4.c.z(r49, r28);
        goto L120
    L125:
        u4.c.n(r212, r28);
        return new c0(r310);
    L133:
        String r02 = r28.readString();
        Transport[] r213 = Transport.values();     // Catch: M2.a -> L146
        int r311 = r213.length;     // Catch: M2.a -> L146
        int r410 = 0;
    L135:
        if (r410 >= r311) goto L141;
        Transport r59 = r213[r410];     // Catch: M2.a -> L146
        if (r02.equals(r59.f10476a) == true) goto L605;
        r410 = r410 + 1;     // Catch: M2.a -> L146
        goto L135
    L605:
        return r59;
    L141:
        if (r02.equals("hybrid") == false) goto L145;
        return Transport.f10474b;
    L145:
        throw new M2.a(f.s("Transport ", r02, " not supported"));     // Catch: M2.a -> L146
    L146:
        e = move-exception;
        throw new RuntimeException(e);
    L151:
        M1.A r214 = new M1.A();
        r214.f3846e = null;
        r214.f3847f = new ArrayList();
        r214.f3848l = new ArrayList();
        r214.f3842a = r28.createTypedArrayList(D.CREATOR);
        r214.f3843b = r28.createStringArrayList();
        r214.f3844c = (C0335b[]) r28.createTypedArray(C0335b.CREATOR);
        r214.f3845d = r28.readInt();
        r214.f3846e = r28.readString();
        r214.f3847f = r28.createStringArrayList();
        r214.f3848l = r28.createTypedArrayList(Bundle.CREATOR);
        r214.f3849m = r28.createTypedArrayList(w.CREATOR);
        return r214;
    L153:
        w r215 = new w();
        r215.f4007a = r28.readString();
        r215.f4008b = r28.readInt();
        return r215;
    L157:
        l.g(r28, "parcel");
        if (r28.readInt() == 0) goto L160;
        boolean r66 = true;
    L161:
        int r75 = r28.readInt();
        float r84 = r28.readFloat();
        float r93 = r28.readFloat();
        float r103 = r28.readFloat();
        float r113 = r28.readFloat();
        float r123 = r28.readFloat();
        float r132 = r28.readFloat();
        if (r28.readInt() == 0) goto L164;
        boolean r142 = true;
    L166:
        if (r28.readInt() == 0) goto L168;
        boolean r152 = true;
    L170:
        if (r28.readInt() == 0) goto L172;
        boolean r16 = true;
    L174:
        if (r28.readInt() != 0) goto L176;
        ImageHolder r03 = null;
    L178:
        return new K4.b(r66, r75, r84, r93, r103, r113, r123, r132, r142, r152, r16, r03);
    L176:
        r03 = ImageHolder.CREATOR.createFromParcel(r28);
        goto L178
    L172:
        r16 = false;
        goto L174
    L168:
        r152 = false;
        goto L170
    L164:
        r142 = false;
        goto L166
    L160:
        r66 = false;
        goto L161
    L179:
        l.g(r28, "parcel");
        if (r28.readInt() == 0) goto L182;
        boolean r67 = true;
    L183:
        int r76 = r28.readInt();
        int r85 = r28.readInt();
        float r94 = r28.readFloat();
        float r104 = r28.readFloat();
        float r114 = r28.readFloat();
        float r124 = r28.readFloat();
        if (r28.readInt() == 0) goto L186;
        boolean r04 = true;
    L188:
        return new I4.c(r67, r76, r85, r94, r104, r114, r124, r04);
    L186:
        r04 = false;
        goto L188
    L182:
        r67 = false;
        goto L183
    L189:
        int r216 = u4.c.A(r28);
        int r411 = 0;
        Parcel r510 = null;
        h r68 = null;
    L191:
        if (r28.dataPosition() >= r216) goto L205;
        int r77 = r28.readInt();
        char r86 = (char) r77;
        if (r86 != 1) goto L195;
        r411 = u4.c.u(r77, r28);
        goto L191
    L195:
        if (r86 != 2) goto L197;
        int r511 = u4.c.y(r77, r28);
        int r78 = r28.dataPosition();
        if (r511 == 0) goto L202;
        Parcel r87 = Parcel.obtain();
        r87.appendFrom(r28, r78, r511);
        r28.setDataPosition(r78 + r511);
        r510 = r87;
        goto L191
    L202:
        r510 = null;
        goto L191
    L197:
        if (r86 != 3) goto L198;
        r68 = (h) u4.c.g(r28, r77, h.CREATOR);
        goto L191
    L198:
        u4.c.z(r77, r28);
        goto L191
    L205:
        u4.c.n(r216, r28);
        return new E2.d(r411, r510, r68);
    L207:
        int r217 = u4.c.A(r28);
        String r312 = null;
        int r512 = 0;
        ArrayList r412 = null;
    L209:
        if (r28.dataPosition() >= r217) goto L220;
        int r69 = r28.readInt();
        char r79 = (char) r69;
        if (r79 != 1) goto L213;
        r512 = u4.c.u(r69, r28);
        goto L209
    L213:
        if (r79 != 2) goto L215;
        r312 = u4.c.h(r69, r28);
        goto L209
    L215:
        if (r79 != 3) goto L216;
        r412 = u4.c.l(r28, r69, g.CREATOR);
        goto L209
    L216:
        u4.c.z(r69, r28);
        goto L209
    L220:
        u4.c.n(r217, r28);
        return new E2.f(r512, r312, r412);
    L222:
        int r218 = u4.c.A(r28);
        ArrayList r313 = null;
        int r513 = 0;
        String r413 = null;
    L224:
        if (r28.dataPosition() >= r218) goto L235;
        int r610 = r28.readInt();
        char r710 = (char) r610;
        if (r710 != 1) goto L228;
        r513 = u4.c.u(r610, r28);
        goto L224
    L228:
        if (r710 != 2) goto L230;
        r313 = u4.c.l(r28, r610, E2.f.CREATOR);
        goto L224
    L230:
        if (r710 != 3) goto L231;
        r413 = u4.c.h(r610, r28);
        goto L224
    L231:
        u4.c.z(r610, r28);
        goto L224
    L235:
        u4.c.n(r218, r28);
        return new h(r513, r413, r313);
    L237:
        int r219 = u4.c.A(r28);
        String r314 = null;
        int r514 = 0;
        E2.a r414 = null;
    L239:
        if (r28.dataPosition() >= r219) goto L250;
        int r611 = r28.readInt();
        char r711 = (char) r611;
        if (r711 != 1) goto L243;
        r514 = u4.c.u(r611, r28);
        goto L239
    L243:
        if (r711 != 2) goto L245;
        r314 = u4.c.h(r611, r28);
        goto L239
    L245:
        if (r711 != 3) goto L246;
        r414 = (E2.a) u4.c.g(r28, r611, E2.a.CREATOR);
        goto L239
    L246:
        u4.c.z(r611, r28);
        goto L239
    L250:
        u4.c.n(r219, r28);
        return new g(r414, r314, r514);
    L252:
        int r220 = u4.c.A(r28);
        int r315 = 0;
        String r515 = null;
        int r415 = 0;
    L254:
        if (r28.dataPosition() >= r220) goto L265;
        int r612 = r28.readInt();
        char r712 = (char) r612;
        if (r712 != 1) goto L258;
        r315 = u4.c.u(r612, r28);
        goto L254
    L258:
        if (r712 != 2) goto L260;
        r515 = u4.c.h(r612, r28);
        goto L254
    L260:
        if (r712 != 3) goto L261;
        r415 = u4.c.u(r612, r28);
        goto L254
    L261:
        u4.c.z(r612, r28);
        goto L254
    L265:
        u4.c.n(r220, r28);
        return new D2.c(r315, r515, r415);
    L267:
        int r221 = u4.c.A(r28);
        ArrayList r316 = null;
        int r416 = 0;
    L269:
        if (r28.dataPosition() >= r221) goto L277;
        int r516 = r28.readInt();
        char r613 = (char) r516;
        if (r613 != 1) goto L273;
        r416 = u4.c.u(r516, r28);
        goto L269
    L273:
        if (r613 != 2) goto L274;
        r316 = u4.c.l(r28, r516, D2.c.CREATOR);
        goto L269
    L274:
        u4.c.z(r516, r28);
        goto L269
    L277:
        u4.c.n(r221, r28);
        return new D2.a(r416, r316);
    L279:
        int r222 = u4.c.A(r28);
        D2.a r317 = null;
        int r417 = 0;
    L281:
        if (r28.dataPosition() >= r222) goto L289;
        int r517 = r28.readInt();
        char r614 = (char) r517;
        if (r614 != 1) goto L285;
        r417 = u4.c.u(r517, r28);
        goto L281
    L285:
        if (r614 != 2) goto L286;
        r317 = (D2.a) u4.c.g(r28, r517, D2.a.CREATOR);
        goto L281
    L286:
        u4.c.z(r517, r28);
        goto L281
    L289:
        u4.c.n(r222, r28);
        return new D2.b(r417, r317);
    L291:
        l.g(r28, "parcel");
        String r418 = r28.readString();
        int r223 = r28.readInt();
        ArrayList r518 = new ArrayList(r223);
        int r615 = 0;
    L292:
        if (r615 == r223) goto L294;
        r518.add(Float.valueOf(r28.readFloat()));
        r615 = r615 + 1;
        goto L292
    L294:
        float r616 = r28.readFloat();
        int r224 = r28.readInt();
        ArrayList r713 = new ArrayList(r224);
        int r88 = 0;
    L295:
        if (r88 == r224) goto L297;
        r713.add(Float.valueOf(r28.readFloat()));
        r88 = r88 + 1;
        goto L295
    L297:
        String r89 = r28.readString();
        int r225 = r28.readInt();
        ArrayList r95 = new ArrayList(r225);
        int r105 = 0;
    L298:
        if (r105 == r225) goto L300;
        r95.add(Float.valueOf(r28.readFloat()));
        r105 = r105 + 1;
        goto L298
    L300:
        int r226 = r28.readInt();
        ArrayList r106 = new ArrayList(r226);
        int r115 = 0;
    L301:
        if (r115 == r226) goto L304;
        r106.add(Float.valueOf(r28.readFloat()));
        r115 = r115 + 1;
        goto L301
    L304:
        if (r28.readInt() == 0) goto L306;
        boolean r227 = true;
    L308:
        if (r28.readInt() == 0) goto L310;
        boolean r125 = true;
    L311:
        String r318 = r28.readString();
        if (r318 == null) goto L338;
        if (r318.equals("MAP") == false) goto L318;
        int r319 = 1;
    L316:
        int r133 = r319;
        float r143 = r28.readFloat();
        String r153 = r28.readString();
        String r162 = r28.readString();
        String r17 = r28.readString();
        int r18 = r28.readInt();
        String r19 = r28.readString();
        float r20 = r28.readFloat();
        String r21 = r28.readString();
        ArrayList<String> r228 = r28.createStringArrayList();
        ArrayList<String> r232 = r28.createStringArrayList();
        String r320 = r28.readString();
        if (r320 == null) goto L334;
        if (r320.equals("SEA") == false) goto L327;
        int r321 = 1;
    L330:
        return new C4.f(r418, r518, r616, r713, r89, r95, r106, r227, r125, r133, r143, r153, r162, r17, r18, r19, r20, r21, r228, r232, r321, r28.readString(), r28.readString());
    L327:
        if (r320.equals("GROUND") == false) goto L332;
        r321 = 2;
        goto L330
    L332:
        throw new IllegalArgumentException("No enum constant com.mapbox.maps.plugin.ModelElevationReference.".concat(r320));
    L334:
        throw new NullPointerException("Name is null");
    L318:
        if (r318.equals("VIEWPORT") == false) goto L336;
        r319 = 2;
        goto L316
    L336:
        throw new IllegalArgumentException("No enum constant com.mapbox.maps.plugin.ModelScaleMode.".concat(r318));
    L338:
        throw new NullPointerException("Name is null");
    L310:
        r125 = false;
        goto L311
    L306:
        r227 = false;
        goto L308
    L339:
        l.g(r28, "parcel");
        ImageHolder r419 = null;
        if (r28.readInt() != 0) goto L342;
        ImageHolder r322 = null;
    L343:
        ImageHolder r519 = r322;
        if (r28.readInt() != 0) goto L346;
        ImageHolder r323 = null;
    L347:
        ImageHolder r617 = r323;
        if (r28.readInt() == 0) goto L352;
        r419 = ImageHolder.CREATOR.createFromParcel(r28);
    L352:
        return new e(r519, r617, r419, r28.readString(), r28.readFloat());
    L346:
        r323 = ImageHolder.CREATOR.createFromParcel(r28);
        goto L347
    L342:
        r322 = ImageHolder.CREATOR.createFromParcel(r28);
        goto L343
    L353:
        int r229 = u4.c.A(r28);
        int r324 = 0;
        boolean r420 = false;
    L355:
        if (r28.dataPosition() >= r229) goto L363;
        int r520 = r28.readInt();
        char r618 = (char) r520;
        if (r618 != 1) goto L359;
        r324 = u4.c.u(r520, r28);
        goto L355
    L359:
        if (r618 != 2) goto L360;
        r420 = u4.c.p(r520, r28);
        goto L355
    L360:
        u4.c.z(r520, r28);
        goto L355
    L363:
        u4.c.n(r229, r28);
        return new c(r324, r420);
    L365:
        int r230 = u4.c.A(r28);
        PendingIntent r325 = null;
    L367:
        if (r28.dataPosition() >= r230) goto L372;
        int r421 = r28.readInt();
        if (((char) r421) != 1) goto L370;
        r325 = (PendingIntent) u4.c.g(r28, r421, PendingIntent.CREATOR);
        goto L367
    L370:
        u4.c.z(r421, r28);
        goto L367
    L372:
        u4.c.n(r230, r28);
        return new b(r325);
    L374:
        int r231 = u4.c.A(r28);
        boolean r326 = false;
        int r422 = 0;
    L376:
        if (r28.dataPosition() >= r231) goto L384;
        int r521 = r28.readInt();
        char r619 = (char) r521;
        if (r619 != 1) goto L380;
        r326 = u4.c.p(r521, r28);
        goto L376
    L380:
        if (r619 != 2) goto L381;
        r422 = u4.c.u(r521, r28);
        goto L376
    L381:
        u4.c.z(r521, r28);
        goto L376
    L384:
        u4.c.n(r231, r28);
        return new a(r422, r326);
    L387:
        return EnumC0352c.a(r28.readString());
    L130:
        e = move-exception;
        throw new RuntimeException(e);
    L150:
        return new D(r28);
    L156:
        return new C0335b(r28);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f507a) {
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
        return new A[r22];
    L7:
        return new C0374z[r22];
    L9:
        return new C0372x[r22];
    L11:
        return new C0373y[r22];
    L13:
        return new T[r22];
    L15:
        return new S[r22];
    L17:
        return new C0371w[r22];
    L19:
        return new Q[r22];
    L21:
        return new P[r22];
    L23:
        return new c0[r22];
    L25:
        return new EnumC0352c[r22];
    L27:
        return new Transport[r22];
    L29:
        return new D[r22];
    L31:
        return new M1.A[r22];
    L33:
        return new w[r22];
    L35:
        return new C0335b[r22];
    L37:
        return new K4.b[r22];
    L39:
        return new I4.c[r22];
    L41:
        return new E2.d[r22];
    L43:
        return new E2.f[r22];
    L45:
        return new h[r22];
    L47:
        return new g[r22];
    L49:
        return new D2.c[r22];
    L51:
        return new D2.a[r22];
    L53:
        return new D2.b[r22];
    L55:
        return new C4.f[r22];
    L57:
        return new e[r22];
    L59:
        return new c[r22];
    L61:
        return new b[r22];
    L63:
        return new a[r22];
    }
}
