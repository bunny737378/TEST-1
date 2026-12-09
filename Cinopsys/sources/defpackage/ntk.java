package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class ntk {
    public static final ul8 a;

    static {
        ul8 ltkVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ltkVar = new ktk();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ltkVar = new ltk();
        }
        a = ltkVar;
    }
}
