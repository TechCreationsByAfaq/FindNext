package O2;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.ScreenCoordinate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class U implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4510a;

    public /* synthetic */ U(int r12) {
        this.f4510a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r23) {
        switch(this.f4510a) {
            case 0: goto L423;
            case 1: goto L408;
            case 2: goto L440;
            case 3: goto L384;
            case 4: goto L375;
            case 5: goto L444;
            case 6: goto L357;
            case 7: goto L348;
            case 8: goto L446;
            case 9: goto L333;
            case 10: goto L452;
            case 11: goto L312;
            case 12: goto L294;
            case 13: goto L276;
            case 14: goto L267;
            case 15: goto L255;
            case 16: goto L243;
            case 17: goto L222;
            case 18: goto L204;
            case 19: goto L189;
            case 20: goto L165;
            case 21: goto L150;
            case 22: goto L135;
            case 23: goto L450;
            case 24: goto L111;
            case 25: goto L102;
            case 26: goto L93;
            case 27: goto L442;
            case 28: goto L78;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r23, "parcel");
        if (r23.readInt() == 0) goto L7;
        boolean r6 = true;
    L9:
        if (r23.readInt() == 0) goto L11;
        boolean r7 = true;
    L13:
        if (r23.readInt() == 0) goto L15;
        boolean r8 = true;
    L17:
        if (r23.readInt() == 0) goto L19;
        boolean r9 = true;
    L21:
        if (r23.readInt() == 0) goto L23;
        boolean r10 = true;
    L24:
        String r32 = r23.readString();
        if (r32 == null) goto L77;
        if (r32.equals("HORIZONTAL") == false) goto L31;
        int r33 = 1;
    L29:
        int r11 = r33;
        if (r23.readInt() == 0) goto L39;
        boolean r12 = true;
    L41:
        if (r23.readInt() == 0) goto L43;
        boolean r13 = true;
    L45:
        if (r23.readInt() == 0) goto L47;
        boolean r14 = true;
    L48:
        ScreenCoordinate r15 = (ScreenCoordinate) r23.readSerializable();
        if (r23.readInt() == 0) goto L51;
        boolean r16 = true;
    L53:
        if (r23.readInt() == 0) goto L55;
        boolean r17 = true;
    L57:
        if (r23.readInt() == 0) goto L59;
        boolean r18 = true;
    L61:
        if (r23.readInt() == 0) goto L63;
        boolean r19 = true;
    L65:
        if (r23.readInt() == 0) goto L67;
        boolean r20 = true;
    L68:
        float r21 = r23.readFloat();
        if (r23.readInt() == 0) goto L71;
        boolean r02 = true;
    L73:
        return new O4.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r02);
    L71:
        r02 = false;
        goto L73
    L67:
        r20 = false;
        goto L68
    L63:
        r19 = false;
        goto L65
    L59:
        r18 = false;
        goto L61
    L55:
        r17 = false;
        goto L57
    L51:
        r16 = false;
        goto L53
    L47:
        r14 = false;
        goto L48
    L43:
        r13 = false;
        goto L45
    L39:
        r12 = false;
        goto L41
    L31:
        if (r32.equals("VERTICAL") == false) goto L34;
        r33 = 2;
        goto L29
    L34:
        if (r32.equals("HORIZONTAL_AND_VERTICAL") == false) goto L75;
        r33 = 3;
        goto L29
    L75:
        throw new IllegalArgumentException("No enum constant com.mapbox.maps.plugin.ScrollMode.".concat(r32));
    L77:
        throw new NullPointerException("Name is null");
    L23:
        r10 = false;
        goto L24
    L19:
        r9 = false;
        goto L21
    L15:
        r8 = false;
        goto L17
    L11:
        r7 = false;
        goto L13
    L7:
        r6 = false;
        goto L9
    L78:
        int r22 = u4.c.A(r23);
        String r34 = null;
    L80:
        if (r23.dataPosition() >= r22) goto L85;
        int r42 = r23.readInt();
        if (((char) r42) != 2) goto L83;
        r34 = u4.c.h(r42, r23);
        goto L80
    L83:
        u4.c.z(r42, r23);
        goto L80
    L85:
        u4.c.n(r22, r23);
        return new C0370v(r34);
    L93:
        int r24 = u4.c.A(r23);
        boolean r35 = false;
    L95:
        if (r23.dataPosition() >= r24) goto L100;
        int r43 = r23.readInt();
        if (((char) r43) != 1) goto L98;
        r35 = u4.c.p(r43, r23);
        goto L95
    L98:
        u4.c.z(r43, r23);
        goto L95
    L100:
        u4.c.n(r24, r23);
        return new b0(r35);
    L102:
        int r25 = u4.c.A(r23);
        ArrayList r36 = null;
    L104:
        if (r23.dataPosition() >= r25) goto L109;
        int r44 = r23.readInt();
        if (((char) r44) != 1) goto L107;
        r36 = u4.c.l(r23, r44, Z.CREATOR);
        goto L104
    L107:
        u4.c.z(r44, r23);
        goto L104
    L109:
        u4.c.n(r25, r23);
        return new a0(r36);
    L111:
        int r26 = u4.c.A(r23);
        byte[] r92 = null;
        byte[] r102 = null;
        byte[] r112 = null;
        long r72 = 0;
    L113:
        if (r23.dataPosition() >= r26) goto L127;
        int r37 = r23.readInt();
        char r45 = (char) r37;
        if (r45 != 1) goto L117;
        r72 = u4.c.w(r37, r23);
        goto L113
    L117:
        if (r45 != 2) goto L119;
        r92 = u4.c.e(r37, r23);
        goto L113
    L119:
        if (r45 != 3) goto L121;
        r102 = u4.c.e(r37, r23);
        goto L113
    L121:
        if (r45 != 4) goto L122;
        r112 = u4.c.e(r37, r23);
        goto L113
    L122:
        u4.c.z(r37, r23);
        goto L113
    L127:
        u4.c.n(r26, r23);
        return new Z(r72, r92, r102, r112);
    L135:
        int r27 = u4.c.A(r23);
        B r38 = null;
        Uri r46 = null;
        byte[] r52 = null;
    L137:
        if (r23.dataPosition() >= r27) goto L148;
        int r62 = r23.readInt();
        char r73 = (char) r62;
        if (r73 != 2) goto L141;
        r38 = (B) u4.c.g(r23, r62, B.CREATOR);
        goto L137
    L141:
        if (r73 != 3) goto L143;
        r46 = (Uri) u4.c.g(r23, r62, Uri.CREATOR);
        goto L137
    L143:
        if (r73 != 4) goto L144;
        r52 = u4.c.e(r62, r23);
        goto L137
    L144:
        u4.c.z(r62, r23);
        goto L137
    L148:
        u4.c.n(r27, r23);
        return new C0364o(r38, r46, r52);
    L150:
        int r28 = u4.c.A(r23);
        C0373y r39 = null;
        Uri r47 = null;
        byte[] r53 = null;
    L152:
        if (r23.dataPosition() >= r28) goto L163;
        int r63 = r23.readInt();
        char r74 = (char) r63;
        if (r74 != 2) goto L156;
        r39 = (C0373y) u4.c.g(r23, r63, C0373y.CREATOR);
        goto L152
    L156:
        if (r74 != 3) goto L158;
        r47 = (Uri) u4.c.g(r23, r63, Uri.CREATOR);
        goto L152
    L158:
        if (r74 != 4) goto L159;
        r53 = u4.c.e(r63, r23);
        goto L152
    L159:
        u4.c.z(r63, r23);
        goto L152
    L163:
        u4.c.n(r28, r23);
        return new C0363n(r39, r47, r53);
    L165:
        int r29 = u4.c.A(r23);
        String r48 = null;
        Boolean r54 = null;
        String r64 = null;
        String r75 = null;
    L167:
        if (r23.dataPosition() >= r29) goto L187;
        int r82 = r23.readInt();
        char r93 = (char) r82;
        if (r93 != 2) goto L171;
        r48 = u4.c.h(r82, r23);
        goto L167
    L171:
        if (r93 != 3) goto L172;
        int r55 = u4.c.y(r82, r23);
        if (r55 == 0) goto L180;
        u4.c.C(r23, r55, 4);
        if (r23.readInt() == 0) goto L184;
        boolean r56 = true;
    L185:
        r54 = Boolean.valueOf(r56);
        goto L167
    L184:
        r56 = false;
        goto L185
    L180:
        r54 = null;
        goto L167
    L172:
        if (r93 != 4) goto L174;
        r64 = u4.c.h(r82, r23);
        goto L167
    L174:
        if (r93 != 5) goto L175;
        r75 = u4.c.h(r82, r23);
        goto L167
    L175:
        u4.c.z(r82, r23);
        goto L167
    L187:
        u4.c.n(r29, r23);
        return new C0362m(r48, r54, r64, r75);
    L189:
        int r210 = u4.c.A(r23);
        int r310 = 0;
        String r57 = null;
        int r49 = 0;
    L191:
        if (r23.dataPosition() >= r210) goto L202;
        int r65 = r23.readInt();
        char r76 = (char) r65;
        if (r76 != 2) goto L195;
        r310 = u4.c.u(r65, r23);
        goto L191
    L195:
        if (r76 != 3) goto L197;
        r57 = u4.c.h(r65, r23);
        goto L191
    L197:
        if (r76 != 4) goto L198;
        r49 = u4.c.u(r65, r23);
        goto L191
    L198:
        u4.c.z(r65, r23);
        goto L191
    L202:
        u4.c.n(r210, r23);
        return new C0360k(r310, r57, r49);
    L204:
        int r211 = u4.c.A(r23);
        byte[] r311 = null;
        byte[] r410 = null;
        byte[] r58 = null;
        String[] r66 = null;
    L206:
        if (r23.dataPosition() >= r211) goto L220;
        int r77 = r23.readInt();
        char r83 = (char) r77;
        if (r83 != 2) goto L210;
        r311 = u4.c.e(r77, r23);
        goto L206
    L210:
        if (r83 != 3) goto L212;
        r410 = u4.c.e(r77, r23);
        goto L206
    L212:
        if (r83 != 4) goto L214;
        r58 = u4.c.e(r77, r23);
        goto L206
    L214:
        if (r83 != 5) goto L215;
        r66 = u4.c.i(r77, r23);
        goto L206
    L215:
        u4.c.z(r77, r23);
        goto L206
    L220:
        u4.c.n(r211, r23);
        return new C0359j(r311, r410, r58, r66);
    L222:
        int r212 = u4.c.A(r23);
        byte[] r59 = null;
        byte[] r67 = null;
        byte[] r78 = null;
        byte[] r84 = null;
        byte[] r94 = null;
    L224:
        if (r23.dataPosition() >= r212) goto L241;
        int r312 = r23.readInt();
        char r411 = (char) r312;
        if (r411 != 2) goto L228;
        r59 = u4.c.e(r312, r23);
        goto L224
    L228:
        if (r411 != 3) goto L230;
        r67 = u4.c.e(r312, r23);
        goto L224
    L230:
        if (r411 != 4) goto L232;
        r78 = u4.c.e(r312, r23);
        goto L224
    L232:
        if (r411 != 5) goto L234;
        r84 = u4.c.e(r312, r23);
        goto L224
    L234:
        if (r411 != 6) goto L235;
        r94 = u4.c.e(r312, r23);
        goto L224
    L235:
        u4.c.z(r312, r23);
        goto L224
    L241:
        u4.c.n(r212, r23);
        return new C0358i(r59, r67, r78, r84, r94);
    L243:
        int r213 = u4.c.A(r23);
        byte[] r313 = null;
        boolean r412 = false;
    L245:
        if (r23.dataPosition() >= r213) goto L253;
        int r510 = r23.readInt();
        char r68 = (char) r510;
        if (r68 != 1) goto L249;
        r412 = u4.c.p(r510, r23);
        goto L245
    L249:
        if (r68 != 2) goto L250;
        r313 = u4.c.e(r510, r23);
        goto L245
    L250:
        u4.c.z(r510, r23);
        goto L245
    L253:
        u4.c.n(r213, r23);
        return new Y(r412, r313);
    L255:
        int r214 = u4.c.A(r23);
        byte[] r314 = null;
        byte[] r413 = null;
    L257:
        if (r23.dataPosition() >= r214) goto L265;
        int r511 = r23.readInt();
        char r69 = (char) r511;
        if (r69 != 1) goto L261;
        r314 = u4.c.e(r511, r23);
        goto L257
    L261:
        if (r69 != 2) goto L262;
        r413 = u4.c.e(r511, r23);
        goto L257
    L262:
        u4.c.z(r511, r23);
        goto L257
    L265:
        u4.c.n(r214, r23);
        return new X(r314, r413);
    L267:
        int r215 = u4.c.A(r23);
        boolean r315 = false;
    L269:
        if (r23.dataPosition() >= r215) goto L274;
        int r414 = r23.readInt();
        if (((char) r414) != 1) goto L272;
        r315 = u4.c.p(r414, r23);
        goto L269
    L272:
        u4.c.z(r414, r23);
        goto L269
    L274:
        u4.c.n(r215, r23);
        return new C0357h(r315);
    L276:
        int r216 = u4.c.A(r23);
        C0370v r512 = null;
        a0 r610 = null;
        M r79 = null;
        c0 r85 = null;
        P r95 = null;
        Q r103 = null;
        b0 r113 = null;
        S r122 = null;
        C0371w r132 = null;
        T r142 = null;
    L278:
        if (r23.dataPosition() >= r216) goto L292;
        int r316 = r23.readInt();
        switch(((char) r316)) {
            case 2: goto L291;
            case 3: goto L290;
            case 4: goto L289;
            case 5: goto L288;
            case 6: goto L287;
            case 7: goto L286;
            case 8: goto L285;
            case 9: goto L284;
            case 10: goto L283;
            case 11: goto L282;
            default: goto L281;
        };
    L282:
        r142 = (T) u4.c.g(r23, r316, T.CREATOR);
        goto L278
    L283:
        r132 = (C0371w) u4.c.g(r23, r316, C0371w.CREATOR);
        goto L278
    L284:
        r122 = (S) u4.c.g(r23, r316, S.CREATOR);
        goto L278
    L285:
        r113 = (b0) u4.c.g(r23, r316, b0.CREATOR);
        goto L278
    L286:
        r103 = (Q) u4.c.g(r23, r316, Q.CREATOR);
        goto L278
    L287:
        r95 = (P) u4.c.g(r23, r316, P.CREATOR);
        goto L278
    L288:
        r85 = (c0) u4.c.g(r23, r316, c0.CREATOR);
        goto L278
    L289:
        r79 = (M) u4.c.g(r23, r316, M.CREATOR);
        goto L278
    L290:
        r610 = (a0) u4.c.g(r23, r316, a0.CREATOR);
        goto L278
    L291:
        r512 = (C0370v) u4.c.g(r23, r316, C0370v.CREATOR);
        goto L278
    L281:
        u4.c.z(r316, r23);
        goto L278
    L292:
        u4.c.n(r216, r23);
        return new C0355f(r512, r610, r79, r85, r95, r103, r113, r122, r132, r142);
    L294:
        int r217 = u4.c.A(r23);
        N r317 = null;
        X r415 = null;
        C0357h r513 = null;
        Y r611 = null;
    L296:
        if (r23.dataPosition() >= r217) goto L310;
        int r710 = r23.readInt();
        char r86 = (char) r710;
        if (r86 != 1) goto L300;
        r317 = (N) u4.c.g(r23, r710, N.CREATOR);
        goto L296
    L300:
        if (r86 != 2) goto L302;
        r415 = (X) u4.c.g(r23, r710, X.CREATOR);
        goto L296
    L302:
        if (r86 != 3) goto L304;
        r513 = (C0357h) u4.c.g(r23, r710, C0357h.CREATOR);
        goto L296
    L304:
        if (r86 != 4) goto L305;
        r611 = (Y) u4.c.g(r23, r710, Y.CREATOR);
        goto L296
    L305:
        u4.c.z(r710, r23);
        goto L296
    L310:
        u4.c.n(r217, r23);
        return new C0356g(r317, r415, r513, r611);
    L312:
        int r218 = u4.c.A(r23);
        int r318 = 0;
        short r416 = 0;
        short r514 = 0;
    L314:
        if (r23.dataPosition() >= r218) goto L325;
        int r612 = r23.readInt();
        char r711 = (char) r612;
        if (r711 != 1) goto L318;
        r318 = u4.c.u(r612, r23);
        goto L314
    L318:
        if (r711 != 2) goto L320;
        u4.c.B(r23, r612, 4);
        r416 = (short) r23.readInt();
        goto L314
    L320:
        if (r711 != 3) goto L321;
        u4.c.B(r23, r612, 4);
        r514 = (short) r23.readInt();
        goto L314
    L321:
        u4.c.z(r612, r23);
        goto L314
    L325:
        u4.c.n(r218, r23);
        return new O(r318, r416, r514);
    L333:
        int r219 = u4.c.A(r23);
        ArrayList r319 = null;
    L335:
        if (r23.dataPosition() >= r219) goto L340;
        int r417 = r23.readInt();
        if (((char) r417) != 1) goto L338;
        r319 = u4.c.l(r23, r417, O.CREATOR);
        goto L335
    L338:
        u4.c.z(r417, r23);
        goto L335
    L340:
        u4.c.n(r219, r23);
        return new N(r319);
    L348:
        int r220 = u4.c.A(r23);
        boolean r320 = false;
    L350:
        if (r23.dataPosition() >= r220) goto L355;
        int r418 = r23.readInt();
        if (((char) r418) != 1) goto L353;
        r320 = u4.c.p(r418, r23);
        goto L350
    L353:
        u4.c.z(r418, r23);
        goto L350
    L355:
        u4.c.n(r220, r23);
        return new M(r320);
    L357:
        int r221 = u4.c.A(r23);
        String r321 = null;
        String r419 = null;
    L359:
        if (r23.dataPosition() >= r221) goto L367;
        int r515 = r23.readInt();
        char r613 = (char) r515;
        if (r613 != 2) goto L363;
        r321 = u4.c.h(r515, r23);
        goto L359
    L363:
        if (r613 != 3) goto L364;
        r419 = u4.c.h(r515, r23);
        goto L359
    L364:
        u4.c.z(r515, r23);
        goto L359
    L367:
        u4.c.n(r221, r23);
        return new L(r321, r419);
    L375:
        String r03 = r23.readString();
        if (r03 != null) goto L448;
        r03 = "";
    L448:
        return I.a(r03);
    L378:
        e = move-exception;
        throw new RuntimeException(e);
    L384:
        int r222 = u4.c.A(r23);
        byte[] r322 = null;
        String r420 = null;
        String r516 = null;
        String r614 = null;
    L386:
        if (r23.dataPosition() >= r222) goto L400;
        int r712 = r23.readInt();
        char r87 = (char) r712;
        if (r87 != 2) goto L390;
        r322 = u4.c.e(r712, r23);
        goto L386
    L390:
        if (r87 != 3) goto L392;
        r420 = u4.c.h(r712, r23);
        goto L386
    L392:
        if (r87 != 4) goto L394;
        r516 = u4.c.h(r712, r23);
        goto L386
    L394:
        if (r87 != 5) goto L395;
        r614 = u4.c.h(r712, r23);
        goto L386
    L395:
        u4.c.z(r712, r23);
        goto L386
    L400:
        u4.c.n(r222, r23);
        return new F(r322, r420, r516, r614);
    L408:
        int r223 = u4.c.A(r23);
        String r323 = null;
        String r421 = null;
        String r517 = null;
    L410:
        if (r23.dataPosition() >= r223) goto L421;
        int r615 = r23.readInt();
        char r713 = (char) r615;
        if (r713 != 2) goto L414;
        r323 = u4.c.h(r615, r23);
        goto L410
    L414:
        if (r713 != 3) goto L416;
        r421 = u4.c.h(r615, r23);
        goto L410
    L416:
        if (r713 != 4) goto L417;
        r517 = u4.c.h(r615, r23);
        goto L410
    L417:
        u4.c.z(r615, r23);
        goto L410
    L421:
        u4.c.n(r223, r23);
        return new C(r323, r421, r517);
    L423:
        int r224 = u4.c.A(r23);
        byte[] r518 = null;
        Double r616 = null;
        String r714 = null;
        ArrayList r88 = null;
        Integer r96 = null;
        L r104 = null;
        String r114 = null;
        C0355f r123 = null;
        Long r133 = null;
    L425:
        if (r23.dataPosition() >= r224) goto L438;
        int r324 = r23.readInt();
        switch(((char) r324)) {
            case 2: goto L437;
            case 3: goto L436;
            case 4: goto L435;
            case 5: goto L434;
            case 6: goto L433;
            case 7: goto L432;
            case 8: goto L431;
            case 9: goto L430;
            case 10: goto L429;
            default: goto L428;
        };
    L429:
        r133 = u4.c.x(r324, r23);
        goto L425
    L430:
        r123 = (C0355f) u4.c.g(r23, r324, C0355f.CREATOR);
        goto L425
    L431:
        r114 = u4.c.h(r324, r23);
        goto L425
    L432:
        r104 = (L) u4.c.g(r23, r324, L.CREATOR);
        goto L425
    L433:
        r96 = u4.c.v(r324, r23);
        goto L425
    L434:
        r88 = u4.c.l(r23, r324, C0374z.CREATOR);
        goto L425
    L435:
        r714 = u4.c.h(r324, r23);
        goto L425
    L436:
        r616 = u4.c.r(r324, r23);
        goto L425
    L437:
        r518 = u4.c.e(r324, r23);
        goto L425
    L428:
        u4.c.z(r324, r23);
        goto L425
    L438:
        u4.c.n(r224, r23);
        return new B(r518, r616, r714, r88, r96, r104, r114, r123, r133);
    L442:
        return EnumC0369u.a(r23.readInt());
    L90:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L450:
        return r.a(r23.readInt());
    L132:
        e = move-exception;
        throw new RuntimeException(e);
    L452:
        return EnumC0354e.a(r23.readString());
    L330:
        e = move-exception;
        throw new RuntimeException(e);
    L446:
        return W.a(r23.readString());
    L345:
        e = move-exception;
        throw new RuntimeException(e);
    L444:
        return J.a(r23.readString());
    L372:
        e = move-exception;
        throw new RuntimeException(e);
    L440:
        return E.a(r23.readString());
    L405:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f4510a) {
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
        return new O4.b[r22];
    L7:
        return new C0370v[r22];
    L9:
        return new EnumC0369u[r22];
    L11:
        return new b0[r22];
    L13:
        return new a0[r22];
    L15:
        return new Z[r22];
    L17:
        return new r[r22];
    L19:
        return new C0364o[r22];
    L21:
        return new C0363n[r22];
    L23:
        return new C0362m[r22];
    L25:
        return new C0360k[r22];
    L27:
        return new C0359j[r22];
    L29:
        return new C0358i[r22];
    L31:
        return new Y[r22];
    L33:
        return new X[r22];
    L35:
        return new C0357h[r22];
    L37:
        return new C0355f[r22];
    L39:
        return new C0356g[r22];
    L41:
        return new O[r22];
    L43:
        return new EnumC0354e[r22];
    L45:
        return new N[r22];
    L47:
        return new W[r22];
    L49:
        return new M[r22];
    L51:
        return new L[r22];
    L53:
        return new J[r22];
    L55:
        return new I[r22];
    L57:
        return new F[r22];
    L59:
        return new E[r22];
    L61:
        return new C[r22];
    L63:
        return new B[r22];
    }
}
