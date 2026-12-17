package Y3;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.base.zav;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.android.gms.internal.mlkit_common.zzat;
import com.google.android.gms.internal.mlkit_common.zzau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.c f7507a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.c f7508b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final zzau f7509c = null;

    static {
        com.google.android.gms.common.c r02 = new com.google.android.gms.common.c("vision.barcode", 1);
        f7507a = r02;
        com.google.android.gms.common.c r12 = new com.google.android.gms.common.c("vision.custom.ica", 1);
        com.google.android.gms.common.c r42 = new com.google.android.gms.common.c("vision.face", 1);
        com.google.android.gms.common.c r52 = new com.google.android.gms.common.c("vision.ica", 1);
        com.google.android.gms.common.c r6 = new com.google.android.gms.common.c("vision.ocr", 1);
        com.google.android.gms.common.c r7 = new com.google.android.gms.common.c("mlkit.langid", 1);
        com.google.android.gms.common.c r8 = new com.google.android.gms.common.c("mlkit.nlclassifier", 1);
        com.google.android.gms.common.c r9 = new com.google.android.gms.common.c("tflite_dynamite", 1);
        com.google.android.gms.common.c r11 = new com.google.android.gms.common.c("mlkit.barcode.ui", 1);
        f7508b = r11;
        com.google.android.gms.common.c r122 = new com.google.android.gms.common.c("mlkit.smartreply", 1);
        zzat r22 = new zzat();
        r22.zza("barcode", r02);
        r22.zza("custom_ica", r12);
        r22.zza("face", r42);
        r22.zza("ica", r52);
        r22.zza("ocr", r6);
        r22.zza("langid", r7);
        r22.zza("nlclassifier", r8);
        r22.zza("tflite_dynamite", r9);
        r22.zza("barcode_ui", r11);
        r22.zza("smart_reply", r122);
        f7509c = r22.zzb();
        zzat r23 = new zzat();
        r23.zza("com.google.android.gms.vision.barcode", r02);
        r23.zza("com.google.android.gms.vision.custom.ica", r12);
        r23.zza("com.google.android.gms.vision.face", r42);
        r23.zza("com.google.android.gms.vision.ica", r52);
        r23.zza("com.google.android.gms.vision.ocr", r6);
        r23.zza("com.google.android.gms.mlkit.langid", r7);
        r23.zza("com.google.android.gms.mlkit.nlclassifier", r8);
        r23.zza("com.google.android.gms.tflite_dynamite", r9);
        r23.zza("com.google.android.gms.mlkit_smartreply", r122);
        r23.zzb();
    }

    public static void a(Context r11) {
        zzar r22 = zzar.zzh("barcode_ui");
        if (com.google.android.gms.common.d.getInstance().getApkVersion(r11) < 221500000) goto L13;
        final com.google.android.gms.common.c[] r32 = new com.google.android.gms.common.c[r22.size()];
        int r42 = 0;
    L6:
        if (r42 >= r22.size()) goto L8;
        com.google.android.gms.common.c r52 = (com.google.android.gms.common.c) f7509c.get(r22.get(r42));
        I.g(r52);
        r32[r42] = r52;
        r42 = r42 + 1;
        goto L6
    L8:
        ArrayList r23 = new ArrayList();
        r23.add(new q(r32));
        I.a("APIs must not be empty.", !r23.isEmpty());
        C2.i r33 = new C2.i(r11, null, C2.i.f902a, com.google.android.gms.common.api.e.j, com.google.android.gms.common.api.l.f10309c);
        C2.a r112 = C2.a.b(r23, true);
        if (r112.f892a.isEmpty() == false) goto L11;
        Task r113 = Tasks.forResult(new B2.c(0, false));
    L12:
        r113.addOnFailureListener(b.f7494a);
        return;
    L11:
        A r24 = B.a();
        r24.f10172c = new com.google.android.gms.common.c[]{zav.zaa};
        r24.f10171b = true;
        r24.f10173d = 27304;
        r24.f10170a = new x2.i(r33, r112);
        r113 = r33.doRead(r24.a());
        goto L12
    L13:
        Intent r02 = new Intent();
        r02.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        r02.setAction("com.google.android.gms.vision.DEPENDENCY");
        r02.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", r22));
        r02.putExtra("requester_app_package", r11.getApplicationInfo().packageName);
        r11.sendBroadcast(r02);
    }
}
