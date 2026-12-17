package j2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import b2.EnumC0731d;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import e2.C1011b;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import k2.C1262h;
import k2.InterfaceC1257c;
import n2.AbstractC1396a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12697a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1257c f12698b;

    /* renamed from: c, reason: collision with root package name */
    public final C1228b f12699c;

    public d(Context r12, InterfaceC1257c r22, C1228b r32) {
        this.f12697a = r12;
        this.f12698b = r22;
        this.f12699c = r32;
    }

    public final void a(C1011b r19, int r20, boolean r21) {
        Context r8 = this.f12697a;
        ComponentName r7 = new ComponentName(r8, JobInfoSchedulerService.class);
        JobScheduler r9 = (JobScheduler) r8.getSystemService("jobscheduler");
        Adler32 r10 = new Adler32();
        r10.update(r8.getPackageName().getBytes(Charset.forName("UTF-8")));
        r10.update(r19.f11199a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer r82 = ByteBuffer.allocate(4);
        EnumC0731d r11 = r19.f11201c;
        r10.update(r82.putInt(AbstractC1396a.a(r11)).array());
        byte[] r83 = r19.f11200b;
        if (r83 == null) goto L5;
        r10.update(r83);
    L5:
        int r102 = (int) r10.getValue();
        if (r21 == true) goto L16;
        Iterator<JobInfo> r14 = r9.getAllPendingJobs().iterator();
    L9:
        if (r14.hasNext() == false) goto L16;
        JobInfo r15 = r14.next();
        int r6 = r15.getExtras().getInt("attemptNumber");
        if (r15.getId() != r102) goto L9;
        if (r6 < r20) goto L16;
        I2.b.y(r19, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
        return;
    L16:
        SQLiteDatabase r62 = ((C1262h) this.f12698b).b();
        String r142 = String.valueOf(AbstractC1396a.a(r11));
        String r152 = r19.f11199a;
        Cursor r42 = r62.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{r152, r142});
    L36:
        th = move-exception;
        r42.close();
        throw th;
    L18:
        if (r42.moveToNext() == false) goto L20;
        Long r63 = Long.valueOf(r42.getLong(0));     // Catch: Throwable -> L36
    L21:
        r42.close();
        long r32 = r63.longValue();
        JobInfo.Builder r143 = new JobInfo.Builder(r102, r7);
        C1228b r72 = this.f12699c;
        Long r17 = r63;
        r143.setMinimumLatency(r72.a(r11, r32, r20));
        Set r52 = ((C1229c) r72.f12693b.get(r11)).f12696c;
        if (r52.contains(e.f12700a) == false) goto L24;
        r143.setRequiredNetworkType(2);
    L26:
        if (r52.contains(e.f12702c) == false) goto L29;
        r143.setRequiresCharging(true);
    L29:
        if (r52.contains(e.f12701b) == false) goto L31;
        r143.setRequiresDeviceIdle(true);
    L31:
        PersistableBundle r53 = new PersistableBundle();
        r53.putInt("attemptNumber", r20);
        r53.putString("backendName", r152);
        r53.putInt("priority", AbstractC1396a.a(r11));
        if (r83 == null) goto L34;
        r53.putString("extras", Base64.encodeToString(r83, 0));
    L34:
        r143.setExtras(r53);
        Log.d("TransportRuntime.".concat("JobInfoScheduler"), String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{r19, Integer.valueOf(r102), Long.valueOf(r72.a(r11, r32, r20)), r17, Integer.valueOf(r20)}));
        r9.schedule(r143.build());
        return;
    L24:
        r143.setRequiredNetworkType(1);
        goto L26
    L20:
        r63 = 0L;     // Catch: Throwable -> L36
        goto L21
    }
}
