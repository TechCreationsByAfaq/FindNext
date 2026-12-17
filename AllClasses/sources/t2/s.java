package t2;

import O2.C0372x;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import v2.C1822a;
import v2.C1823b;
import x2.C1929a;

/* loaded from: classes.dex */
public final class s implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15535a;

    public /* synthetic */ s(int r12) {
        this.f15535a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r14) {
        switch(this.f15535a) {
            case 0: goto L110;
            case 1: goto L93;
            case 2: goto L81;
            case 3: goto L57;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L16;
            default: goto L4;
        };
    L4:
        int r02 = u4.c.A(r14);
        String r12 = null;
        GoogleSignInOptions r22 = null;
    L6:
        if (r14.dataPosition() >= r02) goto L14;
        int r32 = r14.readInt();
        char r42 = (char) r32;
        if (r42 != 2) goto L10;
        r12 = u4.c.h(r32, r14);
        goto L6
    L10:
        if (r42 != 5) goto L11;
        r22 = (GoogleSignInOptions) u4.c.g(r14, r32, GoogleSignInOptions.CREATOR);
        goto L6
    L11:
        u4.c.z(r32, r14);
        goto L6
    L14:
        u4.c.n(r02, r14);
        return new SignInConfiguration(r12, r22);
    L16:
        int r03 = u4.c.A(r14);
        Bundle r13 = null;
        int r23 = 0;
        int r33 = 0;
    L18:
        if (r14.dataPosition() >= r03) goto L29;
        int r43 = r14.readInt();
        char r52 = (char) r43;
        if (r52 != 1) goto L22;
        r23 = u4.c.u(r43, r14);
        goto L18
    L22:
        if (r52 != 2) goto L24;
        r33 = u4.c.u(r43, r14);
        goto L18
    L24:
        if (r52 != 3) goto L25;
        r13 = u4.c.d(r43, r14);
        goto L18
    L25:
        u4.c.z(r43, r14);
        goto L18
    L29:
        u4.c.n(r03, r14);
        return new C1929a(r23, r33, r13);
    L31:
        x1.k r04 = new x1.k(r14);
        r04.f16819a = r14.readInt();
        return r04;
    L33:
        int r05 = u4.c.A(r14);
        int r44 = 0;
        int r53 = 0;
        int r7 = 0;
        PendingIntent r6 = null;
        Bundle r8 = null;
        byte[] r9 = null;
    L35:
        if (r14.dataPosition() >= r05) goto L55;
        int r15 = r14.readInt();
        char r24 = (char) r15;
        if (r24 != 1) goto L39;
        r53 = u4.c.u(r15, r14);
        goto L35
    L39:
        if (r24 != 2) goto L41;
        r6 = (PendingIntent) u4.c.g(r14, r15, PendingIntent.CREATOR);
        goto L35
    L41:
        if (r24 != 3) goto L43;
        r7 = u4.c.u(r15, r14);
        goto L35
    L43:
        if (r24 != 4) goto L45;
        r8 = u4.c.d(r15, r14);
        goto L35
    L45:
        if (r24 != 5) goto L47;
        r9 = u4.c.e(r15, r14);
        goto L35
    L47:
        if (r24 != 1000) goto L48;
        r44 = u4.c.u(r15, r14);
        goto L35
    L48:
        u4.c.z(r15, r14);
        goto L35
    L55:
        u4.c.n(r05, r14);
        return new C1823b(r44, r53, r6, r7, r8, r9);
    L57:
        int r06 = u4.c.A(r14);
        int r62 = 0;
        int r82 = 0;
        String r72 = null;
        byte[] r11 = null;
        Bundle r122 = null;
        long r92 = 0;
    L59:
        if (r14.dataPosition() >= r06) goto L79;
        int r16 = r14.readInt();
        char r25 = (char) r16;
        if (r25 != 1) goto L63;
        r72 = u4.c.h(r16, r14);
        goto L59
    L63:
        if (r25 != 2) goto L65;
        r82 = u4.c.u(r16, r14);
        goto L59
    L65:
        if (r25 != 3) goto L67;
        r92 = u4.c.w(r16, r14);
        goto L59
    L67:
        if (r25 != 4) goto L69;
        r11 = u4.c.e(r16, r14);
        goto L59
    L69:
        if (r25 != 5) goto L71;
        r122 = u4.c.d(r16, r14);
        goto L59
    L71:
        if (r25 != 1000) goto L72;
        r62 = u4.c.u(r16, r14);
        goto L59
    L72:
        u4.c.z(r16, r14);
        goto L59
    L79:
        u4.c.n(r06, r14);
        return new C1822a(r62, r72, r82, r92, r11, r122);
    L81:
        int r07 = u4.c.A(r14);
        String r17 = null;
        String r26 = null;
    L83:
        if (r14.dataPosition() >= r07) goto L91;
        int r34 = r14.readInt();
        char r45 = (char) r34;
        if (r45 != 1) goto L87;
        r17 = u4.c.h(r34, r14);
        goto L83
    L87:
        if (r45 != 2) goto L88;
        r26 = u4.c.h(r34, r14);
        goto L83
    L88:
        u4.c.z(r34, r14);
        goto L83
    L91:
        u4.c.n(r07, r14);
        return new p(r17, r26);
    L93:
        int r08 = u4.c.A(r14);
        String r35 = null;
        String r46 = null;
        String r54 = null;
        String r63 = null;
        Uri r73 = null;
        String r83 = null;
        String r93 = null;
        String r10 = null;
        C0372x r112 = null;
    L95:
        if (r14.dataPosition() >= r08) goto L108;
        int r18 = r14.readInt();
        switch(((char) r18)) {
            case 1: goto L107;
            case 2: goto L106;
            case 3: goto L105;
            case 4: goto L104;
            case 5: goto L103;
            case 6: goto L102;
            case 7: goto L101;
            case 8: goto L100;
            case 9: goto L99;
            default: goto L98;
        };
    L99:
        r112 = (C0372x) u4.c.g(r14, r18, C0372x.CREATOR);
        goto L95
    L100:
        r10 = u4.c.h(r18, r14);
        goto L95
    L101:
        r93 = u4.c.h(r18, r14);
        goto L95
    L102:
        r83 = u4.c.h(r18, r14);
        goto L95
    L103:
        r73 = (Uri) u4.c.g(r14, r18, Uri.CREATOR);
        goto L95
    L104:
        r63 = u4.c.h(r18, r14);
        goto L95
    L105:
        r54 = u4.c.h(r18, r14);
        goto L95
    L106:
        r46 = u4.c.h(r18, r14);
        goto L95
    L107:
        r35 = u4.c.h(r18, r14);
        goto L95
    L98:
        u4.c.z(r18, r14);
        goto L95
    L108:
        u4.c.n(r08, r14);
        return new o(r35, r46, r54, r63, r73, r83, r93, r10, r112);
    L110:
        int r09 = u4.c.A(r14);
        PendingIntent r19 = null;
    L112:
        if (r14.dataPosition() >= r09) goto L117;
        int r27 = r14.readInt();
        if (((char) r27) != 1) goto L115;
        r19 = (PendingIntent) u4.c.g(r14, r27, PendingIntent.CREATOR);
        goto L112
    L115:
        u4.c.z(r27, r14);
        goto L112
    L117:
        u4.c.n(r09, r14);
        return new m(r19);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f15535a) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return new SignInConfiguration[r22];
    L7:
        return new C1929a[r22];
    L9:
        return new x1.k[r22];
    L11:
        return new C1823b[r22];
    L13:
        return new C1822a[r22];
    L15:
        return new p[r22];
    L17:
        return new o[r22];
    L19:
        return new m[r22];
    }
}
