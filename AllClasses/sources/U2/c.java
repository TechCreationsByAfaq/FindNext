package U2;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.Y;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;

/* loaded from: classes.dex */
public abstract class c extends zab {
    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int r22, Parcel r32, Parcel r42, int r52) {
        switch(r22) {
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L3;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        e r23 = (e) zac.zaa(r32, e.CREATOR);
        zac.zab(r32);
    L11:
        r42.writeNoException();
        return true;
    L6:
        g r24 = (g) zac.zaa(r32, g.CREATOR);
        zac.zab(r32);
        Y r33 = (Y) this;
        k0 r53 = new k0(3, r33, r24);
        r33.f10226b.post(r53);
        goto L11
    L7:
        Status r25 = (Status) zac.zaa(r32, Status.CREATOR);
        GoogleSignInAccount r26 = (GoogleSignInAccount) zac.zaa(r32, GoogleSignInAccount.CREATOR);
        zac.zab(r32);
        goto L11
    L8:
        Status r27 = (Status) zac.zaa(r32, Status.CREATOR);
        zac.zab(r32);
        goto L11
    L9:
        Status r28 = (Status) zac.zaa(r32, Status.CREATOR);
        zac.zab(r32);
        goto L11
    L10:
        com.google.android.gms.common.a r29 = (com.google.android.gms.common.a) zac.zaa(r32, com.google.android.gms.common.a.CREATOR);
        b r210 = (b) zac.zaa(r32, b.CREATOR);
        zac.zab(r32);
        goto L11
    }
}
