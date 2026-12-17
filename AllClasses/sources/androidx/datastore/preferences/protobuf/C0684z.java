package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0684z extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9307a;

    public static C0684z a() {
        return new C0684z("Protocol message had invalid UTF-8.");
    }

    public static C0683y b() {
        return new C0683y("Protocol message tag had invalid wire type.");
    }

    public static C0684z c() {
        return new C0684z("CodedInputStream encountered a malformed varint.");
    }

    public static C0684z d() {
        return new C0684z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C0684z e() {
        return new C0684z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
