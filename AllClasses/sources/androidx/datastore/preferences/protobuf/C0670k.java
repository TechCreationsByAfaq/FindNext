package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0670k extends IOException {
    public /* synthetic */ C0670k(IndexOutOfBoundsException r22) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r22);
    }

    public C0670k(String r22, IndexOutOfBoundsException r32) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(r22), r32);
    }
}
