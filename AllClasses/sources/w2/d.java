package w2;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import x2.C1929a;

/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16353a;

    public /* synthetic */ d(int r12) {
        this.f16353a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r22) {
        switch(this.f16353a) {
            case 0: goto L37;
            case 1: goto L19;
            default: goto L4;
        };
    L4:
        int r23 = u4.c.A(r22);
        String r32 = "";
        GoogleSignInAccount r52 = null;
        String r42 = "";
    L6:
        if (r22.dataPosition() >= r23) goto L17;
        int r6 = r22.readInt();
        char r7 = (char) r6;
        if (r7 != 4) goto L10;
        r32 = u4.c.h(r6, r22);
        goto L6
    L10:
        if (r7 != 7) goto L12;
        r52 = (GoogleSignInAccount) u4.c.g(r22, r6, GoogleSignInAccount.CREATOR);
        goto L6
    L12:
        if (r7 != '\b') goto L13;
        r42 = u4.c.h(r6, r22);
        goto L6
    L13:
        u4.c.z(r6, r22);
        goto L6
    L17:
        u4.c.n(r23, r22);
        return new SignInAccount(r32, r52, r42);
    L19:
        int r24 = u4.c.A(r22);
        ArrayList r33 = null;
        ArrayList r72 = null;
        Account r8 = null;
        String r12 = null;
        String r13 = null;
        String r15 = null;
        int r62 = 0;
        boolean r9 = false;
        boolean r10 = false;
        boolean r11 = false;
    L21:
        if (r22.dataPosition() >= r24) goto L35;
        int r43 = r22.readInt();
        switch(((char) r43)) {
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L31;
            case 5: goto L30;
            case 6: goto L29;
            case 7: goto L28;
            case 8: goto L27;
            case 9: goto L26;
            case 10: goto L25;
            default: goto L24;
        };
    L25:
        r15 = u4.c.h(r43, r22);
        goto L21
    L26:
        r33 = u4.c.l(r22, r43, C1929a.CREATOR);
        goto L21
    L27:
        r13 = u4.c.h(r43, r22);
        goto L21
    L28:
        r12 = u4.c.h(r43, r22);
        goto L21
    L29:
        r11 = u4.c.p(r43, r22);
        goto L21
    L30:
        r10 = u4.c.p(r43, r22);
        goto L21
    L31:
        r9 = u4.c.p(r43, r22);
        goto L21
    L32:
        r8 = (Account) u4.c.g(r22, r43, Account.CREATOR);
        goto L21
    L33:
        r72 = u4.c.l(r22, r43, Scope.CREATOR);
        goto L21
    L34:
        r62 = u4.c.u(r43, r22);
        goto L21
    L24:
        u4.c.z(r43, r22);
        goto L21
    L35:
        u4.c.n(r24, r22);
        return new GoogleSignInOptions(r62, r72, r8, r9, r10, r11, r12, r13, GoogleSignInOptions.d(r33), r15);
    L37:
        int r25 = u4.c.A(r22);
        String r92 = null;
        String r102 = null;
        String r112 = null;
        String r122 = null;
        Uri r132 = null;
        String r14 = null;
        String r17 = null;
        ArrayList r18 = null;
        String r19 = null;
        String r20 = null;
        long r152 = 0;
        int r82 = 0;
    L39:
        if (r22.dataPosition() >= r25) goto L55;
        int r34 = r22.readInt();
        switch(((char) r34)) {
            case 1: goto L54;
            case 2: goto L53;
            case 3: goto L52;
            case 4: goto L51;
            case 5: goto L50;
            case 6: goto L49;
            case 7: goto L48;
            case 8: goto L47;
            case 9: goto L46;
            case 10: goto L45;
            case 11: goto L44;
            case 12: goto L43;
            default: goto L42;
        };
    L43:
        r20 = u4.c.h(r34, r22);
        goto L39
    L44:
        r19 = u4.c.h(r34, r22);
        goto L39
    L45:
        r18 = u4.c.l(r22, r34, Scope.CREATOR);
        goto L39
    L46:
        r17 = u4.c.h(r34, r22);
        goto L39
    L47:
        r152 = u4.c.w(r34, r22);
        goto L39
    L48:
        r14 = u4.c.h(r34, r22);
        goto L39
    L49:
        r132 = (Uri) u4.c.g(r22, r34, Uri.CREATOR);
        goto L39
    L50:
        r122 = u4.c.h(r34, r22);
        goto L39
    L51:
        r112 = u4.c.h(r34, r22);
        goto L39
    L52:
        r102 = u4.c.h(r34, r22);
        goto L39
    L53:
        r92 = u4.c.h(r34, r22);
        goto L39
    L54:
        r82 = u4.c.u(r34, r22);
        goto L39
    L42:
        u4.c.z(r34, r22);
        goto L39
    L55:
        u4.c.n(r25, r22);
        return new GoogleSignInAccount(r82, r92, r102, r112, r122, r132, r14, r152, r17, r18, r19, r20);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r22) {
        switch(this.f16353a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new SignInAccount[r22];
    L7:
        return new GoogleSignInOptions[r22];
    L9:
        return new GoogleSignInAccount[r22];
    }
}
