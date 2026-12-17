package C2;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.AbstractC0838a;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.common.internal.C0889y;
import com.google.android.gms.internal.auth.zzam;
import com.google.android.gms.internal.auth.zzbe;
import com.google.android.gms.internal.p000authapi.zbo;
import com.google.android.gms.internal.p001authapiphone.zzw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q2.C1570a;
import q2.C1573d;
import u.AbstractC1756i;
import x2.C1933e;
import z2.C1988c;

/* loaded from: classes.dex */
public final class g extends AbstractC0838a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f899a;

    public /* synthetic */ g(int r12) {
        this.f899a = r12;
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public com.google.android.gms.common.api.g buildClient(Context r15, Looper r16, C0874i r17, Object r18, n r19, o r20) {
        switch(this.f899a) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L7;
            default: goto L5;
        };
    L10:
        com.google.android.gms.common.api.d r12 = (com.google.android.gms.common.api.d) r18;
        return new zzam(r15, r16, r17, r19, r20);
    L14:
        T2.a r13 = (T2.a) r18;
        r17.getClass();
        Integer r22 = r17.g;
        Bundle r6 = new Bundle();
        r6.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
        if (r22 == null) goto L17;
        r6.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", r22.intValue());
    L17:
        r6.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        r6.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        r6.putString("com.google.android.gms.signin.internal.serverClientId", null);
        r6.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        r6.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        r6.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        r6.putString("com.google.android.gms.signin.internal.logSessionId", null);
        r6.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return new U2.a(r15, r16, r17, r6, r19, r20);
    L5:
        return super.buildClient(r15, r16, r17, r18, r19, r20);
    L7:
        return new C1933e(r15, r16, r17, (GoogleSignInOptions) r18, r19, r20);
    L9:
        return new zbo(r15, r16, r17, (C1570a) r18, r19, r20);
    L13:
        throw AbstractC1756i.d(r18);
    }

    @Override // com.google.android.gms.common.api.f
    public List getImpliedScopes(Object r22) {
        switch(this.f899a) {
            case 5: goto L6;
            default: goto L5;
        };
    L6:
        GoogleSignInOptions r23 = (GoogleSignInOptions) r22;
        if (r23 != null) goto L10;
        return Collections.emptyList();
    L10:
        return new ArrayList(r23.f10126b);
    L5:
        return super.getImpliedScopes(r22);
    }

    @Override // com.google.android.gms.common.api.AbstractC0838a
    public com.google.android.gms.common.api.g buildClient(Context r8, Looper r9, C0874i r10, Object r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        switch(this.f899a) {
            case 0: goto L12;
            case 6: goto L11;
            case 7: goto L8;
            case 8: goto L7;
            default: goto L5;
        };
    L8:
        com.google.android.gms.common.api.d r112 = (com.google.android.gms.common.api.d) r11;
        return new zzw(r8, r9, r10, r12, r13);
    L12:
        com.google.android.gms.common.api.d r113 = (com.google.android.gms.common.api.d) r11;
        return new j(r8, r9, 308, r10, r12, r13);
    L5:
        return super.buildClient(r8, r9, r10, r11, r12, r13);
    L7:
        return new C1988c(r8, r9, r10, (C0889y) r11, r12, r13);
    L11:
        return new zzbe(r8, r9, r10, (C1573d) r11, r12, r13);
    }
}
