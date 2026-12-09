package defpackage;

import androidx.datastore.core.NativeSharedCounter;

/* JADX INFO: loaded from: classes.dex */
public final class ioe {
    public static final /* synthetic */ ioe a = new ioe();
    public static final NativeSharedCounter b;

    static {
        System.loadLibrary("datastore_shared_counter");
        b = new NativeSharedCounter();
    }
}
