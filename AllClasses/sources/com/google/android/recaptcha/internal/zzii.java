package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Map;
import o5.C1507g;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class zzii implements zzih {
    private final Context zza;
    private final Map zzb;

    public zzii(Context r9) {
        this.zza = r9;
        this.zzb = AbstractC1557w.Z(new C1507g[]{new C1507g(2, Context.ACTIVITY_SERVICE), new C1507g(3, Context.TELEPHONY_SERVICE), new C1507g(4, Context.INPUT_METHOD_SERVICE), new C1507g(5, Context.AUDIO_SERVICE)});
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] r12) {
        return zzie.zza(this, r12);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... r42) {
        Object r43 = r42[0];
        if (true == (r43 instanceof Integer)) goto L5;
        r43 = null;
    L5:
        Integer r44 = (Integer) r43;
        if (r44 == null) goto L14;
        Object r45 = this.zzb.get(Integer.valueOf(r44.intValue()));
        if (r45 == null) goto L12;
        return this.zza.getSystemService((String) r45);
    L12:
        throw new zzce(4, 4, null);
    L14:
        throw new zzce(4, 5, null);
    }
}
