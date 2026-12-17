package com.google.mlkit.vision.codescanner.internal;

import M1.v;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.r;
import c.AbstractActivityC0756l;
import c.C0755k;
import f.C1103d;
import f.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import x2.i;

/* loaded from: classes.dex */
public class GmsBarcodeScanningDelegateActivity extends AbstractActivityC0756l {
    public GmsBarcodeScanningDelegateActivity() {
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle r8) {
        super.onCreate(r8);
        Intent r82 = new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE");
        ApplicationInfo r02 = getApplicationInfo();
        int r12 = r02.labelRes;
        if (r12 == 0) goto L5;
        String r03 = getString(r12);
    L6:
        Intent r83 = r82.putExtra("extra_calling_app_name", r03).putExtra("extra_supported_formats", getIntent().getIntExtra("extra_supported_formats", 0)).putExtra("extra_allow_manual_input", getIntent().getBooleanExtra("extra_allow_manual_input", false)).putExtra("extra_enable_auto_zoom", getIntent().getBooleanExtra("extra_enable_auto_zoom", false));
        final v r04 = new v(4);
        final i r13 = new i(this, 13);
        final C0755k r32 = this.f9605n;
        l.g(r32, "registry");
        final String r22 = "activity_rq#" + this.f9604m.getAndIncrement();
        l.g(r22, "key");
        C0705v r42 = this.f11906a;
        if (r42.f9412c.compareTo(EnumC0699o.f9404d) >= 0) goto L22;
        r32.d(r22);
        LinkedHashMap r52 = r32.f9592c;
        f r6 = (f) r52.get(r22);
        if (r6 != null) goto L11;
        r6 = new f(r42);
    L11:
        r r43 = new C1103d(r32, r22, r13, r04);
        r6.f11876a.a(r43);
        r6.f11877b.add(r43);
        r52.put(r22, r6);
        Object r14 = r32.f9591b.get(r22);
        if (r14 == null) goto L20;
        int r15 = ((Number) r14).intValue();
        ArrayList r44 = r32.f9593d;
        r44.add(r22);
        r32.b(r15, r04, r83);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        r44.remove(r22);
        throw e;
    L20:
        throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + r04 + " and input " + r83 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
    L22:
        throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + r42.f9412c + ". LifecycleOwners must call register before they are STARTED.").toString());
    L5:
        r03 = getPackageManager().getApplicationLabel(r02).toString();
        goto L6
    }
}
