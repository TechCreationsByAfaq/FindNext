package com.google.android.recaptcha.internal;

import I2.b;
import K2.h;
import L5.C0316u;
import L5.F;
import L5.H0;
import L5.InterfaceC0315t;
import android.app.Application;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import o5.C1514n;
import o5.InterfaceC1505e;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzja extends zze {
    public InterfaceC0315t zza;
    public zzfo zzb;
    private final zzek zzc;
    private final Map zzd;
    private final Map zze;
    private zzsc zzf;
    private final zzcb zzg;
    private final zzjh zzh;
    private final zzij zzi;
    private final zzek zzj;
    private final InterfaceC1505e zzk;
    private final InterfaceC1505e zzl;
    private final InterfaceC1505e zzm;
    private final InterfaceC1505e zzn;
    private final InterfaceC1505e zzo;
    private zzen zzp;
    private final zzbi zzq;

    public zzja(zzek r22, zzbi r32) {
        this.zzc = r22;
        this.zzq = r32;
        this.zzd = zzjb.zza();
        this.zze = new LinkedHashMap();
        this.zzg = new zzcb(zzje.zza);
        this.zzh = zzjh.zzc();
        this.zzi = new zzij(this);
        zzek r33 = r22.zza();
        r33.zzc(r22.zzd());
        this.zzj = r33;
        int r23 = zzav.zza;
        this.zzk = b.L(zzis.zza);
        this.zzl = b.L(zzit.zza);
        this.zzm = b.L(zziu.zza);
        this.zzn = b.L(zziv.zza);
        this.zzo = b.L(zziw.zza);
    }

    public static final /* synthetic */ void zzB(zzja r02, zzen r12) {
        r02.zzp = null;
    }

    private final Application zzD() {
        return (Application) this.zzo.getValue();
    }

    private final Object zzE(zzsc r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzim) == false) goto L7;
        zzim r02 = (zzim) r6;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        zzja r53 = r02.zzd;
        h.R(r62);     // Catch: zzbd -> L14
    L23:
        F.x(r53.zzq.zzb(), null, new zzin(r53, (String) r62, null), 3);     // Catch: zzbd -> L14
    L29:
        return C1514n.f14137a;
    L14:
        zzbd e6 = e;
    L27:
        ((C0316u) r53.zzA()).X(e6);
        goto L29
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        h.R(r62);
        zzff r63 = (zzff) this.zzn.getValue();     // Catch: zzbd -> L25
        zzek r23 = this.zzj;     // Catch: zzbd -> L25
        r02.zzd = this;     // Catch: zzbd -> L25
        r02.zzc = 1;     // Catch: zzbd -> L25
        r62 = r63.zzd(r52, r23, r02);     // Catch: zzbd -> L25
        if (r62 != r13) goto L22;
        return r13;
    L22:
        r53 = this;
    L25:
        e = move-exception;
        e6 = e;
        r53 = this;
    L7:
        r02 = new zzim(this, r6);
        goto L8
    }

    private final Object zzF(String r9, InterfaceC1690d r10) {
        if ((r10 instanceof zzio) == false) goto L7;
        zzio r02 = (zzio) r10;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        String r92 = r02.zzf;
        String r14 = r02.zze;
        zzja r03 = r02.zzd;
        h.R(r102);     // Catch: Exception -> L14
        String r32 = r92;
        String r42 = r14;
    L22:
        ((WebView) r102).loadDataWithBaseURL(r32, r42, "text/html", "utf-8", null);     // Catch: Exception -> L14
    L32:
        return C1514n.f14137a;
    L14:
        e = e;
    L27:
        zzbd r103 = new zzbd(zzbb.zzb, zzba.zzU, e.getMessage());
        zzen r93 = r03.zzp;
        if (r93 == null) goto L30;
        r93.zzb(r103);
    L30:
        r03.zzp = null;
        ((C0316u) r03.zzA()).X(r103);
        goto L32
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        h.R(r102);
        this.zzp = this.zzj.zzf(26);
        String r104 = ((zzbr) this.zzl.getValue()).zza();     // Catch: Exception -> L25
        r02.zzd = this;     // Catch: Exception -> L25
        r02.zze = r9;     // Catch: Exception -> L25
        r02.zzf = r104;     // Catch: Exception -> L25
        r02.zzc = 1;     // Catch: Exception -> L25
        Object r04 = zzw(r02);     // Catch: Exception -> L25
        if (r04 == r13) goto L24;
        r42 = r9;
        r32 = r104;
        r102 = r04;
        r03 = this;
        goto L22
    L24:
        return r13;
    L25:
        e = e;
        r03 = this;
    L7:
        r02 = new zzio(this, r10);
        goto L8
    }

    private final Object zzG(String r10, InterfaceC1690d r11) {
        if ((r11 instanceof zzix) == false) goto L7;
        zzix r32 = (zzix) r11;
        int r42 = r32.zzc;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L7;
        r32.zzc = r42 - Integer.MIN_VALUE;
    L8:
        Object r112 = r32.zza;
        EnumC1740a r43 = EnumC1740a.f15587a;
        int r52 = r32.zzc;
        C1514n r6 = C1514n.f14137a;
        if (r52 == 0) goto L16;
        if (r52 == 1) goto L15;
        if (r52 != 2) goto L14;
        r10 = r32.zze;
        zzja r12 = r32.zzd;
        h.R(r112);
    L25:
        r12.zza = F.a();
        zzek r113 = r12.zzj;
        r113.zzc(r10);
        F.x(r12.zzq.zza(), null, new zziz(r12, r113.zzf(42), null), 3);
        return r6;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r10 = r32.zze;
        r12 = r32.zzd;
        h.R(r112);
    L20:
        if (((Boolean) r112).booleanValue() == false) goto L22;
        return r6;
    L22:
        zzcb r114 = r12.zzg;
        zzje r53 = zzje.zzb;
        r32.zzd = r12;
        r32.zze = r10;
        r32.zzc = 2;
        if (r114.zzc(r53, r32) != r43) goto L25;
    L27:
        return r43;
    L16:
        h.R(r112);
        zzcb r115 = this.zzg;
        zzje[] r54 = {zzje.zzd, zzje.zzc, zzje.zzb};
        r32.zzd = this;
        r32.zze = r10;
        r32.zzc = 1;
        r112 = r115.zzb(r54, r32);
        if (r112 == r43) goto L27;
        r12 = this;
    L7:
        r32 = new zzix(this, r11);
        goto L8
    }

    public static final /* synthetic */ zzek zzn(zzja r02) {
        return r02.zzj;
    }

    public static final /* synthetic */ zzen zzo(zzja r02) {
        return r02.zzp;
    }

    public static final /* synthetic */ zzfk zzp(zzja r02) {
        return (zzfk) r02.zzm.getValue();
    }

    public static final /* synthetic */ zzjh zzr(zzja r02) {
        return r02.zzh;
    }

    public static final /* synthetic */ zzsc zzs(zzja r02) {
        return r02.zzf;
    }

    public static final /* synthetic */ Object zzt(zzja r02, zzsc r12, InterfaceC1690d r22) {
        return r02.zzE(r12, r22);
    }

    public static final /* synthetic */ Object zzu(zzja r02, String r12, InterfaceC1690d r22) {
        return r02.zzF(r12, r22);
    }

    public static final /* synthetic */ Object zzv(zzja r02, String r12, InterfaceC1690d r22) {
        return r02.zzG(null, r22);
    }

    public static final /* synthetic */ Map zzy(zzja r02) {
        return r02.zzd;
    }

    public static final /* synthetic */ Map zzz(zzja r02) {
        return r02.zze;
    }

    public final InterfaceC0315t zzA() {
        InterfaceC0315t r02 = this.zza;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return null;
    }

    public final zzft zzC(zzsc r32, zzcg r42, WebView r52) {
        zzfw r12 = new zzfw(r52, this.zzq.zzb());
        zzhy r53 = new zzhy();
        r53.zzb(AbstractC1545k.K0(r32.zzP()));
        zzgf r33 = new zzgf(r12, r42, new zzbo());
        zzhz r02 = new zzhz(r53, new zzhw());
        r33.zze(3, zzD());
        r33.zze(5, zzig.zza());
        r33.zze(6, new zzia(zzD()));
        r33.zze(7, new zzic());
        r33.zze(8, new zzii(zzD()));
        r33.zze(9, new zzid(zzD()));
        r33.zze(10, new zzib(zzD()));
        return new zzft(this.zzq.zzd(), r33, r02, zzfn.zza());
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zza(String r22) {
        zzek r02 = this.zzc;
        r02.zzc(r22);
        return r02.zzf(33);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zzb() {
        zzek r02 = this.zzc;
        r02.zzc(r02.zzd());
        return r02.zzf(32);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(String r12, InterfaceC1690d r22) {
        zzsh r23 = zzsi.zzf();
        r23.zze(r12);
        return r23.zzi();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.recaptcha.internal.zzja] */
    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzf(String r11, InterfaceC1690d r12) {
        if ((r12 instanceof zzip) == false) goto L7;
        zzip r02 = (zzip) r12;
        int r13 = r02.zzc;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.zza;
        EnumC1740a r14 = EnumC1740a.f15587a;
        ?? r22 = r02.zzc;
        if (r22 == 0) goto L30;
        if (r22 == 1) goto L29;
        if (r22 == 2) goto L28;
        if (r22 == 3) goto L27;
        if (r22 == 4) goto L22;
        if (r22 != 5) goto L21;
        r11 = r02.zze;
        zzja r03 = r02.zzd;
        h.R(r122);     // Catch: Exception -> L18
    L50:
        zzsi r123 = (zzsi) r122;     // Catch: Exception -> L18
        zzsh r15 = zzsi.zzf();     // Catch: Exception -> L18
        r15.zze(r11);     // Catch: Exception -> L18
        zzsl r23 = zzsm.zzf();     // Catch: Exception -> L18
        r23.zze(r123.zzl());     // Catch: Exception -> L18
        r15.zzq(r23);     // Catch: Exception -> L18
        zzsj r24 = zzsk.zzf();     // Catch: Exception -> L18
        r24.zze(r123.zzj());     // Catch: Exception -> L18
        r24.zzf(r123.zzM());     // Catch: Exception -> L18
        r15.zzr(r24);     // Catch: Exception -> L18
        return r15.zzi();
    L18:
        e = e;
    L53:
        zzbd r124 = zzf.zza(e, new zzbd(zzbb.zzb, zzba.zzW, e.getMessage()));
        InterfaceC0315t r112 = (InterfaceC0315t) r03.zze.remove(r11);
        if (r112 == null) goto L57;
        ((C0316u) r112).X(r124);
    L57:
        return h.s(r124);
    L21:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L22:
        r11 = r02.zze;
        zzja r25 = r02.zzd;
        h.R(r122);     // Catch: Exception -> L25
        r22 = r25;
    L47:
        C0316u r125 = F.a();     // Catch: Exception -> L25
        r22.zze.put(r11, r125);     // Catch: Exception -> L25
        zztp r6 = zztq.zzf();     // Catch: Exception -> L25
        r6.zze(r11);     // Catch: Exception -> L25
        byte[] r62 = ((zztq) r6.zzi()).zzd();     // Catch: Exception -> L25
        String r63 = zzkh.zzh().zzi(r62, 0, r62.length);     // Catch: Exception -> L25
        F.x(r22.zzq.zzb(), null, new zziq(r22, r63, null), 3);     // Catch: Exception -> L25
        r02.zzd = r22;     // Catch: Exception -> L25
        r02.zze = r11;     // Catch: Exception -> L25
        r02.zzc = 5;     // Catch: Exception -> L25
        r122 = r125.p(r02);     // Catch: Exception -> L25
        if (r122 == r14) goto L52;
        r03 = r22;
    L52:
        return r14;
    L27:
        r11 = r02.zze;
        zzja r26 = r02.zzd;
        h.R(r122);
        zzja r27 = r26;
    L45:
        InterfaceC0315t r126 = r27.zzA();     // Catch: Exception -> L25
        r02.zzd = r27;     // Catch: Exception -> L25
        r02.zze = r11;     // Catch: Exception -> L25
        r02.zzc = 4;     // Catch: Exception -> L25
        r22 = r27;
        if (((C0316u) r126).p(r02) == r14) goto L52;
    L28:
        r11 = r02.zze;
        zzja r28 = r02.zzd;
        h.R(r122);
        zzja r29 = r28;
    L39:
        r27 = r29;
        if (((Boolean) r122).booleanValue() == true) goto L45;
        r02.zzd = r29;
        r02.zze = r11;
        r02.zzc = 3;
        Object r127 = r29.zzG(r11, r02);
        r27 = r29;
        if (r127 != r14) goto L45;
        return r14;
    L29:
        r11 = r02.zze;
        zzja r210 = r02.zzd;
        h.R(r122);
        zzja r211 = r210;
    L34:
        if (((Boolean) r122).booleanValue() == true) goto L36;
        zzcb r128 = r211.zzg;
        zzje r8 = zzje.zzc;
        r02.zzd = r211;
        r02.zze = r11;
        r02.zzc = 2;
        r122 = r128.zza(r8, r02);
        r29 = r211;
        if (r122 != r14) goto L39;
    L58:
        return r14;
    L36:
        return h.s(new zzbd(zzbb.zzb, zzba.zzav, null));
    L30:
        h.R(r122);
        zzcb r129 = this.zzg;
        zzje r212 = zzje.zzd;
        r02.zzd = this;
        r02.zze = r11;
        r02.zzc = 1;
        r122 = r129.zza(r212, r02);
        if (r122 == r14) goto L58;
        r211 = this;
    L25:
        e = e;
        r03 = r22;
    L7:
        r02 = new zzip(this, r12);
        goto L8
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzg(zzbd r22, InterfaceC1690d r32) {
        if (l.c(r22.zza(), zzba.zzb) == false) goto L9;
        zzen r33 = this.zzp;
        if (r33 == null) goto L7;
        r33.zzb(r22);
    L7:
        this.zzp = null;
    L9:
        return C1514n.f14137a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzh(zzsc r6, InterfaceC1690d r7) {
        if ((r7 instanceof zzir) == false) goto L7;
        zzir r02 = (zzir) r7;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        h.R(r72);
    L26:
        return C1514n.f14137a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        h.R(r72);
    L31:
        return h.s(new zzbd(zzbb.zzb, zzba.zzav, null));
    L16:
        h.R(r72);
        if (r6.zzT() == true) goto L19;
    L27:
        zzcb r62 = this.zzg;
        zzje r73 = zzje.zzd;
        r02.zzc = 1;
        if (r62.zzc(r73, r02) != r13) goto L31;
    L29:
        return r13;
    L19:
        if (r6.zzR() == false) goto L27;
        if (r6.zzQ() == false) goto L27;
        this.zzf = r6;
        String r63 = this.zzc.zzd();
        r02.zzc = 2;
        if (zzG(r63, r02) == r13) goto L29;
    L7:
        r02 = new zzir(this, r7);
        goto L8
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzi(String r12, long r22, Exception r42, InterfaceC1690d r52) {
        r42.getMessage();
        InterfaceC0315t r13 = (InterfaceC0315t) this.zze.remove(r12);
        if (r13 == null) goto L6;
        ((C0316u) r13).X(r42);
    L6:
        return C1514n.f14137a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzj(Exception r42, InterfaceC1690d r52) {
        Long r53 = this.zzi.zza();
        if ((r42 instanceof H0) == false) goto L8;
        if (r53 != null) goto L8;
        return new zzbd(zzbb.zzc, zzba.zzH, null);
    L8:
        return zzf.zza(r42, new zzbd(zzbb.zzb, zzba.zzV, r42.getMessage()));
    }

    public final zzcb zzm() {
        return this.zzg;
    }

    public final zzij zzq() {
        return this.zzi;
    }

    public final Object zzw(InterfaceC1690d r6) {
        zzjd r02 = (zzjd) this.zzk.getValue();
        Application r12 = zzD();
        return F.G(this.zzq.zzb().d(), new zzjc(r02, r12, null), r6);
    }

    public final Object zzx(InterfaceC1690d r42) {
        Object r43 = F.G(this.zzq.zzb().d(), new zzil(this, null), r42);
        if (r43 != EnumC1740a.f15587a) goto L6;
        return r43;
    L6:
        return C1514n.f14137a;
    }
}
