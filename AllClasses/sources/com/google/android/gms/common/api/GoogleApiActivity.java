package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.base.zau;

/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f10154b = 0;

    /* renamed from: a, reason: collision with root package name */
    public int f10155a;

    public GoogleApiActivity() {
        this.f10155a = 0;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r42, int r52, Intent r6) {
        super.onActivityResult(r42, r52, r6);
        if (r42 != 1) goto L13;
        boolean r43 = getIntent().getBooleanExtra("notify_manager", true);
        this.f10155a = 0;
        setResult(r52, r6);
        if (r43 == false) goto L15;
        C0849i r44 = C0849i.g(this);
        if (r52 == (-1)) goto L11;
        if (r52 != 0) goto L15;
        r44.i(new com.google.android.gms.common.a(13, null), getIntent().getIntExtra("failing_client_id", -1));
        goto L15
    L11:
        zau r45 = r44.f10274n;
        r45.sendMessage(r45.obtainMessage(3));
    L15:
        finish();
        return;
    L13:
        if (r42 != 2) goto L15;
        this.f10155a = 0;
        setResult(r52, r6);
        goto L15
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r12) {
        this.f10155a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle r11) {
        super.onCreate(r11);
        if (r11 == null) goto L6;
        this.f10155a = r11.getInt("resolution");
    L6:
        if (this.f10155a == 1) goto L35;
        Bundle r112 = getIntent().getExtras();
        if (r112 != null) goto L10;
        Log.e("GoogleApiActivity", "Activity started without extras");
        finish();
        return;
    L10:
        PendingIntent r22 = (PendingIntent) r112.get("pending_intent");
        Integer r32 = (Integer) r112.get("error_code");
        if (r22 != null) goto L15;
        if (r32 != null) goto L15;
        Log.e("GoogleApiActivity", "Activity started without resolution");
        finish();
        return;
    L15:
        if (r22 != null) goto L33;
        I.g(r32);
        int r113 = r32.intValue();
        GoogleApiAvailability.getInstance().showErrorDialogFragment(this, r113, 2, this);
        this.f10155a = 1;
        return;
    L33:
        startIntentSenderForResult(r22.getIntentSender(), 1, null, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L18 ActivityNotFoundException -> L20
        this.f10155a = 1;     // Catch: IntentSender.SendIntentException -> L18 ActivityNotFoundException -> L20
    L40:
        return;
    L20:
        e = move-exception;
        if (r112.getBoolean("notify_manager", true) == false) goto L26;
        C0849i.g(this).i(new com.google.android.gms.common.a(22, null), getIntent().getIntExtra("failing_client_id", -1));
    L30:
        this.f10155a = 1;
        finish();
        return;
    L26:
        String r114 = f5.f.s("Activity not found while launching ", r22.toString(), ".");
        if (Build.FINGERPRINT.contains("generic") == false) goto L29;
        r114 = r114.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
    L29:
        Log.e("GoogleApiActivity", r114, e);
    L18:
        e = move-exception;
        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
        finish();
        return;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        r32.putInt("resolution", this.f10155a);
        super.onSaveInstanceState(r32);
    }
}
