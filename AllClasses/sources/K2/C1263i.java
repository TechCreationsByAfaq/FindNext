package k2;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;

/* renamed from: k2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1263i implements InterfaceC1264j {

    /* renamed from: b, reason: collision with root package name */
    public static final C1263i f12907b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1263i f12908c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1263i f12909d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1263i f12910e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12911a;

    static {
        f12907b = new C1263i(0);
        f12908c = new C1263i(1);
        f12909d = new C1263i(2);
        f12910e = new C1263i(3);
    }

    public /* synthetic */ C1263i(int r12) {
        this.f12911a = r12;
    }

    @Override // k2.InterfaceC1264j
    public final void a(SQLiteDatabase r22) {
        switch(this.f12911a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        List r02 = C1265k.f12912c;
        r22.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        r22.execSQL("DROP TABLE IF EXISTS event_payloads");
        r22.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
        return;
    L6:
        List r03 = C1265k.f12912c;
        r22.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
        return;
    L8:
        List r04 = C1265k.f12912c;
        r22.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        r22.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        r22.execSQL("DROP INDEX contexts_backend_priority");
        return;
    L10:
        List r05 = C1265k.f12912c;
        r22.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        r22.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        r22.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        r22.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        r22.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }
}
