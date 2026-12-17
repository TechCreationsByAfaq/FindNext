package P2;

import Q2.A;
import Q2.C0447b;
import Q2.C0448c;
import Q2.C0449d;
import Q2.C0450e;
import Q2.C0451f;
import Q2.C0452g;
import Q2.C0453h;
import Q2.C0455j;
import Q2.m;
import Q2.n;
import Q2.s;
import Q2.t;
import Q2.u;
import Q2.v;
import Q2.w;
import Q2.y;
import Q2.z;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0872g;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzek;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5589a;

    public /* synthetic */ i(int r12) {
        this.f5589a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r42) {
        switch(this.f5589a) {
            case 0: goto L458;
            case 1: goto L437;
            case 2: goto L419;
            case 3: goto L460;
            case 4: goto L395;
            case 5: goto L380;
            case 6: goto L365;
            case 7: goto L350;
            case 8: goto L332;
            case 9: goto L318;
            case 10: goto L306;
            case 11: goto L283;
            case 12: goto L274;
            case 13: goto L259;
            case 14: goto L247;
            case 15: goto L233;
            case 16: goto L215;
            case 17: goto L203;
            case 18: goto L185;
            case 19: goto L168;
            case 20: goto L136;
            case 21: goto L124;
            case 22: goto L109;
            case 23: goto L91;
            case 24: goto L79;
            case 25: goto L63;
            case 26: goto L51;
            case 27: goto L31;
            case 28: goto L19;
            default: goto L4;
        };
    L4:
        int r22 = u4.c.A(r42);
        ArrayList r32 = null;
        int r52 = 0;
        String r43 = null;
    L6:
        if (r42.dataPosition() >= r22) goto L17;
        int r6 = r42.readInt();
        char r7 = (char) r6;
        if (r7 != 1) goto L10;
        r32 = u4.c.l(r42, r6, zzek.CREATOR);
        goto L6
    L10:
        if (r7 != 2) goto L12;
        r52 = u4.c.u(r6, r42);
        goto L6
    L12:
        if (r7 != 4) goto L13;
        r43 = u4.c.h(r6, r42);
        goto L6
    L13:
        u4.c.z(r6, r42);
        goto L6
    L17:
        u4.c.n(r22, r42);
        return new m(r52, r43, r32);
    L19:
        int r23 = u4.c.A(r42);
        boolean r33 = false;
        long r44 = 0;
    L21:
        if (r42.dataPosition() >= r23) goto L29;
        int r62 = r42.readInt();
        char r72 = (char) r62;
        if (r72 != 2) goto L25;
        r44 = u4.c.w(r62, r42);
        goto L21
    L25:
        if (r72 != 6) goto L26;
        r33 = u4.c.p(r62, r42);
        goto L21
    L26:
        u4.c.z(r62, r42);
        goto L21
    L29:
        u4.c.n(r23, r42);
        return new C0455j(r44, r33);
    L31:
        int r24 = u4.c.A(r42);
        float r10 = 0.0f;
        float r11 = 0.0f;
        float r15 = 0.0f;
        float r16 = 0.0f;
        byte r14 = 0;
        long r12 = 0;
    L32:
        float[] r9 = null;
    L34:
        if (r42.dataPosition() >= r24) goto L49;
        int r34 = r42.readInt();
        char r45 = (char) r34;
        if (r45 != 1) goto L37;
        int r35 = u4.c.y(r34, r42);
        int r46 = r42.dataPosition();
        if (r35 == 0) goto L32;
        float[] r53 = r42.createFloatArray();
        r42.setDataPosition(r46 + r35);
        r9 = r53;
        goto L34
    L37:
        switch(r45) {
            case 4: goto L44;
            case 5: goto L43;
            case 6: goto L42;
            case 7: goto L41;
            case 8: goto L40;
            case 9: goto L39;
            default: goto L38;
        };
    L39:
        r16 = u4.c.s(r34, r42);
        goto L34
    L40:
        r15 = u4.c.s(r34, r42);
        goto L34
    L41:
        u4.c.B(r42, r34, 4);
        r14 = (byte) r42.readInt();
        goto L34
    L42:
        r12 = u4.c.w(r34, r42);
        goto L34
    L43:
        r11 = u4.c.s(r34, r42);
        goto L34
    L44:
        r10 = u4.c.s(r34, r42);
        goto L34
    L38:
        u4.c.z(r34, r42);
        goto L34
    L49:
        u4.c.n(r24, r42);
        return new C0453h(r9, r10, r11, r12, r14, r15, r16);
    L51:
        int r25 = u4.c.A(r42);
        int r36 = 0;
        int r47 = 0;
    L53:
        if (r42.dataPosition() >= r25) goto L61;
        int r54 = r42.readInt();
        char r63 = (char) r54;
        if (r63 != 1) goto L57;
        r36 = u4.c.u(r54, r42);
        goto L53
    L57:
        if (r63 != 2) goto L58;
        r47 = u4.c.u(r54, r42);
        goto L53
    L58:
        u4.c.z(r54, r42);
        goto L53
    L61:
        u4.c.n(r25, r42);
        return new C0452g(r36, r47);
    L63:
        int r26 = u4.c.A(r42);
        WorkSource r18 = new WorkSource();
        zze r19 = null;
        int r122 = 0;
        boolean r162 = false;
        int r17 = 0;
        long r102 = Long.MAX_VALUE;
        long r142 = Long.MAX_VALUE;
        int r13 = 102;
    L65:
        if (r42.dataPosition() >= r26) goto L77;
        int r37 = r42.readInt();
        switch(((char) r37)) {
            case 1: goto L76;
            case 2: goto L75;
            case 3: goto L74;
            case 4: goto L73;
            case 5: goto L72;
            case 6: goto L71;
            case 7: goto L70;
            case 8: goto L68;
            case 9: goto L69;
            default: goto L68;
        };
    L69:
        r19 = (zze) u4.c.g(r42, r37, zze.CREATOR);
        goto L65
    L70:
        r17 = u4.c.u(r37, r42);
        goto L65
    L71:
        r18 = (WorkSource) u4.c.g(r42, r37, WorkSource.CREATOR);
        goto L65
    L72:
        r162 = u4.c.p(r37, r42);
        goto L65
    L73:
        r142 = u4.c.w(r37, r42);
        goto L65
    L74:
        r13 = u4.c.u(r37, r42);
        goto L65
    L75:
        r122 = u4.c.u(r37, r42);
        goto L65
    L76:
        r102 = u4.c.w(r37, r42);
        goto L65
    L68:
        u4.c.z(r37, r42);
        goto L65
    L77:
        u4.c.n(r26, r42);
        return new C0451f(r102, r122, r13, r142, r162, r17, r18, r19);
    L79:
        int r27 = u4.c.A(r42);
        ArrayList r38 = null;
        Bundle r48 = null;
    L81:
        if (r42.dataPosition() >= r27) goto L89;
        int r55 = r42.readInt();
        char r64 = (char) r55;
        if (r64 != 1) goto L85;
        r38 = u4.c.l(r42, r55, C0448c.CREATOR);
        goto L81
    L85:
        if (r64 != 2) goto L86;
        r48 = u4.c.d(r55, r42);
        goto L81
    L86:
        u4.c.z(r55, r42);
        goto L81
    L89:
        u4.c.n(r27, r42);
        return new C0450e(r38, r48);
    L91:
        int r28 = u4.c.A(r42);
        ArrayList r39 = null;
        String r49 = null;
        ArrayList r56 = null;
        String r65 = null;
    L93:
        if (r42.dataPosition() >= r28) goto L107;
        int r73 = r42.readInt();
        char r8 = (char) r73;
        if (r8 != 1) goto L97;
        r39 = u4.c.l(r42, r73, C0447b.CREATOR);
        goto L93
    L97:
        if (r8 != 2) goto L99;
        r49 = u4.c.h(r73, r42);
        goto L93
    L99:
        if (r8 != 3) goto L101;
        r56 = u4.c.l(r42, r73, C0872g.CREATOR);
        goto L93
    L101:
        if (r8 != 4) goto L102;
        r65 = u4.c.h(r73, r42);
        goto L93
    L102:
        u4.c.z(r73, r42);
        goto L93
    L107:
        u4.c.n(r28, r42);
        return new C0449d(r39, r49, r56, r65);
    L109:
        int r29 = u4.c.A(r42);
        long r310 = 0;
        int r57 = 0;
        int r66 = 0;
    L111:
        if (r42.dataPosition() >= r29) goto L122;
        int r74 = r42.readInt();
        char r82 = (char) r74;
        if (r82 != 1) goto L115;
        r57 = u4.c.u(r74, r42);
        goto L111
    L115:
        if (r82 != 2) goto L117;
        r66 = u4.c.u(r74, r42);
        goto L111
    L117:
        if (r82 != 3) goto L118;
        r310 = u4.c.w(r74, r42);
        goto L111
    L118:
        u4.c.z(r74, r42);
        goto L111
    L122:
        u4.c.n(r29, r42);
        return new C0448c(r57, r310, r66);
    L124:
        int r210 = u4.c.A(r42);
        int r311 = 0;
        int r410 = 0;
    L126:
        if (r42.dataPosition() >= r210) goto L134;
        int r58 = r42.readInt();
        char r67 = (char) r58;
        if (r67 != 1) goto L130;
        r311 = u4.c.u(r58, r42);
        goto L126
    L130:
        if (r67 != 2) goto L131;
        r410 = u4.c.u(r58, r42);
        goto L126
    L131:
        u4.c.z(r58, r42);
        goto L126
    L134:
        u4.c.n(r210, r42);
        return new C0447b(r311, r410);
    L136:
        int r211 = u4.c.A(r42);
        ArrayList r312 = null;
        boolean r411 = false;
        Bundle r75 = null;
        int r123 = 0;
        long r83 = 0;
        long r103 = 0;
    L138:
        if (r42.dataPosition() >= r211) goto L155;
        int r132 = r42.readInt();
        char r152 = (char) r132;
        if (r152 != 1) goto L142;
        r312 = u4.c.l(r42, r132, C0452g.CREATOR);
        goto L138
    L142:
        if (r152 != 2) goto L144;
        r83 = u4.c.w(r132, r42);
        goto L138
    L144:
        if (r152 != 3) goto L146;
        r103 = u4.c.w(r132, r42);
        goto L138
    L146:
        if (r152 != 4) goto L148;
        r123 = u4.c.u(r132, r42);
        goto L138
    L148:
        if (r152 != 5) goto L149;
        r75 = u4.c.d(r132, r42);
        goto L138
    L149:
        u4.c.z(r132, r42);
        goto L138
    L155:
        u4.c.n(r211, r42);
        ActivityRecognitionResult r02 = new ActivityRecognitionResult();
        if (r312 != null) goto L158;
    L160:
        boolean r212 = false;
    L161:
        I.a("Must have at least 1 detected activity", r212);
        if (r83 > 0) goto L164;
    L166:
        I.a("Must set times", r411);
        r02.f10491a = r312;
        r02.f10492b = r83;
        r02.f10493c = r103;
        r02.f10494d = r123;
        r02.f10495e = r75;
        return r02;
    L164:
        if (r103 <= 0) goto L166;
        r411 = true;
        goto L166
    L158:
        if (r312.isEmpty() == true) goto L160;
        r212 = true;
        goto L161
    L168:
        int r213 = u4.c.A(r42);
        WorkSource r112 = null;
        String r124 = null;
        int[] r133 = null;
        String r153 = null;
        String r182 = null;
        long r84 = 0;
        long r163 = 0;
        boolean r104 = false;
        boolean r143 = false;
    L170:
        if (r42.dataPosition() >= r213) goto L183;
        int r313 = r42.readInt();
        switch(((char) r313)) {
            case 1: goto L182;
            case 2: goto L181;
            case 3: goto L180;
            case 4: goto L179;
            case 5: goto L178;
            case 6: goto L177;
            case 7: goto L176;
            case 8: goto L175;
            case 9: goto L174;
            default: goto L173;
        };
    L174:
        r182 = u4.c.h(r313, r42);
        goto L170
    L175:
        r163 = u4.c.w(r313, r42);
        goto L170
    L176:
        r153 = u4.c.h(r313, r42);
        goto L170
    L177:
        r143 = u4.c.p(r313, r42);
        goto L170
    L178:
        r133 = u4.c.f(r313, r42);
        goto L170
    L179:
        r124 = u4.c.h(r313, r42);
        goto L170
    L180:
        r112 = (WorkSource) u4.c.g(r42, r313, WorkSource.CREATOR);
        goto L170
    L181:
        r104 = u4.c.p(r313, r42);
        goto L170
    L182:
        r84 = u4.c.w(r313, r42);
        goto L170
    L173:
        u4.c.z(r313, r42);
        goto L170
    L183:
        u4.c.n(r213, r42);
        return new A(r84, r104, r112, r124, r133, r143, r153, r163, r182);
    L185:
        int r214 = u4.c.A(r42);
        int r314 = 0;
        int r412 = 0;
        int r59 = 0;
        int r68 = 0;
    L187:
        if (r42.dataPosition() >= r214) goto L201;
        int r76 = r42.readInt();
        char r85 = (char) r76;
        if (r85 != 1) goto L191;
        r314 = u4.c.u(r76, r42);
        goto L187
    L191:
        if (r85 != 2) goto L193;
        r412 = u4.c.u(r76, r42);
        goto L187
    L193:
        if (r85 != 3) goto L195;
        r59 = u4.c.u(r76, r42);
        goto L187
    L195:
        if (r85 != 4) goto L196;
        r68 = u4.c.u(r76, r42);
        goto L187
    L196:
        u4.c.z(r76, r42);
        goto L187
    L201:
        u4.c.n(r214, r42);
        return new z(r314, r412, r59, r68);
    L203:
        int r215 = u4.c.A(r42);
        int r315 = 0;
        ArrayList r413 = null;
    L205:
        if (r42.dataPosition() >= r215) goto L213;
        int r510 = r42.readInt();
        char r69 = (char) r510;
        if (r69 != 1) goto L209;
        r413 = u4.c.l(r42, r510, z.CREATOR);
        goto L205
    L209:
        if (r69 != 2) goto L210;
        r315 = u4.c.u(r510, r42);
        goto L205
    L210:
        u4.c.z(r510, r42);
        goto L205
    L213:
        u4.c.n(r215, r42);
        return new v(r315, r413);
    L215:
        int r216 = u4.c.A(r42);
        long r92 = -1;
        long r113 = -1;
        int r77 = 1;
        int r86 = 1;
    L217:
        if (r42.dataPosition() >= r216) goto L231;
        int r316 = r42.readInt();
        char r414 = (char) r316;
        if (r414 != 1) goto L221;
        r77 = u4.c.u(r316, r42);
        goto L217
    L221:
        if (r414 != 2) goto L223;
        r86 = u4.c.u(r316, r42);
        goto L217
    L223:
        if (r414 != 3) goto L225;
        r92 = u4.c.w(r316, r42);
        goto L217
    L225:
        if (r414 != 4) goto L226;
        r113 = u4.c.w(r316, r42);
        goto L217
    L226:
        u4.c.z(r316, r42);
        goto L217
    L231:
        u4.c.n(r216, r42);
        return new y(r77, r86, r92, r113);
    L233:
        int r217 = u4.c.A(r42);
        boolean r511 = false;
        boolean r610 = false;
        boolean r78 = false;
        boolean r87 = false;
        boolean r93 = false;
        boolean r105 = false;
    L235:
        if (r42.dataPosition() >= r217) goto L245;
        int r317 = r42.readInt();
        switch(((char) r317)) {
            case 1: goto L244;
            case 2: goto L243;
            case 3: goto L242;
            case 4: goto L241;
            case 5: goto L240;
            case 6: goto L239;
            default: goto L238;
        };
    L239:
        r105 = u4.c.p(r317, r42);
        goto L235
    L240:
        r93 = u4.c.p(r317, r42);
        goto L235
    L241:
        r87 = u4.c.p(r317, r42);
        goto L235
    L242:
        r78 = u4.c.p(r317, r42);
        goto L235
    L243:
        r610 = u4.c.p(r317, r42);
        goto L235
    L244:
        r511 = u4.c.p(r317, r42);
        goto L235
    L238:
        u4.c.z(r317, r42);
        goto L235
    L245:
        u4.c.n(r217, r42);
        return new u(r511, r610, r78, r87, r93, r105);
    L247:
        int r218 = u4.c.A(r42);
        Status r318 = null;
        u r415 = null;
    L249:
        if (r42.dataPosition() >= r218) goto L257;
        int r512 = r42.readInt();
        char r611 = (char) r512;
        if (r611 != 1) goto L253;
        r318 = (Status) u4.c.g(r42, r512, Status.CREATOR);
        goto L249
    L253:
        if (r611 != 2) goto L254;
        r415 = (u) u4.c.g(r42, r512, u.CREATOR);
        goto L249
    L254:
        u4.c.z(r512, r42);
        goto L249
    L257:
        u4.c.n(r218, r42);
        return new t(r318, r415);
    L259:
        int r219 = u4.c.A(r42);
        boolean r319 = false;
        ArrayList r513 = null;
        boolean r416 = false;
    L261:
        if (r42.dataPosition() >= r219) goto L272;
        int r612 = r42.readInt();
        char r79 = (char) r612;
        if (r79 != 1) goto L265;
        r513 = u4.c.l(r42, r612, LocationRequest.CREATOR);
        goto L261
    L265:
        if (r79 != 2) goto L267;
        r319 = u4.c.p(r612, r42);
        goto L261
    L267:
        if (r79 != 3) goto L268;
        r416 = u4.c.p(r612, r42);
        goto L261
    L268:
        u4.c.z(r612, r42);
        goto L261
    L272:
        u4.c.n(r219, r42);
        return new s(r513, r319, r416);
    L274:
        int r220 = u4.c.A(r42);
        List r320 = LocationResult.f10515b;
    L276:
        if (r42.dataPosition() >= r220) goto L281;
        int r417 = r42.readInt();
        if (((char) r417) != 1) goto L279;
        r320 = u4.c.l(r42, r417, Location.CREATOR);
        goto L276
    L279:
        u4.c.z(r417, r42);
        goto L276
    L281:
        u4.c.n(r220, r42);
        return new LocationResult(r320);
    L283:
        int r221 = u4.c.A(r42);
        WorkSource r392 = new WorkSource();
        zze r40 = null;
        boolean r332 = false;
        int r362 = 0;
        int r372 = 0;
        boolean r382 = false;
        long r342 = -1;
        float r322 = 0.0f;
        int r31 = Integer.MAX_VALUE;
        long r272 = Long.MAX_VALUE;
        long r292 = Long.MAX_VALUE;
        long r252 = 0;
        long r232 = 600000;
        long r21 = 3600000;
        int r20 = 102;
    L285:
        if (r42.dataPosition() >= r221) goto L304;
        int r321 = r42.readInt();
        switch(((char) r321)) {
            case 1: goto L303;
            case 2: goto L302;
            case 3: goto L301;
            case 4: goto L288;
            case 5: goto L300;
            case 6: goto L299;
            case 7: goto L298;
            case 8: goto L297;
            case 9: goto L296;
            case 10: goto L295;
            case 11: goto L294;
            case 12: goto L293;
            case 13: goto L292;
            case 14: goto L288;
            case 15: goto L291;
            case 16: goto L290;
            case 17: goto L289;
            default: goto L288;
        };
    L289:
        r40 = (zze) u4.c.g(r42, r321, zze.CREATOR);
        goto L285
    L290:
        r392 = (WorkSource) u4.c.g(r42, r321, WorkSource.CREATOR);
        goto L285
    L291:
        r382 = u4.c.p(r321, r42);
        goto L285
    L292:
        r372 = u4.c.u(r321, r42);
        goto L285
    L293:
        r362 = u4.c.u(r321, r42);
        goto L285
    L294:
        r342 = u4.c.w(r321, r42);
        goto L285
    L295:
        r292 = u4.c.w(r321, r42);
        goto L285
    L296:
        r332 = u4.c.p(r321, r42);
        goto L285
    L297:
        r252 = u4.c.w(r321, r42);
        goto L285
    L298:
        r322 = u4.c.s(r321, r42);
        goto L285
    L299:
        r31 = u4.c.u(r321, r42);
        goto L285
    L300:
        r272 = u4.c.w(r321, r42);
        goto L285
    L301:
        r232 = u4.c.w(r321, r42);
        goto L285
    L302:
        r21 = u4.c.w(r321, r42);
        goto L285
    L303:
        r20 = u4.c.u(r321, r42);
        goto L285
    L288:
        u4.c.z(r321, r42);
        goto L285
    L304:
        u4.c.n(r221, r42);
        return new LocationRequest(r20, r21, r232, r252, r272, r292, r31, r322, r332, r342, r362, r372, r382, r392, r40);
    L306:
        int r222 = u4.c.A(r42);
        zze r323 = null;
        boolean r418 = false;
    L308:
        if (r42.dataPosition() >= r222) goto L316;
        int r514 = r42.readInt();
        char r613 = (char) r514;
        if (r613 != 1) goto L312;
        r418 = u4.c.p(r514, r42);
        goto L308
    L312:
        if (r613 != 2) goto L313;
        r323 = (zze) u4.c.g(r42, r514, zze.CREATOR);
        goto L308
    L313:
        u4.c.z(r514, r42);
        goto L308
    L316:
        u4.c.n(r222, r42);
        return new w(r418, r323);
    L318:
        int r223 = u4.c.A(r42);
        y[] r144 = null;
        long r125 = 0;
        int r106 = 1;
        int r114 = 1;
        int r94 = 1000;
    L320:
        if (r42.dataPosition() >= r223) goto L330;
        int r324 = r42.readInt();
        switch(((char) r324)) {
            case 1: goto L329;
            case 2: goto L328;
            case 3: goto L327;
            case 4: goto L326;
            case 5: goto L325;
            case 6: goto L324;
            default: goto L323;
        };
    L324:
        u4.c.p(r324, r42);
        goto L320
    L325:
        r144 = (y[]) u4.c.k(r42, r324, y.CREATOR);
        goto L320
    L326:
        r94 = u4.c.u(r324, r42);
        goto L320
    L327:
        r125 = u4.c.w(r324, r42);
        goto L320
    L328:
        r114 = u4.c.u(r324, r42);
        goto L320
    L329:
        r106 = u4.c.u(r324, r42);
        goto L320
    L323:
        u4.c.z(r324, r42);
        goto L320
    L330:
        u4.c.n(r223, r42);
        return new LocationAvailability(r94, r106, r114, r125, r144);
    L332:
        int r224 = u4.c.A(r42);
        zze r126 = null;
        int r107 = 0;
        boolean r115 = false;
        long r88 = Long.MAX_VALUE;
    L334:
        if (r42.dataPosition() >= r224) goto L348;
        int r325 = r42.readInt();
        char r419 = (char) r325;
        if (r419 != 1) goto L338;
        r88 = u4.c.w(r325, r42);
        goto L334
    L338:
        if (r419 != 2) goto L340;
        r107 = u4.c.u(r325, r42);
        goto L334
    L340:
        if (r419 != 3) goto L342;
        r115 = u4.c.p(r325, r42);
        goto L334
    L342:
        if (r419 != 5) goto L343;
        r126 = (zze) u4.c.g(r42, r325, zze.CREATOR);
        goto L334
    L343:
        u4.c.z(r325, r42);
        goto L334
    L348:
        u4.c.n(r224, r42);
        return new n(r88, r107, r115, r126);
    L350:
        int r225 = u4.c.A(r42);
        Integer r515 = null;
        Double r614 = null;
        Uri r710 = null;
        byte[] r89 = null;
        ArrayList r95 = null;
        c r108 = null;
        String r116 = null;
    L352:
        if (r42.dataPosition() >= r225) goto L363;
        int r326 = r42.readInt();
        switch(((char) r326)) {
            case 2: goto L362;
            case 3: goto L361;
            case 4: goto L360;
            case 5: goto L359;
            case 6: goto L358;
            case 7: goto L357;
            case 8: goto L356;
            default: goto L355;
        };
    L356:
        r116 = u4.c.h(r326, r42);
        goto L352
    L357:
        r108 = (c) u4.c.g(r42, r326, c.CREATOR);
        goto L352
    L358:
        r95 = u4.c.l(r42, r326, h.CREATOR);
        goto L352
    L359:
        r89 = u4.c.e(r326, r42);
        goto L352
    L360:
        r710 = (Uri) u4.c.g(r42, r326, Uri.CREATOR);
        goto L352
    L361:
        r614 = u4.c.r(r326, r42);
        goto L352
    L362:
        r515 = u4.c.v(r326, r42);
        goto L352
    L355:
        u4.c.z(r326, r42);
        goto L352
    L363:
        u4.c.n(r225, r42);
        return new SignRequestParams(r515, r614, r710, r89, r95, r108, r116);
    L365:
        int r226 = u4.c.A(r42);
        d r327 = null;
        String r420 = null;
        String r516 = null;
    L367:
        if (r42.dataPosition() >= r226) goto L378;
        int r615 = r42.readInt();
        char r711 = (char) r615;
        if (r711 != 2) goto L371;
        r327 = (d) u4.c.g(r42, r615, d.CREATOR);
        goto L367
    L371:
        if (r711 != 3) goto L373;
        r420 = u4.c.h(r615, r42);
        goto L367
    L373:
        if (r711 != 4) goto L374;
        r516 = u4.c.h(r615, r42);
        goto L367
    L374:
        u4.c.z(r615, r42);
        goto L367
    L378:
        u4.c.n(r226, r42);
        return new h(r327, r420, r516);
    L380:
        int r227 = u4.c.A(r42);
        Integer r517 = null;
        Double r616 = null;
        Uri r712 = null;
        ArrayList r810 = null;
        ArrayList r96 = null;
        c r109 = null;
        String r117 = null;
    L382:
        if (r42.dataPosition() >= r227) goto L393;
        int r328 = r42.readInt();
        switch(((char) r328)) {
            case 2: goto L392;
            case 3: goto L391;
            case 4: goto L390;
            case 5: goto L389;
            case 6: goto L388;
            case 7: goto L387;
            case 8: goto L386;
            default: goto L385;
        };
    L386:
        r117 = u4.c.h(r328, r42);
        goto L382
    L387:
        r109 = (c) u4.c.g(r42, r328, c.CREATOR);
        goto L382
    L388:
        r96 = u4.c.l(r42, r328, h.CREATOR);
        goto L382
    L389:
        r810 = u4.c.l(r42, r328, g.CREATOR);
        goto L382
    L390:
        r712 = (Uri) u4.c.g(r42, r328, Uri.CREATOR);
        goto L382
    L391:
        r616 = u4.c.r(r328, r42);
        goto L382
    L392:
        r517 = u4.c.v(r328, r42);
        goto L382
    L385:
        u4.c.z(r328, r42);
        goto L382
    L393:
        u4.c.n(r227, r42);
        return new RegisterRequestParams(r517, r616, r712, r810, r96, r109, r117);
    L395:
        int r228 = u4.c.A(r42);
        String r329 = null;
        String r518 = null;
        int r617 = 0;
        byte[] r421 = null;
    L397:
        if (r42.dataPosition() >= r228) goto L411;
        int r713 = r42.readInt();
        char r811 = (char) r713;
        if (r811 != 1) goto L401;
        r617 = u4.c.u(r713, r42);
        goto L397
    L401:
        if (r811 != 2) goto L403;
        r329 = u4.c.h(r713, r42);
        goto L397
    L403:
        if (r811 != 3) goto L405;
        r421 = u4.c.e(r713, r42);
        goto L397
    L405:
        if (r811 != 4) goto L406;
        r518 = u4.c.h(r713, r42);
        goto L397
    L406:
        u4.c.z(r713, r42);
        goto L397
    L411:
        u4.c.n(r228, r42);
        return new g(r617, r329, r421, r518);
    L419:
        int r229 = u4.c.A(r42);
        byte[] r330 = null;
        ArrayList r519 = null;
        int r618 = 0;
        String r422 = null;
    L421:
        if (r42.dataPosition() >= r229) goto L435;
        int r714 = r42.readInt();
        char r812 = (char) r714;
        if (r812 != 1) goto L425;
        r618 = u4.c.u(r714, r42);
        goto L421
    L425:
        if (r812 != 2) goto L427;
        r330 = u4.c.e(r714, r42);
        goto L421
    L427:
        if (r812 != 3) goto L429;
        r422 = u4.c.h(r714, r42);
        goto L421
    L429:
        if (r812 != 4) goto L430;
        r519 = u4.c.l(r42, r714, Transport.CREATOR);
        goto L421
    L430:
        u4.c.z(r714, r42);
        goto L421
    L435:
        u4.c.n(r229, r42);
        return new d(r618, r330, r422, r519);
    L437:
        int r230 = u4.c.A(r42);
        String r331 = null;
        int r520 = 0;
        String r423 = null;
    L439:
        if (r42.dataPosition() >= r230) goto L450;
        int r619 = r42.readInt();
        char r715 = (char) r619;
        if (r715 != 2) goto L443;
        r520 = u4.c.u(r619, r42);
        goto L439
    L443:
        if (r715 != 3) goto L445;
        r331 = u4.c.h(r619, r42);
        goto L439
    L445:
        if (r715 != 4) goto L446;
        r423 = u4.c.h(r619, r42);
        goto L439
    L446:
        u4.c.z(r619, r42);
        goto L439
    L450:
        u4.c.n(r230, r42);
        return new c(r331, r520, r423);
    L460:
        return f.a(r42.readString());
    L416:
        e = move-exception;
        throw new RuntimeException(e);
    L458:
        return c.b(r42.readInt());
    L455:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r22) {
        switch(this.f5589a) {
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
        return new m[r22];
    L7:
        return new C0455j[r22];
    L9:
        return new C0453h[r22];
    L11:
        return new C0452g[r22];
    L13:
        return new C0451f[r22];
    L15:
        return new C0450e[r22];
    L17:
        return new C0449d[r22];
    L19:
        return new C0448c[r22];
    L21:
        return new C0447b[r22];
    L23:
        return new ActivityRecognitionResult[r22];
    L25:
        return new A[r22];
    L27:
        return new z[r22];
    L29:
        return new v[r22];
    L31:
        return new y[r22];
    L33:
        return new u[r22];
    L35:
        return new t[r22];
    L37:
        return new s[r22];
    L39:
        return new LocationResult[r22];
    L41:
        return new LocationRequest[r22];
    L43:
        return new w[r22];
    L45:
        return new LocationAvailability[r22];
    L47:
        return new n[r22];
    L49:
        return new SignRequestParams[r22];
    L51:
        return new h[r22];
    L53:
        return new RegisterRequestParams[r22];
    L55:
        return new g[r22];
    L57:
        return new f[r22];
    L59:
        return new d[r22];
    L61:
        return new c[r22];
    L63:
        return new a[r22];
    }
}
