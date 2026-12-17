package x3;

import B3.I;
import android.database.Cursor;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import l0.C1278f;

/* renamed from: x3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1943d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16893a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1944e f16894b;

    public /* synthetic */ RunnableC1943d(C1944e r12, int r22) {
        this.f16893a = r22;
        this.f16894b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1944e r02 = this.f16894b;
        int r12 = 0;
        int r22 = 1;
        switch(this.f16893a) {
            case 0: goto L46;
            default: goto L4;
        };
    L4:
        v3.C r03 = r02.f16898c;
        r03.getClass();
        ArrayList r32 = new ArrayList();
        y r42 = (y) r03.f16155b;
        Cursor r52 = r42.g("SELECT uid FROM mutation_queues").O();
    L58:
        if (r52.moveToNext() == false) goto L9;
        r32.add(r52.getString(0));     // Catch: Throwable -> L39
        goto L58
    L9:
        r52.close();
        r03.f16154a = 0;
        Iterator r33 = r32.iterator();
    L11:
        if (r33.hasNext() == false) goto L25;
        String r53 = (String) r33.next();
        C1278f r6 = r42.g("SELECT MAX(batch_id) FROM mutations WHERE uid = ?");
        r6.i(new Object[]{r53});
        Cursor r54 = r6.O();
    L56:
        if (r54.moveToNext() == false) goto L17;
        r03.f16154a = Math.max(r03.f16154a, r54.getInt(0));     // Catch: Throwable -> L18
        goto L56
    L17:
        r54.close();
    L18:
        th = move-exception;
        if (r54 != null) goto L52;
    L24:
        throw th;
    L52:
        r54.close();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        th.addSuppressed(th);
        goto L24
    L25:
        r03.f16154a++;
        C1278f r34 = r42.g("SELECT last_stream_token FROM mutation_queues WHERE uid = ?");
        r34.i(new Object[]{(String) r03.f16158e});
        Cursor r23 = r34.O();
    L32:
        th = move-exception;
        if (r23 != null) goto L54;
    L38:
        throw th;
    L54:
        r23.close();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        th.addSuppressed(th);
        goto L38
    L27:
        if (r23.moveToFirst() == false) goto L30;
        byte[] r35 = r23.getBlob(0);     // Catch: Throwable -> L32
        C0909j r43 = AbstractC0911k.f10824b;     // Catch: Throwable -> L32
        r03.f16159f = AbstractC0911k.k(r35, 0, r35.length);     // Catch: Throwable -> L32
        r23.close();
        return;
    L30:
        r23.close();
        r03.g();
        return;
    L39:
        th = move-exception;
        if (r52 != null) goto L50;
    L45:
        throw th;
    L50:
        r52.close();     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        th.addSuppressed(th);
        goto L45
    L46:
        r r04 = r02.f16897b;
        r04.getClass();
        HashMap r36 = new HashMap();
        y r44 = r04.f16942a;
        C1278f r55 = r44.g("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?");
        r55.i(new Object[]{r04.f16944c});
        r55.n(new q(r36, r12));
        r44.g("SELECT index_id, collection_group, index_proto FROM index_configuration").n(new I(r22, r04, r36));
        r04.f16948h = true;
    }
}
