package D3;

import E0.B;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import android.view.autofill.AutofillId;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/* loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ boolean A(Canvas r02, Rect r12) {
        return r02.clipOutRect(r12);
    }

    public static /* bridge */ /* synthetic */ boolean B(Canvas r02, RectF r12) {
        return r02.clipOutRect(r12);
    }

    public static /* bridge */ /* synthetic */ boolean C(Location r02) {
        return r02.hasVerticalAccuracy();
    }

    public static /* synthetic */ NotificationChannel D() {
        return new NotificationChannel("findnext_place_alerts", "Place alerts", 3);
    }

    public static /* bridge */ /* synthetic */ float a(Location r02) {
        return r02.getVerticalAccuracyMeters();
    }

    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("family_live", "Live location", 2);
    }

    public static /* bridge */ /* synthetic */ NotificationChannel c(NotificationManager r12) {
        return r12.getNotificationChannel("com.google.android.gms.availability");
    }

    public static /* bridge */ /* synthetic */ NotificationChannel d(NotificationManager r02, String r12) {
        return r02.getNotificationChannel(r12);
    }

    public static /* synthetic */ NotificationChannel e(String r32) {
        return new NotificationChannel("com.google.android.gms.availability", r32, 4);
    }

    public static /* bridge */ /* synthetic */ Intent f(Context r02, BroadcastReceiver r12, IntentFilter r22, int r32) {
        return r02.registerReceiver(r12, r22, r32);
    }

    public static /* bridge */ /* synthetic */ Intent g(Context r22, IntentFilter r32) {
        return r22.registerReceiver(null, r32, 4);
    }

    public static /* bridge */ /* synthetic */ AutofillId h(Object r02) {
        return (AutofillId) r02;
    }

    public static /* bridge */ /* synthetic */ CharSequence i(NotificationChannel r02) {
        return r02.getName();
    }

    public static /* bridge */ /* synthetic */ String j(LocalDateTime r02, DateTimeFormatter r12) {
        return r02.format(r12);
    }

    public static /* bridge */ /* synthetic */ Instant k(Date r02) {
        return r02.toInstant();
    }

    public static /* bridge */ /* synthetic */ LocalDateTime l(OffsetDateTime r02) {
        return r02.toLocalDateTime();
    }

    public static /* bridge */ /* synthetic */ OffsetDateTime m(Instant r02, ZoneOffset r12) {
        return r02.atOffset(r12);
    }

    public static /* bridge */ /* synthetic */ ZoneOffset n() {
        return ZoneOffset.UTC;
    }

    public static /* bridge */ /* synthetic */ DateTimeFormatter o() {
        return DateTimeFormatter.ISO_LOCAL_DATE;
    }

    public static /* synthetic */ void p() {
    }

    public static /* bridge */ /* synthetic */ void q(NotificationChannel r02, String r12) {
        r02.setName(r12);
    }

    public static /* bridge */ /* synthetic */ void r(NotificationManager r02, NotificationChannel r12) {
        r02.createNotificationChannel(r12);
    }

    public static /* bridge */ /* synthetic */ void s(StaticLayout.Builder r02, int r12) {
        r02.setJustificationMode(r12);
    }

    public static /* bridge */ /* synthetic */ void t(View r02, int r12) {
        r02.setFocusable(r12);
    }

    public static /* bridge */ /* synthetic */ void u(View r02, boolean r12) {
        r02.setDefaultFocusHighlightEnabled(r12);
    }

    public static /* bridge */ /* synthetic */ void v(ViewParent r02, B r12, B r22) {
        r02.onDescendantInvalidated(r12, r22);
    }

    public static /* bridge */ /* synthetic */ boolean w(PackageManager r02) {
        return r02.isInstantApp();
    }

    public static /* bridge */ /* synthetic */ boolean x(Canvas r02, float r12, float r22, float r32, float r42) {
        return r02.clipOutRect(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ boolean y(Canvas r02, int r12, int r22, int r32, int r42) {
        return r02.clipOutRect(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ boolean z(Canvas r02, Path r12) {
        return r02.clipOutPath(r12);
    }
}
