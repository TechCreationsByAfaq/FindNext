package com.google.android.gms.internal.p002firebaseauthapi;

import A2.a;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import i3.r;

/* loaded from: classes.dex */
public class zzael implements zzaem {
    private final zzaem zza;
    private final a zzb;

    public zzael(zzael r22) {
        this(r22.zza, r22.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending auto retrieval timeout response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public void zzb(String r42) {
        this.zza.zzb(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending send verification code response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzc(String r42) {
        this.zza.zzc(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending set account info response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzagv r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending create auth uri response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzb() {
        this.zza.zzb();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending email verification response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzc() {
        this.zza.zzc();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when setting FirebaseUI Version", e, new Object[0]);
    }

    public zzael(zzaem r12, a r22) {
        I.g(r12);
        this.zza = r12;
        I.g(r22);
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza() {
        this.zza.zza();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending delete account response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaap r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending failure result with credential", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaas r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending failure result for mfa", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(Status r32, r r42) {
        this.zza.zza(r32, r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending failure result.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public void zza(Status r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending failure result.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahr r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending Play Integrity Producer project response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahs r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending get recaptcha config response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahv r32, zzahk r42) {
        this.zza.zza(r32, r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending get token and account info user response", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaif r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending password reset response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaig r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending revoke token response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzair r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending start mfa enrollment response.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahv r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending token result.", e, new Object[0]);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(r r42) {
        this.zza.zza(r42);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.b("RemoteException when sending verification completed response.", e, new Object[0]);
    }
}
