package c3;

import android.content.Context;
import android.text.TextUtils;
import c5.p0;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* renamed from: c3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0798j {

    /* renamed from: a, reason: collision with root package name */
    public final String f9850a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9851b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9852c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9853d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9854e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9855f;
    public final String g;

    public C0798j(String r32, String r42, String r52, String r6, String r7, String r8, String r9) {
        int r02 = G2.e.f2717a;
        if (r32 != null) goto L5;
    L8:
        boolean r12 = true;
    L9:
        I.i("ApplicationId must be set.", true ^ r12);
        this.f9851b = r32;
        this.f9850a = r42;
        this.f9852c = r52;
        this.f9853d = r6;
        this.f9854e = r7;
        this.f9855f = r8;
        this.g = r9;
        return;
    L5:
        if (r32.trim().isEmpty() == true) goto L8;
        r12 = false;
        goto L9
    }

    public static C0798j a(Context r9) {
        p0 r02 = new p0(r9, 2);
        String r22 = r02.i("google_app_id");
        if (TextUtils.isEmpty(r22) == false) goto L7;
        return null;
    L7:
        return new C0798j(r22, r02.i("google_api_key"), r02.i("firebase_database_url"), r02.i("ga_trackingId"), r02.i("gcm_defaultSenderId"), r02.i("google_storage_bucket"), r02.i("project_id"));
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0798j) == true) goto L5;
        return false;
    L5:
        C0798j r43 = (C0798j) r42;
        String r02 = r43.f9851b;
        if (I.j(this.f9851b, r02) == true) goto L8;
        return false;
    L8:
        if (I.j(this.f9850a, r43.f9850a) == true) goto L10;
        return false;
    L10:
        if (I.j(this.f9852c, r43.f9852c) == true) goto L12;
        return false;
    L12:
        if (I.j(this.f9853d, r43.f9853d) == true) goto L14;
        return false;
    L14:
        if (I.j(this.f9854e, r43.f9854e) == true) goto L16;
        return false;
    L16:
        if (I.j(this.f9855f, r43.f9855f) == true) goto L18;
        return false;
    L18:
        if (I.j(this.g, r43.g) == false) goto L27;
        return true;
    L27:
        return false;
    }

    public final int hashCode() {
        String r02 = this.f9855f;
        String r12 = this.g;
        return Arrays.hashCode(new Object[]{this.f9851b, this.f9850a, this.f9852c, this.f9853d, this.f9854e, r02, r12});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(this.f9851b, "applicationId");
        r02.b(this.f9850a, "apiKey");
        r02.b(this.f9852c, "databaseUrl");
        r02.b(this.f9854e, "gcmSenderId");
        r02.b(this.f9855f, "storageBucket");
        r02.b(this.g, "projectId");
        return r02.toString();
    }
}
