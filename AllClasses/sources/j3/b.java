package j3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import i3.D;
import i3.F;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12723a;

    public /* synthetic */ b(int r12) {
        this.f12723a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r18) {
        switch(this.f12723a) {
            case 0: goto L108;
            case 1: goto L79;
            case 2: goto L67;
            case 3: goto L46;
            case 4: goto L34;
            case 5: goto L19;
            default: goto L4;
        };
    L4:
        int r22 = u4.c.A(r18);
        e r32 = null;
        y r42 = null;
        F r52 = null;
    L6:
        if (r18.dataPosition() >= r22) goto L17;
        int r6 = r18.readInt();
        char r7 = (char) r6;
        if (r7 != 1) goto L10;
        r32 = (e) u4.c.g(r18, r6, e.CREATOR);
        goto L6
    L10:
        if (r7 != 2) goto L12;
        r42 = (y) u4.c.g(r18, r6, y.CREATOR);
        goto L6
    L12:
        if (r7 != 3) goto L13;
        r52 = (F) u4.c.g(r18, r6, F.CREATOR);
        goto L6
    L13:
        u4.c.z(r6, r18);
        goto L6
    L17:
        u4.c.n(r22, r18);
        z r12 = new z();
        r12.f12786a = r32;
        r12.f12787b = r42;
        r12.f12788c = r52;
        return r12;
    L19:
        int r23 = u4.c.A(r18);
        String r33 = null;
        boolean r53 = false;
        String r43 = null;
    L21:
        if (r18.dataPosition() >= r23) goto L32;
        int r62 = r18.readInt();
        char r72 = (char) r62;
        if (r72 != 1) goto L25;
        r33 = u4.c.h(r62, r18);
        goto L21
    L25:
        if (r72 != 2) goto L27;
        r43 = u4.c.h(r62, r18);
        goto L21
    L27:
        if (r72 != 3) goto L28;
        r53 = u4.c.p(r62, r18);
        goto L21
    L28:
        u4.c.z(r62, r18);
        goto L21
    L32:
        u4.c.n(r23, r18);
        return new y(r33, r43, r53);
    L34:
        int r24 = u4.c.A(r18);
        ArrayList r34 = null;
        ArrayList r44 = null;
    L36:
        if (r18.dataPosition() >= r24) goto L44;
        int r54 = r18.readInt();
        char r63 = (char) r54;
        if (r63 != 1) goto L40;
        r34 = u4.c.l(r18, r54, i3.v.CREATOR);
        goto L36
    L40:
        if (r63 != 2) goto L41;
        r44 = u4.c.l(r18, r54, i3.y.CREATOR);
        goto L36
    L41:
        u4.c.z(r54, r18);
        goto L36
    L44:
        u4.c.n(r24, r18);
        return new m(r34, r44);
    L46:
        int r25 = u4.c.A(r18);
        String r35 = null;
        String r45 = null;
        ArrayList r55 = null;
        ArrayList r64 = null;
        e r73 = null;
    L48:
        if (r18.dataPosition() >= r25) goto L65;
        int r8 = r18.readInt();
        char r9 = (char) r8;
        if (r9 != 1) goto L52;
        r35 = u4.c.h(r8, r18);
        goto L48
    L52:
        if (r9 != 2) goto L54;
        r45 = u4.c.h(r8, r18);
        goto L48
    L54:
        if (r9 != 3) goto L56;
        r55 = u4.c.l(r18, r8, i3.v.CREATOR);
        goto L48
    L56:
        if (r9 != 4) goto L58;
        r64 = u4.c.l(r18, r8, i3.y.CREATOR);
        goto L48
    L58:
        if (r9 != 5) goto L59;
        r73 = (e) u4.c.g(r18, r8, e.CREATOR);
        goto L48
    L59:
        u4.c.z(r8, r18);
        goto L48
    L65:
        u4.c.n(r25, r18);
        g r13 = new g();
        r13.f12747a = r35;
        r13.f12748b = r45;
        r13.f12749c = r55;
        r13.f12750d = r64;
        r13.f12751e = r73;
        return r13;
    L67:
        int r26 = u4.c.A(r18);
        long r36 = 0;
        long r56 = 0;
    L69:
        if (r18.dataPosition() >= r26) goto L77;
        int r74 = r18.readInt();
        char r82 = (char) r74;
        if (r82 != 1) goto L73;
        r36 = u4.c.w(r74, r18);
        goto L69
    L73:
        if (r82 != 2) goto L74;
        r56 = u4.c.w(r74, r18);
        goto L69
    L74:
        u4.c.z(r74, r18);
        goto L69
    L77:
        u4.c.n(r26, r18);
        return new f(r36, r56);
    L79:
        int r27 = u4.c.A(r18);
        m r37 = null;
        ArrayList r46 = null;
        zzahv r57 = null;
        c r65 = null;
        String r75 = null;
        String r83 = null;
        ArrayList r92 = null;
        ArrayList r10 = null;
        String r11 = null;
        Boolean r122 = null;
        f r132 = null;
        boolean r14 = false;
        F r15 = null;
    L81:
        if (r18.dataPosition() >= r27) goto L106;
        int r02 = r18.readInt();
        ArrayList r16 = r46;
        switch(((char) r02)) {
            case 1: goto L105;
            case 2: goto L104;
            case 3: goto L103;
            case 4: goto L102;
            case 5: goto L101;
            case 6: goto L100;
            case 7: goto L99;
            case 8: goto L91;
            case 9: goto L90;
            case 10: goto L89;
            case 11: goto L88;
            case 12: goto L87;
            case 13: goto L86;
            default: goto L84;
        };
    L86:
        r46 = u4.c.l(r18, r02, D.CREATOR);
        goto L81
    L84:
        u4.c.z(r02, r18);
    L85:
        r46 = r16;
        goto L81
    L87:
        r37 = (m) u4.c.g(r18, r02, m.CREATOR);
        goto L85
    L88:
        r15 = (F) u4.c.g(r18, r02, F.CREATOR);
        goto L85
    L89:
        r14 = u4.c.p(r02, r18);
        goto L85
    L90:
        r132 = (f) u4.c.g(r18, r02, f.CREATOR);
        goto L85
    L91:
        int r03 = u4.c.y(r02, r18);
        if (r03 != 0) goto L94;
        r122 = null;
        goto L85
    L94:
        u4.c.C(r18, r03, 4);
        if (r18.readInt() == 0) goto L97;
        boolean r04 = true;
    L98:
        r122 = Boolean.valueOf(r04);
        goto L85
    L97:
        r04 = false;
        goto L98
    L99:
        r11 = u4.c.h(r02, r18);
        goto L85
    L100:
        r10 = u4.c.j(r02, r18);
        goto L85
    L101:
        r92 = u4.c.l(r18, r02, c.CREATOR);
        goto L85
    L102:
        r83 = u4.c.h(r02, r18);
        goto L85
    L103:
        r75 = u4.c.h(r02, r18);
        goto L85
    L104:
        r65 = (c) u4.c.g(r18, r02, c.CREATOR);
        goto L85
    L105:
        r57 = (zzahv) u4.c.g(r18, r02, zzahv.CREATOR);
        goto L85
    L106:
        u4.c.n(r27, r18);
        e r05 = new e();
        r05.f12732a = r57;
        r05.f12733b = r65;
        r05.f12734c = r75;
        r05.f12735d = r83;
        r05.f12736e = r92;
        r05.f12737f = r10;
        r05.f12738l = r11;
        r05.f12739m = r122;
        r05.f12740n = r132;
        r05.f12741o = r14;
        r05.f12742p = r15;
        r05.f12743q = r37;
        r05.f12744r = r46;
        return r05;
    L108:
        int r06 = u4.c.A(r18);
        String r58 = null;
        String r66 = null;
        String r76 = null;
        String r84 = null;
        String r93 = null;
        String r102 = null;
        String r123 = null;
        boolean r112 = false;
    L110:
        if (r18.dataPosition() >= r06) goto L122;
        int r28 = r18.readInt();
        switch(((char) r28)) {
            case 1: goto L121;
            case 2: goto L120;
            case 3: goto L119;
            case 4: goto L118;
            case 5: goto L117;
            case 6: goto L116;
            case 7: goto L115;
            case 8: goto L114;
            default: goto L113;
        };
    L114:
        r123 = u4.c.h(r28, r18);
        goto L110
    L115:
        r112 = u4.c.p(r28, r18);
        goto L110
    L116:
        r102 = u4.c.h(r28, r18);
        goto L110
    L117:
        r76 = u4.c.h(r28, r18);
        goto L110
    L118:
        r84 = u4.c.h(r28, r18);
        goto L110
    L119:
        r93 = u4.c.h(r28, r18);
        goto L110
    L120:
        r66 = u4.c.h(r28, r18);
        goto L110
    L121:
        r58 = u4.c.h(r28, r18);
        goto L110
    L113:
        u4.c.z(r28, r18);
        goto L110
    L122:
        u4.c.n(r06, r18);
        return new c(r58, r66, r76, r84, r93, r102, r112, r123);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r22) {
        switch(this.f12723a) {
            case 0: goto L17;
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            default: goto L5;
        };
    L5:
        return new z[r22];
    L7:
        return new y[r22];
    L9:
        return new m[r22];
    L11:
        return new g[r22];
    L13:
        return new f[r22];
    L15:
        return new e[r22];
    L17:
        return new c[r22];
    }
}
