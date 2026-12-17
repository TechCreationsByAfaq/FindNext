package i3;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.credentials.IdToken;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import java.util.ArrayList;
import java.util.HashSet;
import o.C1421O;
import o2.C1495a;
import o2.C1496b;
import o2.C1497c;
import s2.C1681a;
import t2.C1710a;
import t2.C1711b;

/* loaded from: classes.dex */
public final class E implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12548a;

    public /* synthetic */ E(int r12) {
        this.f12548a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r14) {
        switch(this.f12548a) {
            case 0: goto L431;
            case 1: goto L410;
            case 2: goto L401;
            case 3: goto L395;
            case 4: goto L381;
            case 5: goto L363;
            case 6: goto L351;
            case 7: goto L329;
            case 8: goto L315;
            case 9: goto L290;
            case 10: goto L272;
            case 11: goto L254;
            case 12: goto L238;
            case 13: goto L217;
            case 14: goto L199;
            case 15: goto L182;
            case 16: goto L170;
            case 17: goto L154;
            case 18: goto L140;
            case 19: goto L125;
            case 20: goto L116;
            case 21: goto L107;
            case 22: goto L93;
            case 23: goto L78;
            case 24: goto L66;
            case 25: goto L51;
            case 26: goto L42;
            case 27: goto L28;
            case 28: goto L19;
            default: goto L4;
        };
    L4:
        int r02 = u4.c.A(r14);
        int r12 = 0;
        t2.p r22 = null;
        String r32 = null;
    L6:
        if (r14.dataPosition() >= r02) goto L17;
        int r42 = r14.readInt();
        char r52 = (char) r42;
        if (r52 != 1) goto L10;
        r22 = (t2.p) u4.c.g(r14, r42, t2.p.CREATOR);
        goto L6
    L10:
        if (r52 != 2) goto L12;
        r32 = u4.c.h(r42, r14);
        goto L6
    L12:
        if (r52 != 3) goto L13;
        r12 = u4.c.u(r42, r14);
        goto L6
    L13:
        u4.c.z(r42, r14);
        goto L6
    L17:
        u4.c.n(r02, r14);
        return new t2.l(r22, r32, r12);
    L19:
        int r03 = u4.c.A(r14);
        PendingIntent r13 = null;
    L21:
        if (r14.dataPosition() >= r03) goto L26;
        int r23 = r14.readInt();
        if (((char) r23) != 1) goto L24;
        r13 = (PendingIntent) u4.c.g(r14, r23, PendingIntent.CREATOR);
        goto L21
    L24:
        u4.c.z(r23, r14);
        goto L21
    L26:
        u4.c.n(r03, r14);
        return new t2.k(r13);
    L28:
        int r04 = u4.c.A(r14);
        int r9 = 0;
        PendingIntent r43 = null;
        String r53 = null;
        String r6 = null;
        ArrayList r7 = null;
        String r8 = null;
    L30:
        if (r14.dataPosition() >= r04) goto L40;
        int r15 = r14.readInt();
        switch(((char) r15)) {
            case 1: goto L39;
            case 2: goto L38;
            case 3: goto L37;
            case 4: goto L36;
            case 5: goto L35;
            case 6: goto L34;
            default: goto L33;
        };
    L34:
        r9 = u4.c.u(r15, r14);
        goto L30
    L35:
        r8 = u4.c.h(r15, r14);
        goto L30
    L36:
        r7 = u4.c.j(r15, r14);
        goto L30
    L37:
        r6 = u4.c.h(r15, r14);
        goto L30
    L38:
        r53 = u4.c.h(r15, r14);
        goto L30
    L39:
        r43 = (PendingIntent) u4.c.g(r14, r15, PendingIntent.CREATOR);
        goto L30
    L33:
        u4.c.z(r15, r14);
        goto L30
    L40:
        u4.c.n(r04, r14);
        return new SaveAccountLinkingTokenRequest(r43, r53, r6, r7, r8, r9);
    L42:
        int r05 = u4.c.A(r14);
        boolean r16 = false;
    L44:
        if (r14.dataPosition() >= r05) goto L49;
        int r24 = r14.readInt();
        if (((char) r24) != 1) goto L47;
        r16 = u4.c.p(r24, r14);
        goto L44
    L47:
        u4.c.z(r24, r14);
        goto L44
    L49:
        u4.c.n(r05, r14);
        return new t2.e(r16);
    L51:
        int r06 = u4.c.A(r14);
        byte[] r17 = null;
        boolean r33 = false;
        String r25 = null;
    L53:
        if (r14.dataPosition() >= r06) goto L64;
        int r44 = r14.readInt();
        char r54 = (char) r44;
        if (r54 != 1) goto L57;
        r33 = u4.c.p(r44, r14);
        goto L53
    L57:
        if (r54 != 2) goto L59;
        r17 = u4.c.e(r44, r14);
        goto L53
    L59:
        if (r54 != 3) goto L60;
        r25 = u4.c.h(r44, r14);
        goto L53
    L60:
        u4.c.z(r44, r14);
        goto L53
    L64:
        u4.c.n(r06, r14);
        return new t2.d(r33, r17, r25);
    L66:
        int r07 = u4.c.A(r14);
        String r18 = null;
        boolean r26 = false;
    L68:
        if (r14.dataPosition() >= r07) goto L76;
        int r34 = r14.readInt();
        char r45 = (char) r34;
        if (r45 != 1) goto L72;
        r26 = u4.c.p(r34, r14);
        goto L68
    L72:
        if (r45 != 2) goto L73;
        r18 = u4.c.h(r34, r14);
        goto L68
    L73:
        u4.c.z(r34, r14);
        goto L68
    L76:
        u4.c.n(r07, r14);
        return new t2.c(r18, r26);
    L78:
        int r08 = u4.c.A(r14);
        boolean r46 = false;
        boolean r72 = false;
        boolean r10 = false;
        String r55 = null;
        String r62 = null;
        String r82 = null;
        ArrayList r92 = null;
    L80:
        if (r14.dataPosition() >= r08) goto L91;
        int r19 = r14.readInt();
        switch(((char) r19)) {
            case 1: goto L90;
            case 2: goto L89;
            case 3: goto L88;
            case 4: goto L87;
            case 5: goto L86;
            case 6: goto L85;
            case 7: goto L84;
            default: goto L83;
        };
    L84:
        r10 = u4.c.p(r19, r14);
        goto L80
    L85:
        r92 = u4.c.j(r19, r14);
        goto L80
    L86:
        r82 = u4.c.h(r19, r14);
        goto L80
    L87:
        r72 = u4.c.p(r19, r14);
        goto L80
    L88:
        r62 = u4.c.h(r19, r14);
        goto L80
    L89:
        r55 = u4.c.h(r19, r14);
        goto L80
    L90:
        r46 = u4.c.p(r19, r14);
        goto L80
    L83:
        u4.c.z(r19, r14);
        goto L80
    L91:
        u4.c.n(r08, r14);
        return new C1711b(r46, r55, r62, r72, r82, r92, r10);
    L93:
        int r09 = u4.c.A(r14);
        boolean r83 = false;
        int r93 = 0;
        String r47 = null;
        String r56 = null;
        String r63 = null;
        String r73 = null;
    L95:
        if (r14.dataPosition() >= r09) goto L105;
        int r110 = r14.readInt();
        switch(((char) r110)) {
            case 1: goto L104;
            case 2: goto L103;
            case 3: goto L102;
            case 4: goto L101;
            case 5: goto L100;
            case 6: goto L99;
            default: goto L98;
        };
    L99:
        r93 = u4.c.u(r110, r14);
        goto L95
    L100:
        r83 = u4.c.p(r110, r14);
        goto L95
    L101:
        r73 = u4.c.h(r110, r14);
        goto L95
    L102:
        r63 = u4.c.h(r110, r14);
        goto L95
    L103:
        r56 = u4.c.h(r110, r14);
        goto L95
    L104:
        r47 = u4.c.h(r110, r14);
        goto L95
    L98:
        u4.c.z(r110, r14);
        goto L95
    L105:
        u4.c.n(r09, r14);
        return new t2.j(r47, r56, r63, r73, r83, r93);
    L107:
        int r010 = u4.c.A(r14);
        int r111 = 0;
    L109:
        if (r14.dataPosition() >= r010) goto L114;
        int r27 = r14.readInt();
        if (((char) r27) != 1) goto L112;
        r111 = u4.c.u(r27, r14);
        goto L109
    L112:
        u4.c.z(r27, r14);
        goto L109
    L114:
        u4.c.n(r010, r14);
        return new t2.i(r111);
    L116:
        int r011 = u4.c.A(r14);
        PendingIntent r112 = null;
    L118:
        if (r14.dataPosition() >= r011) goto L123;
        int r28 = r14.readInt();
        if (((char) r28) != 1) goto L121;
        r112 = (PendingIntent) u4.c.g(r14, r28, PendingIntent.CREATOR);
        goto L118
    L121:
        u4.c.z(r28, r14);
        goto L118
    L123:
        u4.c.n(r011, r14);
        return new t2.g(r112);
    L125:
        int r012 = u4.c.A(r14);
        t2.e r48 = null;
        C1711b r57 = null;
        String r64 = null;
        t2.d r94 = null;
        t2.c r102 = null;
        boolean r74 = false;
        int r84 = 0;
    L127:
        if (r14.dataPosition() >= r012) goto L138;
        int r113 = r14.readInt();
        switch(((char) r113)) {
            case 1: goto L137;
            case 2: goto L136;
            case 3: goto L135;
            case 4: goto L134;
            case 5: goto L133;
            case 6: goto L132;
            case 7: goto L131;
            default: goto L130;
        };
    L131:
        r102 = (t2.c) u4.c.g(r14, r113, t2.c.CREATOR);
        goto L127
    L132:
        r94 = (t2.d) u4.c.g(r14, r113, t2.d.CREATOR);
        goto L127
    L133:
        r84 = u4.c.u(r113, r14);
        goto L127
    L134:
        r74 = u4.c.p(r113, r14);
        goto L127
    L135:
        r64 = u4.c.h(r113, r14);
        goto L127
    L136:
        r57 = (C1711b) u4.c.g(r14, r113, C1711b.CREATOR);
        goto L127
    L137:
        r48 = (t2.e) u4.c.g(r14, r113, t2.e.CREATOR);
        goto L127
    L130:
        u4.c.z(r113, r14);
        goto L127
    L138:
        u4.c.n(r012, r14);
        return new t2.f(r48, r57, r64, r74, r84, r94, r102);
    L140:
        int r013 = u4.c.A(r14);
        String r35 = null;
        String r49 = null;
        String r58 = null;
        ArrayList r65 = null;
        GoogleSignInAccount r75 = null;
        PendingIntent r85 = null;
    L142:
        if (r14.dataPosition() >= r013) goto L152;
        int r114 = r14.readInt();
        switch(((char) r114)) {
            case 1: goto L151;
            case 2: goto L150;
            case 3: goto L149;
            case 4: goto L148;
            case 5: goto L147;
            case 6: goto L146;
            default: goto L145;
        };
    L146:
        r85 = (PendingIntent) u4.c.g(r14, r114, PendingIntent.CREATOR);
        goto L142
    L147:
        r75 = (GoogleSignInAccount) u4.c.g(r14, r114, GoogleSignInAccount.CREATOR);
        goto L142
    L148:
        r65 = u4.c.j(r114, r14);
        goto L142
    L149:
        r58 = u4.c.h(r114, r14);
        goto L142
    L150:
        r49 = u4.c.h(r114, r14);
        goto L142
    L151:
        r35 = u4.c.h(r114, r14);
        goto L142
    L145:
        u4.c.z(r114, r14);
        goto L142
    L152:
        u4.c.n(r013, r14);
        return new C1710a(r35, r49, r58, r65, r75, r85);
    L154:
        int r014 = u4.c.A(r14);
        boolean r66 = false;
        boolean r76 = false;
        boolean r11 = false;
        ArrayList r410 = null;
        String r59 = null;
        Account r86 = null;
        String r95 = null;
        String r103 = null;
    L156:
        if (r14.dataPosition() >= r014) goto L168;
        int r115 = r14.readInt();
        switch(((char) r115)) {
            case 1: goto L167;
            case 2: goto L166;
            case 3: goto L165;
            case 4: goto L164;
            case 5: goto L163;
            case 6: goto L162;
            case 7: goto L161;
            case 8: goto L160;
            default: goto L159;
        };
    L160:
        r11 = u4.c.p(r115, r14);
        goto L156
    L161:
        r103 = u4.c.h(r115, r14);
        goto L156
    L162:
        r95 = u4.c.h(r115, r14);
        goto L156
    L163:
        r86 = (Account) u4.c.g(r14, r115, Account.CREATOR);
        goto L156
    L164:
        r76 = u4.c.p(r115, r14);
        goto L156
    L165:
        r66 = u4.c.p(r115, r14);
        goto L156
    L166:
        r59 = u4.c.h(r115, r14);
        goto L156
    L167:
        r410 = u4.c.l(r14, r115, Scope.CREATOR);
        goto L156
    L159:
        u4.c.z(r115, r14);
        goto L156
    L168:
        u4.c.n(r014, r14);
        return new AuthorizationRequest(r410, r59, r66, r76, r86, r95, r103, r11);
    L170:
        int r015 = u4.c.A(r14);
        String r116 = null;
        String r29 = null;
    L172:
        if (r14.dataPosition() >= r015) goto L180;
        int r36 = r14.readInt();
        char r411 = (char) r36;
        if (r411 != 1) goto L176;
        r116 = u4.c.h(r36, r14);
        goto L172
    L176:
        if (r411 != 2) goto L177;
        r29 = u4.c.h(r36, r14);
        goto L172
    L177:
        u4.c.z(r36, r14);
        goto L172
    L180:
        u4.c.n(r015, r14);
        return new IdToken(r116, r29);
    L182:
        int r016 = u4.c.A(r14);
        CredentialPickerConfig r510 = null;
        String[] r87 = null;
        String r104 = null;
        String r117 = null;
        int r412 = 0;
        boolean r67 = false;
        boolean r77 = false;
        boolean r96 = false;
    L184:
        if (r14.dataPosition() >= r016) goto L197;
        int r118 = r14.readInt();
        char r210 = (char) r118;
        if (r210 != 1000) goto L187;
        r412 = u4.c.u(r118, r14);
        goto L184
    L187:
        switch(r210) {
            case 1: goto L195;
            case 2: goto L194;
            case 3: goto L193;
            case 4: goto L192;
            case 5: goto L191;
            case 6: goto L190;
            case 7: goto L189;
            default: goto L188;
        };
    L189:
        r117 = u4.c.h(r118, r14);
        goto L184
    L190:
        r104 = u4.c.h(r118, r14);
        goto L184
    L191:
        r96 = u4.c.p(r118, r14);
        goto L184
    L192:
        r87 = u4.c.i(r118, r14);
        goto L184
    L193:
        r77 = u4.c.p(r118, r14);
        goto L184
    L194:
        r67 = u4.c.p(r118, r14);
        goto L184
    L195:
        r510 = (CredentialPickerConfig) u4.c.g(r14, r118, CredentialPickerConfig.CREATOR);
        goto L184
    L188:
        u4.c.z(r118, r14);
        goto L184
    L197:
        u4.c.n(r016, r14);
        return new HintRequest(r412, r510, r67, r77, r87, r96, r104, r117);
    L199:
        int r017 = u4.c.A(r14);
        int r413 = 0;
        boolean r511 = false;
        boolean r97 = false;
        boolean r122 = false;
        String[] r68 = null;
        CredentialPickerConfig r78 = null;
        CredentialPickerConfig r88 = null;
        String r105 = null;
        String r119 = null;
    L201:
        if (r14.dataPosition() >= r017) goto L215;
        int r120 = r14.readInt();
        char r211 = (char) r120;
        if (r211 != 1000) goto L204;
        r413 = u4.c.u(r120, r14);
        goto L201
    L204:
        switch(r211) {
            case 1: goto L213;
            case 2: goto L212;
            case 3: goto L211;
            case 4: goto L210;
            case 5: goto L209;
            case 6: goto L208;
            case 7: goto L207;
            case 8: goto L206;
            default: goto L205;
        };
    L206:
        r122 = u4.c.p(r120, r14);
        goto L201
    L207:
        r119 = u4.c.h(r120, r14);
        goto L201
    L208:
        r105 = u4.c.h(r120, r14);
        goto L201
    L209:
        r97 = u4.c.p(r120, r14);
        goto L201
    L210:
        r88 = (CredentialPickerConfig) u4.c.g(r14, r120, CredentialPickerConfig.CREATOR);
        goto L201
    L211:
        r78 = (CredentialPickerConfig) u4.c.g(r14, r120, CredentialPickerConfig.CREATOR);
        goto L201
    L212:
        r68 = u4.c.i(r120, r14);
        goto L201
    L213:
        r511 = u4.c.p(r120, r14);
        goto L201
    L205:
        u4.c.z(r120, r14);
        goto L201
    L215:
        u4.c.n(r017, r14);
        return new C1681a(r413, r511, r68, r78, r88, r97, r105, r119, r122);
    L217:
        int r018 = u4.c.A(r14);
        int r37 = 0;
        boolean r414 = false;
        boolean r512 = false;
        boolean r69 = false;
        int r79 = 0;
    L219:
        if (r14.dataPosition() >= r018) goto L236;
        int r121 = r14.readInt();
        char r212 = (char) r121;
        if (r212 != 1) goto L223;
        r414 = u4.c.p(r121, r14);
        goto L219
    L223:
        if (r212 != 2) goto L225;
        r512 = u4.c.p(r121, r14);
        goto L219
    L225:
        if (r212 != 3) goto L227;
        r69 = u4.c.p(r121, r14);
        goto L219
    L227:
        if (r212 != 4) goto L229;
        r79 = u4.c.u(r121, r14);
        goto L219
    L229:
        if (r212 != 1000) goto L230;
        r37 = u4.c.u(r121, r14);
        goto L219
    L230:
        u4.c.z(r121, r14);
        goto L219
    L236:
        u4.c.n(r018, r14);
        return new CredentialPickerConfig(r37, r414, r512, r69, r79);
    L238:
        int r019 = u4.c.A(r14);
        String r38 = null;
        String r415 = null;
        Uri r513 = null;
        ArrayList r610 = null;
        String r710 = null;
        String r89 = null;
        String r98 = null;
        String r106 = null;
    L240:
        if (r14.dataPosition() >= r019) goto L252;
        int r123 = r14.readInt();
        switch(((char) r123)) {
            case 1: goto L251;
            case 2: goto L250;
            case 3: goto L249;
            case 4: goto L248;
            case 5: goto L247;
            case 6: goto L246;
            case 7: goto L243;
            case 8: goto L243;
            case 9: goto L245;
            case 10: goto L244;
            default: goto L243;
        };
    L244:
        r106 = u4.c.h(r123, r14);
        goto L240
    L245:
        r98 = u4.c.h(r123, r14);
        goto L240
    L246:
        r89 = u4.c.h(r123, r14);
        goto L240
    L247:
        r710 = u4.c.h(r123, r14);
        goto L240
    L248:
        r610 = u4.c.l(r14, r123, IdToken.CREATOR);
        goto L240
    L249:
        r513 = (Uri) u4.c.g(r14, r123, Uri.CREATOR);
        goto L240
    L250:
        r415 = u4.c.h(r123, r14);
        goto L240
    L251:
        r38 = u4.c.h(r123, r14);
        goto L240
    L243:
        u4.c.z(r123, r14);
        goto L240
    L252:
        u4.c.n(r019, r14);
        return new Credential(r38, r415, r513, r610, r710, r89, r98, r106);
    L254:
        int r020 = u4.c.A(r14);
        int r514 = 0;
        boolean r611 = false;
        boolean r99 = false;
        long r711 = 0;
    L256:
        if (r14.dataPosition() >= r020) goto L270;
        int r124 = r14.readInt();
        char r213 = (char) r124;
        if (r213 != 1) goto L260;
        r514 = u4.c.u(r124, r14);
        goto L256
    L260:
        if (r213 != 2) goto L262;
        r611 = u4.c.p(r124, r14);
        goto L256
    L262:
        if (r213 != 3) goto L264;
        r711 = u4.c.w(r124, r14);
        goto L256
    L264:
        if (r213 != 4) goto L265;
        r99 = u4.c.p(r124, r14);
        goto L256
    L265:
        u4.c.z(r124, r14);
        goto L256
    L270:
        u4.c.n(r020, r14);
        return new r2.a(r514, r611, r711, r99);
    L272:
        int r021 = u4.c.A(r14);
        HashSet r214 = new HashSet();
        int r515 = 0;
        String r416 = null;
        byte[] r612 = null;
        PendingIntent r712 = null;
        r2.a r810 = null;
        int r39 = 0;
    L274:
        if (r14.dataPosition() >= r021) goto L285;
        int r125 = r14.readInt();
        switch(((char) r125)) {
            case 1: goto L283;
            case 2: goto L282;
            case 3: goto L281;
            case 4: goto L280;
            case 5: goto L279;
            case 6: goto L278;
            default: goto L277;
        };
    L278:
        r810 = (r2.a) u4.c.g(r14, r125, r2.a.CREATOR);
        r214.add(6);
        goto L274
    L279:
        r712 = (PendingIntent) u4.c.g(r14, r125, PendingIntent.CREATOR);
        r214.add(5);
        goto L274
    L280:
        r612 = u4.c.e(r125, r14);
        r214.add(4);
        goto L274
    L281:
        r515 = u4.c.u(r125, r14);
        r214.add(3);
        goto L274
    L282:
        r416 = u4.c.h(r125, r14);
        r214.add(2);
        goto L274
    L283:
        r39 = u4.c.u(r125, r14);
        r214.add(1);
        goto L274
    L277:
        u4.c.z(r125, r14);
        goto L274
    L285:
        if (r14.dataPosition() != r021) goto L289;
        return new r2.f(r214, r39, r416, r515, r612, r712, r810);
    L289:
        throw new I0.f(f5.f.q(r021, "Overread allowed size end="), r14);
    L290:
        int r022 = u4.c.A(r14);
        HashSet r215 = new HashSet();
        r2.f r417 = null;
        String r516 = null;
        String r613 = null;
        String r713 = null;
        int r310 = 0;
    L292:
        if (r14.dataPosition() >= r022) goto L310;
        int r126 = r14.readInt();
        char r811 = (char) r126;
        if (r811 != 1) goto L296;
        r310 = u4.c.u(r126, r14);
        r215.add(1);
        goto L292
    L296:
        if (r811 != 2) goto L298;
        r417 = (r2.f) u4.c.g(r14, r126, r2.f.CREATOR);
        r215.add(2);
        goto L292
    L298:
        if (r811 != 3) goto L300;
        r516 = u4.c.h(r126, r14);
        r215.add(3);
        goto L292
    L300:
        if (r811 != 4) goto L302;
        r613 = u4.c.h(r126, r14);
        r215.add(4);
        goto L292
    L302:
        if (r811 != 5) goto L303;
        r713 = u4.c.h(r126, r14);
        r215.add(5);
        goto L292
    L303:
        u4.c.z(r126, r14);
        goto L292
    L310:
        if (r14.dataPosition() != r022) goto L314;
        return new r2.e(r215, r310, r417, r516, r613, r713);
    L314:
        throw new I0.f(f5.f.q(r022, "Overread allowed size end="), r14);
    L315:
        int r023 = u4.c.A(r14);
        int r418 = 0;
        ArrayList r517 = null;
        ArrayList r614 = null;
        ArrayList r714 = null;
        ArrayList r812 = null;
        ArrayList r910 = null;
    L317:
        if (r14.dataPosition() >= r023) goto L327;
        int r127 = r14.readInt();
        switch(((char) r127)) {
            case 1: goto L326;
            case 2: goto L325;
            case 3: goto L324;
            case 4: goto L323;
            case 5: goto L322;
            case 6: goto L321;
            default: goto L320;
        };
    L321:
        r910 = u4.c.j(r127, r14);
        goto L317
    L322:
        r812 = u4.c.j(r127, r14);
        goto L317
    L323:
        r714 = u4.c.j(r127, r14);
        goto L317
    L324:
        r614 = u4.c.j(r127, r14);
        goto L317
    L325:
        r517 = u4.c.j(r127, r14);
        goto L317
    L326:
        r418 = u4.c.u(r127, r14);
        goto L317
    L320:
        u4.c.z(r127, r14);
        goto L317
    L327:
        u4.c.n(r023, r14);
        return new r2.d(r418, r517, r614, r714, r812, r910);
    L329:
        int r024 = u4.c.A(r14);
        HashSet r216 = new HashSet();
        int r518 = 0;
        ArrayList r419 = null;
        r2.d r615 = null;
        int r311 = 0;
    L331:
        if (r14.dataPosition() >= r024) goto L346;
        int r128 = r14.readInt();
        char r715 = (char) r128;
        if (r715 != 1) goto L335;
        r311 = u4.c.u(r128, r14);
        r216.add(1);
        goto L331
    L335:
        if (r715 != 2) goto L337;
        r419 = u4.c.l(r14, r128, r2.e.CREATOR);
        r216.add(2);
        goto L331
    L337:
        if (r715 != 3) goto L339;
        r518 = u4.c.u(r128, r14);
        r216.add(3);
        goto L331
    L339:
        if (r715 != 4) goto L340;
        r615 = (r2.d) u4.c.g(r14, r128, r2.d.CREATOR);
        r216.add(4);
        goto L331
    L340:
        u4.c.z(r128, r14);
        goto L331
    L346:
        if (r14.dataPosition() != r024) goto L350;
        return new r2.b(r216, r311, r419, r518, r615);
    L350:
        throw new I0.f(f5.f.q(r024, "Overread allowed size end="), r14);
    L351:
        int r025 = u4.c.A(r14);
        int r129 = 0;
        ArrayList r217 = null;
    L353:
        if (r14.dataPosition() >= r025) goto L361;
        int r312 = r14.readInt();
        char r420 = (char) r312;
        if (r420 != 1) goto L357;
        r129 = u4.c.u(r312, r14);
        goto L353
    L357:
        if (r420 != 2) goto L358;
        r217 = u4.c.l(r14, r312, C1495a.CREATOR);
        goto L353
    L358:
        u4.c.z(r312, r14);
        goto L353
    L361:
        u4.c.n(r025, r14);
        return new C1497c(r129, r217);
    L363:
        int r026 = u4.c.A(r14);
        int r130 = 0;
        String r313 = null;
        Account r421 = null;
        int r218 = 0;
    L365:
        if (r14.dataPosition() >= r026) goto L379;
        int r519 = r14.readInt();
        char r616 = (char) r519;
        if (r616 != 1) goto L369;
        r130 = u4.c.u(r519, r14);
        goto L365
    L369:
        if (r616 != 2) goto L371;
        r218 = u4.c.u(r519, r14);
        goto L365
    L371:
        if (r616 != 3) goto L373;
        r313 = u4.c.h(r519, r14);
        goto L365
    L373:
        if (r616 != 4) goto L374;
        r421 = (Account) u4.c.g(r14, r519, Account.CREATOR);
        goto L365
    L374:
        u4.c.z(r519, r14);
        goto L365
    L379:
        u4.c.n(r026, r14);
        return new C1496b(r130, r218, r313, r421);
    L381:
        int r027 = u4.c.A(r14);
        int r617 = 0;
        int r107 = 0;
        int r1110 = 0;
        long r716 = 0;
        String r911 = null;
        String r1210 = null;
    L383:
        if (r14.dataPosition() >= r027) goto L393;
        int r131 = r14.readInt();
        switch(((char) r131)) {
            case 1: goto L392;
            case 2: goto L391;
            case 3: goto L390;
            case 4: goto L389;
            case 5: goto L388;
            case 6: goto L387;
            default: goto L386;
        };
    L387:
        r1210 = u4.c.h(r131, r14);
        goto L383
    L388:
        r1110 = u4.c.u(r131, r14);
        goto L383
    L389:
        r107 = u4.c.u(r131, r14);
        goto L383
    L390:
        r911 = u4.c.h(r131, r14);
        goto L383
    L391:
        r716 = u4.c.w(r131, r14);
        goto L383
    L392:
        r617 = u4.c.u(r131, r14);
        goto L383
    L386:
        u4.c.z(r131, r14);
        goto L383
    L393:
        u4.c.n(r027, r14);
        return new C1495a(r617, r716, r911, r107, r1110, r1210);
    L395:
        C1421O r028 = new C1421O(r14);
        if (r14.readByte() == 0) goto L398;
        boolean r142 = true;
    L399:
        r028.f13722a = r142;
        return r028;
    L398:
        r142 = false;
        goto L399
    L401:
        int r029 = u4.c.A(r14);
        String r132 = null;
    L403:
        if (r14.dataPosition() >= r029) goto L408;
        int r219 = r14.readInt();
        if (((char) r219) != 1) goto L406;
        r132 = u4.c.h(r219, r14);
        goto L403
    L406:
        u4.c.z(r219, r14);
        goto L403
    L408:
        u4.c.n(r029, r14);
        return new C1204e(r132);
    L410:
        int r030 = u4.c.A(r14);
        String r422 = null;
        String r520 = null;
        String r618 = null;
        String r717 = null;
        boolean r813 = false;
    L412:
        if (r14.dataPosition() >= r030) goto L429;
        int r133 = r14.readInt();
        char r220 = (char) r133;
        if (r220 != 1) goto L416;
        r422 = u4.c.h(r133, r14);
        goto L412
    L416:
        if (r220 != 2) goto L418;
        r520 = u4.c.h(r133, r14);
        goto L412
    L418:
        if (r220 != 3) goto L420;
        r618 = u4.c.h(r133, r14);
        goto L412
    L420:
        if (r220 != 4) goto L422;
        r717 = u4.c.h(r133, r14);
        goto L412
    L422:
        if (r220 != 5) goto L423;
        r813 = u4.c.p(r133, r14);
        goto L412
    L423:
        u4.c.z(r133, r14);
        goto L412
    L429:
        u4.c.n(r030, r14);
        return new C1203d(r422, r520, r618, r717, r813);
    L431:
        int r031 = u4.c.A(r14);
        String r314 = null;
        String r423 = null;
        String r521 = null;
        zzajb r619 = null;
        String r718 = null;
        String r814 = null;
        String r912 = null;
    L433:
        if (r14.dataPosition() >= r031) goto L444;
        int r134 = r14.readInt();
        switch(((char) r134)) {
            case 1: goto L443;
            case 2: goto L442;
            case 3: goto L441;
            case 4: goto L440;
            case 5: goto L439;
            case 6: goto L438;
            case 7: goto L437;
            default: goto L436;
        };
    L437:
        r912 = u4.c.h(r134, r14);
        goto L433
    L438:
        r814 = u4.c.h(r134, r14);
        goto L433
    L439:
        r718 = u4.c.h(r134, r14);
        goto L433
    L440:
        r619 = (zzajb) u4.c.g(r14, r134, zzajb.CREATOR);
        goto L433
    L441:
        r521 = u4.c.h(r134, r14);
        goto L433
    L442:
        r423 = u4.c.h(r134, r14);
        goto L433
    L443:
        r314 = u4.c.h(r134, r14);
        goto L433
    L436:
        u4.c.z(r134, r14);
        goto L433
    L444:
        u4.c.n(r031, r14);
        return new F(r314, r423, r521, r619, r718, r814, r912);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f12548a) {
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
        return new t2.l[r22];
    L7:
        return new t2.k[r22];
    L9:
        return new SaveAccountLinkingTokenRequest[r22];
    L11:
        return new t2.e[r22];
    L13:
        return new t2.d[r22];
    L15:
        return new t2.c[r22];
    L17:
        return new C1711b[r22];
    L19:
        return new t2.j[r22];
    L21:
        return new t2.i[r22];
    L23:
        return new t2.g[r22];
    L25:
        return new t2.f[r22];
    L27:
        return new C1710a[r22];
    L29:
        return new AuthorizationRequest[r22];
    L31:
        return new IdToken[r22];
    L33:
        return new HintRequest[r22];
    L35:
        return new C1681a[r22];
    L37:
        return new CredentialPickerConfig[r22];
    L39:
        return new Credential[r22];
    L41:
        return new r2.a[r22];
    L43:
        return new r2.f[r22];
    L45:
        return new r2.e[r22];
    L47:
        return new r2.d[r22];
    L49:
        return new r2.b[r22];
    L51:
        return new C1497c[r22];
    L53:
        return new C1496b[r22];
    L55:
        return new C1495a[r22];
    L57:
        return new C1421O[r22];
    L59:
        return new C1204e[r22];
    L61:
        return new C1203d[r22];
    L63:
        return new F[r22];
    }
}
