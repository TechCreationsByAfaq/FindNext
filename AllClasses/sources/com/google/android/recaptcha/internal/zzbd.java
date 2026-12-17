package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import java.util.Map;
import kotlin.jvm.internal.l;
import o5.C1507g;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class zzbd extends Exception {
    public static final /* synthetic */ int zza = 0;
    private static final Map zzb = null;
    private final zzbb zzc;
    private final zzba zzd;
    private final String zze;
    private final Map zzf;

    static {
        C1507g r22 = new C1507g(zztv.zzc, new zzbd(zzbb.zzc, zzba.zzd, null));
        zztv r02 = zztv.zzd;
        zzbb r32 = zzbb.zzb;
        zzb = AbstractC1557w.Z(new C1507g[]{r22, new C1507g(r02, new zzbd(r32, zzba.zzc, null)), new C1507g(zztv.zze, new zzbd(zzbb.zzd, zzba.zze, null)), new C1507g(zztv.zzf, new zzbd(zzbb.zze, zzba.zzf, null)), new C1507g(zztv.zzi, new zzbd(zzbb.zzf, zzba.zzg, null)), new C1507g(zztv.zzh, new zzbd(zzbb.zzg, zzba.zzh, null)), new C1507g(zztv.zzj, new zzbd(r32, zzba.zzj, null))});
    }

    public zzbd(zzbb r11, zzba r12, String r13) {
        this.zzc = r11;
        this.zzd = r12;
        this.zze = r13;
        zzbb r112 = zzbb.zzc;
        RecaptchaErrorCode r132 = RecaptchaErrorCode.NETWORK_ERROR;
        this.zzf = AbstractC1557w.Z(new C1507g[]{new C1507g(r112, new RecaptchaException(r132, null, 2, null)), new C1507g(zzbb.zzh, new RecaptchaException(r132, null, 2, null)), new C1507g(zzbb.zzi, new RecaptchaException(r132, null, 2, null)), new C1507g(zzbb.zzd, new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, null, 2, null)), new C1507g(zzbb.zze, new RecaptchaException(RecaptchaErrorCode.INVALID_KEYTYPE, null, 2, null)), new C1507g(zzbb.zzf, new RecaptchaException(RecaptchaErrorCode.INVALID_PACKAGE_NAME, null, 2, null)), new C1507g(zzbb.zzg, new RecaptchaException(RecaptchaErrorCode.INVALID_ACTION, null, 2, null)), new C1507g(zzbb.zzb, new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null)), new C1507g(zzbb.zzj, new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null))});
    }

    public static final /* synthetic */ Map zze() {
        return zzb;
    }

    public final zzba zza() {
        return this.zzd;
    }

    public final zzbb zzb() {
        return this.zzc;
    }

    public final RecaptchaException zzc() {
        zzba r02 = this.zzd;
        if (l.c(r02, zzba.zzI) == false) goto L6;
        return new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null);
    L6:
        if (l.c(r02, zzba.zzao) == true) goto L13;
        RecaptchaException r03 = (RecaptchaException) this.zzf.get(this.zzc);
        if (r03 == null) goto L11;
        return r03;
    L11:
        return new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null);
    L13:
        return new RecaptchaException(RecaptchaErrorCode.NO_NETWORK_FOUND, null, 2, null);
    }

    public final String zzd() {
        return this.zze;
    }
}
