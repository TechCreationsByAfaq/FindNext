package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.f;
import java.util.List;

/* loaded from: classes.dex */
final class zzlj implements zzov {
    private final zzli zza;
    private int zzb;
    private int zzc;
    private int zzd;

    private zzlj(zzli r22) {
        this.zzd = 0;
        byte[] r02 = zznl.zzb;
        this.zza = r22;
        r22.zzc = this;
    }

    private final void zzP(Object r32, zzow r42, zzmo r52) {
        int r02 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        r42.zzh(r32, this, r52);     // Catch: Throwable -> L9
        if (this.zzb != this.zzc) goto L8;
        this.zzc = r02;
        return;
    L8:
        throw new zznn("Failed to parse the message.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.zzc = r02;
        throw th;
    }

    private final void zzQ(Object r52, zzow r6, zzmo r7) {
        zzli r02 = this.zza;
        int r12 = r02.zzn();
        if (r02.zza >= r02.zzb) goto L7;
        int r03 = r02.zze(r12);
        this.zza.zza++;
        r6.zzh(r52, this, r7);
        this.zza.zzz(0);
        r5.zza--;
        this.zza.zzA(r03);
        return;
    L7:
        throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    private final void zzR(int r22) {
        if (this.zza.zzd() != r22) goto L6;
        return;
    L6:
        throw new zznn("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final void zzS(int r22) {
        if ((this.zzb & 7) != r22) goto L6;
        return;
    L6:
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    private static final void zzT(int r12) {
        if ((r12 & 3) != 0) goto L6;
        return;
    L6:
        throw new zznn("Failed to parse the message.");
    }

    private static final void zzU(int r12) {
        if ((r12 & 7) != 0) goto L6;
        return;
    L6:
        throw new zznn("Failed to parse the message.");
    }

    public static zzlj zzq(zzli r12) {
        zzlj r02 = r12.zzc;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return new zzlj(r12);
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzA(List r52) {
        if ((r52 instanceof zznx) == false) goto L19;
        zznx r02 = (zznx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzn();
        zzU(r54);
        int r55 = r54 + this.zza.zzd();
    L8:
        r02.zzg(this.zza.zzo());
        if (this.zza.zzd() < r55) goto L8;
        return;
    L12:
        throw new zznm("Protocol message tag had invalid wire type.");
    L13:
        r02.zzg(this.zza.zzo());
        if (this.zza.zzC() == true) goto L46;
        int r56 = this.zza.zzm();
        if (r56 == this.zzb) goto L13;
    L33:
        this.zzd = r56;
        return;
    L46:
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L28;
        if (r03 != 2) goto L27;
        int r04 = this.zza.zzn();
        zzU(r04);
        int r05 = r04 + this.zza.zzd();
    L23:
        r52.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzd() < r05) goto L23;
        return;
    L27:
        throw new zznm("Protocol message tag had invalid wire type.");
    L28:
        r52.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L28;
        r56 = r06;
        goto L33
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzB(List r6) {
        if ((r6 instanceof zzmv) == false) goto L19;
        zzmv r02 = (zzmv) r6;
        int r62 = this.zzb & 7;
        if (r62 == 2) goto L15;
        if (r62 != 5) goto L14;
    L7:
        r02.zzf(this.zza.zzc());
        if (this.zza.zzC() == true) goto L34;
        int r63 = this.zza.zzm();
        if (r63 == this.zzb) goto L7;
    L27:
        this.zzd = r63;
        return;
    L34:
        return;
    L14:
        throw new zznm("Protocol message tag had invalid wire type.");
    L15:
        int r64 = this.zza.zzn();
        zzT(r64);
        int r42 = this.zza.zzd() + r64;
    L16:
        r02.zzf(this.zza.zzc());
        if (this.zza.zzd() < r42) goto L16;
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L31;
        if (r03 != 5) goto L30;
    L22:
        r6.add(Float.valueOf(this.zza.zzc()));
        if (this.zza.zzC() == true) goto L46;
        int r04 = this.zza.zzm();
        if (r04 == this.zzb) goto L22;
        r63 = r04;
        goto L27
    L46:
        return;
    L30:
        throw new zznm("Protocol message tag had invalid wire type.");
    L31:
        int r05 = this.zza.zzn();
        zzT(r05);
        int r12 = this.zza.zzd() + r05;
    L32:
        r6.add(Float.valueOf(this.zza.zzc()));
        if (this.zza.zzd() < r12) goto L32;
    }

    @Override // com.google.android.recaptcha.internal.zzov
    @Deprecated
    public final void zzC(List r42, zzow r52, zzmo r6) {
        int r02 = this.zzb;
        if ((r02 & 7) != 3) goto L14;
    L4:
        Object r12 = r52.zze();
        zzP(r12, r52, r6);
        r52.zzf(r12);
        r42.add(r12);
        if (this.zza.zzC() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r13 = this.zza.zzm();
        if (r13 == r02) goto L4;
        this.zzd = r13;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzD(List r42) {
        if ((r42 instanceof zzne) == false) goto L20;
        zzne r02 = (zzne) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzh(this.zza.zzh());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzh(this.zza.zzh());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzE(List r42) {
        if ((r42 instanceof zznx) == false) goto L20;
        zznx r02 = (zznx) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzg(this.zza.zzp());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzg(this.zza.zzp());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzF(List r42, zzow r52, zzmo r6) {
        int r02 = this.zzb;
        if ((r02 & 7) != 2) goto L14;
    L4:
        Object r12 = r52.zze();
        zzQ(r12, r52, r6);
        r52.zzf(r12);
        r42.add(r12);
        if (this.zza.zzC() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r13 = this.zza.zzm();
        if (r13 == r02) goto L4;
        this.zzd = r13;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzG(List r6) {
        if ((r6 instanceof zzne) == false) goto L19;
        zzne r02 = (zzne) r6;
        int r62 = this.zzb & 7;
        if (r62 == 2) goto L15;
        if (r62 != 5) goto L14;
    L7:
        r02.zzh(this.zza.zzk());
        if (this.zza.zzC() == true) goto L34;
        int r63 = this.zza.zzm();
        if (r63 == this.zzb) goto L7;
    L27:
        this.zzd = r63;
        return;
    L34:
        return;
    L14:
        throw new zznm("Protocol message tag had invalid wire type.");
    L15:
        int r64 = this.zza.zzn();
        zzT(r64);
        int r42 = this.zza.zzd() + r64;
    L16:
        r02.zzh(this.zza.zzk());
        if (this.zza.zzd() < r42) goto L16;
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L31;
        if (r03 != 5) goto L30;
    L22:
        r6.add(Integer.valueOf(this.zza.zzk()));
        if (this.zza.zzC() == true) goto L46;
        int r04 = this.zza.zzm();
        if (r04 == this.zzb) goto L22;
        r63 = r04;
        goto L27
    L46:
        return;
    L30:
        throw new zznm("Protocol message tag had invalid wire type.");
    L31:
        int r05 = this.zza.zzn();
        zzT(r05);
        int r12 = this.zza.zzd() + r05;
    L32:
        r6.add(Integer.valueOf(this.zza.zzk()));
        if (this.zza.zzd() < r12) goto L32;
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzH(List r52) {
        if ((r52 instanceof zznx) == false) goto L19;
        zznx r02 = (zznx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzn();
        zzU(r54);
        int r55 = r54 + this.zza.zzd();
    L8:
        r02.zzg(this.zza.zzt());
        if (this.zza.zzd() < r55) goto L8;
        return;
    L12:
        throw new zznm("Protocol message tag had invalid wire type.");
    L13:
        r02.zzg(this.zza.zzt());
        if (this.zza.zzC() == true) goto L46;
        int r56 = this.zza.zzm();
        if (r56 == this.zzb) goto L13;
    L33:
        this.zzd = r56;
        return;
    L46:
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L28;
        if (r03 != 2) goto L27;
        int r04 = this.zza.zzn();
        zzU(r04);
        int r05 = r04 + this.zza.zzd();
    L23:
        r52.add(Long.valueOf(this.zza.zzt()));
        if (this.zza.zzd() < r05) goto L23;
        return;
    L27:
        throw new zznm("Protocol message tag had invalid wire type.");
    L28:
        r52.add(Long.valueOf(this.zza.zzt()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L28;
        r56 = r06;
        goto L33
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzI(List r42) {
        if ((r42 instanceof zzne) == false) goto L20;
        zzne r02 = (zzne) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzh(this.zza.zzl());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzh(this.zza.zzl());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Integer.valueOf(this.zza.zzl()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Integer.valueOf(this.zza.zzl()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzJ(List r42) {
        if ((r42 instanceof zznx) == false) goto L20;
        zznx r02 = (zznx) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzg(this.zza.zzu());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzg(this.zza.zzu());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Long.valueOf(this.zza.zzu()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Long.valueOf(this.zza.zzu()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    public final void zzK(List r32, boolean r42) {
        if ((this.zzb & 7) != 2) goto L26;
        if ((r32 instanceof zznu) == false) goto L14;
        if (r42 == true) goto L14;
        zznu r33 = (zznu) r32;
    L9:
        zzp();
        r33.zzb();
        if (this.zza.zzC() == true) goto L19;
        int r43 = this.zza.zzm();
        if (r43 == this.zzb) goto L9;
    L23:
        this.zzd = r43;
        return;
    L19:
        return;
    L14:
        if (r42 == false) goto L16;
        String r02 = zzs();
    L17:
        r32.add(r02);
        if (this.zza.zzC() == true) goto L34;
        int r03 = this.zza.zzm();
        if (r03 == this.zzb) goto L14;
        r43 = r03;
        goto L23
    L34:
        return;
    L16:
        r02 = zzr();
        goto L17
    L26:
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzL(List r42) {
        if ((r42 instanceof zzne) == false) goto L20;
        zzne r02 = (zzne) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzh(this.zza.zzn());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzh(this.zza.zzn());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Integer.valueOf(this.zza.zzn()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Integer.valueOf(this.zza.zzn()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzM(List r42) {
        if ((r42 instanceof zznx) == false) goto L20;
        zznx r02 = (zznx) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzg(this.zza.zzv());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzg(this.zza.zzv());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Long.valueOf(this.zza.zzv()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Long.valueOf(this.zza.zzv()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final boolean zzN() {
        zzS(0);
        return this.zza.zzD();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final boolean zzO() {
        if (this.zza.zzC() == true) goto L9;
        int r02 = this.zzb;
        if (r02 != this.zzc) goto L8;
        return false;
    L8:
        return this.zza.zzE(r02);
    L9:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final double zza() {
        zzS(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final float zzb() {
        zzS(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzc() {
        int r02 = this.zzd;
        if (r02 == 0) goto L5;
        this.zzb = r02;
        this.zzd = 0;
    L6:
        if (r02 != 0) goto L8;
        return f.API_PRIORITY_OTHER;
    L8:
        if (r02 != this.zzc) goto L11;
        return f.API_PRIORITY_OTHER;
    L11:
        return r02 >>> 3;
    L5:
        r02 = this.zza.zzm();
        this.zzb = r02;
        goto L6
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zze() {
        zzS(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzf() {
        zzS(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzg() {
        zzS(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzh() {
        zzS(5);
        return this.zza.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzi() {
        zzS(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final int zzj() {
        zzS(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final long zzk() {
        zzS(1);
        return this.zza.zzo();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final long zzl() {
        zzS(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final long zzm() {
        zzS(1);
        return this.zza.zzt();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final long zzn() {
        zzS(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final long zzo() {
        zzS(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final zzle zzp() {
        zzS(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final String zzr() {
        zzS(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final String zzs() {
        zzS(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzt(Object r22, zzow r32, zzmo r42) {
        zzS(3);
        zzP(r22, r32, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzu(Object r22, zzow r32, zzmo r42) {
        zzS(2);
        zzQ(r22, r32, r42);
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzv(List r42) {
        if ((r42 instanceof zzkv) == false) goto L20;
        zzkv r02 = (zzkv) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zze(this.zza.zzD());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zze(this.zza.zzD());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Boolean.valueOf(this.zza.zzD()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Boolean.valueOf(this.zza.zzD()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzw(List r32) {
        if ((this.zzb & 7) != 2) goto L12;
    L4:
        r32.add(zzp());
        if (this.zza.zzC() == true) goto L6;
        int r02 = this.zza.zzm();
        if (r02 == this.zzb) goto L4;
        this.zzd = r02;
        return;
    L6:
        return;
    L12:
        throw new zznm("Protocol message tag had invalid wire type.");
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzx(List r52) {
        if ((r52 instanceof zzmi) == false) goto L19;
        zzmi r02 = (zzmi) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzn();
        zzU(r54);
        int r55 = r54 + this.zza.zzd();
    L8:
        r02.zzf(this.zza.zzb());
        if (this.zza.zzd() < r55) goto L8;
        return;
    L12:
        throw new zznm("Protocol message tag had invalid wire type.");
    L13:
        r02.zzf(this.zza.zzb());
        if (this.zza.zzC() == true) goto L46;
        int r56 = this.zza.zzm();
        if (r56 == this.zzb) goto L13;
    L33:
        this.zzd = r56;
        return;
    L46:
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L28;
        if (r03 != 2) goto L27;
        int r04 = this.zza.zzn();
        zzU(r04);
        int r05 = r04 + this.zza.zzd();
    L23:
        r52.add(Double.valueOf(this.zza.zzb()));
        if (this.zza.zzd() < r05) goto L23;
        return;
    L27:
        throw new zznm("Protocol message tag had invalid wire type.");
    L28:
        r52.add(Double.valueOf(this.zza.zzb()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L28;
        r56 = r06;
        goto L33
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzy(List r42) {
        if ((r42 instanceof zzne) == false) goto L20;
        zzne r02 = (zzne) r42;
        int r43 = this.zzb & 7;
        if (r43 == 0) goto L14;
        if (r43 != 2) goto L13;
        zzli r44 = this.zza;
        int r12 = r44.zzn();
        int r45 = r44.zzd() + r12;
    L8:
        r02.zzh(this.zza.zzf());
        if (this.zza.zzd() < r45) goto L8;
        zzR(r45);
        return;
    L13:
        throw new zznm("Protocol message tag had invalid wire type.");
    L14:
        r02.zzh(this.zza.zzf());
        if (this.zza.zzC() == true) goto L47;
        int r46 = this.zza.zzm();
        if (r46 == this.zzb) goto L14;
    L35:
        this.zzd = r46;
        return;
    L47:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L30;
        if (r03 != 2) goto L29;
        zzli r04 = this.zza;
        int r13 = r04.zzn();
        int r05 = r04.zzd() + r13;
    L24:
        r42.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzd() < r05) goto L24;
        zzR(r05);
        return;
    L29:
        throw new zznm("Protocol message tag had invalid wire type.");
    L30:
        r42.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzC() == true) goto L48;
        int r06 = this.zza.zzm();
        if (r06 == this.zzb) goto L30;
        r46 = r06;
        goto L35
    }

    @Override // com.google.android.recaptcha.internal.zzov
    public final void zzz(List r6) {
        if ((r6 instanceof zzne) == false) goto L19;
        zzne r02 = (zzne) r6;
        int r62 = this.zzb & 7;
        if (r62 == 2) goto L15;
        if (r62 != 5) goto L14;
    L7:
        r02.zzh(this.zza.zzg());
        if (this.zza.zzC() == true) goto L34;
        int r63 = this.zza.zzm();
        if (r63 == this.zzb) goto L7;
    L27:
        this.zzd = r63;
        return;
    L34:
        return;
    L14:
        throw new zznm("Protocol message tag had invalid wire type.");
    L15:
        int r64 = this.zza.zzn();
        zzT(r64);
        int r42 = this.zza.zzd() + r64;
    L16:
        r02.zzh(this.zza.zzg());
        if (this.zza.zzd() < r42) goto L16;
        return;
    L19:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L31;
        if (r03 != 5) goto L30;
    L22:
        r6.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzC() == true) goto L46;
        int r04 = this.zza.zzm();
        if (r04 == this.zzb) goto L22;
        r63 = r04;
        goto L27
    L46:
        return;
    L30:
        throw new zznm("Protocol message tag had invalid wire type.");
    L31:
        int r05 = this.zza.zzn();
        zzT(r05);
        int r12 = this.zza.zzd() + r05;
    L32:
        r6.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzd() < r12) goto L32;
    }
}
