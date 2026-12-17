package f0;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* loaded from: classes.dex */
public final class e extends AutofillManager$AutofillCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final e f11891a = null;

    static {
        f11891a = new e();
    }

    public final void a(a r12) {
        com.mapbox.common.location.e.x(r12.f11888c, this);
    }

    public final void b(a r12) {
        com.mapbox.common.location.e.q(r12.f11888c, this);
    }

    public final void onAutofillEvent(View r12, int r22, int r32) {
        super.onAutofillEvent(r12, r22, r32);
        if (r32 != 1) goto L5;
        String r13 = "Autofill popup was shown.";
    L12:
        Log.d("Autofill Status", r13);
        return;
    L5:
        if (r32 != 2) goto L7;
        r13 = "Autofill popup was hidden.";
        goto L12
    L7:
        if (r32 == 3) goto L9;
        r13 = "Unknown status event.";
        goto L12
    L9:
        r13 = "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account";
        goto L12
    }
}
