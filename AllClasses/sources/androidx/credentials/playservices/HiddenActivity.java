package androidx.credentials.playservices;

import B3.C0091p;
import L2.a;
import L3.c;
import O2.C0373y;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.internal.C0841a;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p000authapi.zbaw;
import com.google.android.gms.internal.p000authapi.zbbg;
import com.google.android.gms.tasks.Task;
import t2.j;
import t2.l;
import t2.r;
import t2.t;
import y1.C1957b;
import y1.C1958c;
import y1.C1959d;

/* loaded from: classes.dex */
public class HiddenActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9148c = 0;

    /* renamed from: a, reason: collision with root package name */
    public ResultReceiver f9149a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9150b;

    public HiddenActivity() {
    }

    public final void a(ResultReceiver r42, String r52, String r6) {
        Bundle r02 = new Bundle();
        r02.putBoolean("FAILURE_RESPONSE", true);
        r02.putString("EXCEPTION_TYPE", r52);
        r02.putString("EXCEPTION_MESSAGE", r6);
        r42.send(f.API_PRIORITY_OTHER, r02);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r42, int r52, Intent r6) {
        super.onActivityResult(r42, r52, r6);
        Bundle r02 = new Bundle();
        r02.putBoolean("FAILURE_RESPONSE", false);
        r02.putInt("ACTIVITY_REQUEST_CODE", r42);
        r02.putParcelable("RESULT_DATA", r6);
        ResultReceiver r43 = this.f9149a;
        if (r43 == null) goto L5;
        r43.send(r52, r02);
    L5:
        this.f9150b = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle r12) {
        final int r02 = 2;
        final int r13 = 3;
        final int r22 = 1;
        super.onCreate(r12);
        final int r32 = 0;
        overridePendingTransition(0, 0);
        String r42 = getIntent().getStringExtra("TYPE");
        ResultReceiver r52 = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f9149a = r52;
        if (r52 != null) goto L5;
        finish();
    L5:
        if (r12 == null) goto L8;
        this.f9150b = r12.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
    L8:
        if (this.f9150b == false) goto L11;
        return;
    L11:
        if (r42 == null) goto L47;
        Task r6 = null;
        switch(r42.hashCode()) {
            case -441061071: goto L40;
            case 15545322: goto L32;
            case 1246634622: goto L24;
            case 1980564212: goto L16;
            default: goto L47;
        };
    L16:
        if (r42.equals("SIGN_IN_INTENT") == false) goto L47;
        j r43 = (j) getIntent().getParcelableExtra("REQUEST_TYPE");
        int r23 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
        if (r43 == null) goto L21;
        r6 = new zbbg(this, new t()).getSignInIntent(r43).addOnSuccessListener(new C1958c(new C1959d(this, r23, 3), 0)).addOnFailureListener(new C1957b(this, r02));
    L21:
        if (r6 != null) goto L49;
        Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
        finish();
        return;
    L49:
        return;
    L24:
        if (r42.equals("CREATE_PASSWORD") == false) goto L47;
        l r03 = (l) getIntent().getParcelableExtra("REQUEST_TYPE");
        int r14 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
        if (r03 == null) goto L29;
        r6 = new zbaw(this, new r()).savePassword(r03).addOnSuccessListener(new C0091p(new C1959d(this, r14, 1), 29)).addOnFailureListener(new C1957b(this, r22));
    L29:
        if (r6 != null) goto L51;
        Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
        finish();
        return;
    L51:
        return;
    L32:
        if (r42.equals("CREATE_PUBLIC_KEY_CREDENTIAL") == false) goto L47;
        C0373y r15 = (C0373y) getIntent().getParcelableExtra("REQUEST_TYPE");
        int r24 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
        if (r15 == null) goto L37;
        int r44 = a.f3517a;
        d r9 = e.j;
        C0841a r53 = new C0841a();
        Looper r62 = getMainLooper();
        I.h(r62, "Looper must not be null.");
        com.google.android.gms.common.api.l r10 = new com.google.android.gms.common.api.l(r53, r62);
        N2.a r45 = new N2.a(this, this, N2.a.f4128a, r9, r10);
        A r54 = B.a();
        r54.f10170a = new c(r45, r15);
        r54.f10173d = 5407;
        r6 = r45.doRead(r54.a()).addOnSuccessListener(new C0091p(new C1959d(this, r24, 2), 28)).addOnFailureListener(new C1957b(this, r32));
    L37:
        if (r6 != null) goto L53;
        Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
        finish();
        return;
    L53:
        return;
    L40:
        if (r42.equals("BEGIN_SIGN_IN") == false) goto L47;
        t2.f r04 = (t2.f) getIntent().getParcelableExtra("REQUEST_TYPE");
        int r46 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
        if (r04 == null) goto L45;
        r6 = new zbbg(this, new t()).beginSignIn(r04).addOnSuccessListener(new C1958c(new C1959d(this, r46, 0), 1)).addOnFailureListener(new C1957b(this, r13));
    L45:
        if (r6 != null) goto L55;
        Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
        finish();
        return;
    L55:
        return;
    L47:
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        kotlin.jvm.internal.l.g(r32, "outState");
        r32.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f9150b);
        super.onSaveInstanceState(r32);
    }
}
