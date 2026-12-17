package com.google.android.play.core.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
public class PlayCoreDialogWrapperActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public ResultReceiver f10517a;

    public PlayCoreDialogWrapperActivity() {
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r12, int r22, Intent r32) {
        super.onActivityResult(r12, r22, r32);
        if (r12 != 0) goto L11;
        ResultReceiver r13 = this.f10517a;
        if (r13 == null) goto L11;
        if (r22 != (-1)) goto L9;
        r13.send(1, new Bundle());
        goto L11
    L9:
        if (r22 != 0) goto L11;
        r13.send(2, new Bundle());
    L11:
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle r11) {
        int r02 = getIntent().getIntExtra("window_flags", 0);
        if (r02 == 0) goto L6;
        getWindow().getDecorView().setSystemUiVisibility(r02);
        Intent r22 = new Intent();
        r22.putExtra("window_flags", r02);
    L5:
        Intent r6 = r22;
        super.onCreate(r11);
        if (r11 != null) goto L24;
        this.f10517a = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
        Bundle r112 = getIntent().getExtras();
        if (r112 != null) goto L26;
        ResultReceiver r113 = this.f10517a;
        if (r113 == null) goto L14;
        r113.send(3, new Bundle());
    L14:
        finish();
        return;
    L26:
        startIntentSenderForResult(((PendingIntent) r112.get("confirmation_intent")).getIntentSender(), 0, r6, 0, 0, 0);     // Catch: IntentSender.SendIntentException -> L19
        return;
    L19:
        ResultReceiver r114 = this.f10517a;
        if (r114 == null) goto L22;
        r114.send(3, new Bundle());
    L22:
        finish();
        return;
    L24:
        this.f10517a = (ResultReceiver) r11.getParcelable("result_receiver");
        return;
    L6:
        r22 = null;
        goto L5
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle r32) {
        r32.putParcelable("result_receiver", this.f10517a);
    }
}
