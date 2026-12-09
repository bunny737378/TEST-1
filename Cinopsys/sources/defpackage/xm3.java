package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm3 extends fu5 implements et5 {
    public static final xm3 z = new xm3(0, jn4.class, "elapsedRealtimeNanos", "elapsedRealtimeNanos()J", 1);

    @Override // defpackage.et5
    public final Object b() {
        return Long.valueOf(SystemClock.elapsedRealtimeNanos());
    }
}
