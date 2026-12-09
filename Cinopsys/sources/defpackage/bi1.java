package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bi1 extends fu5 implements et5 {
    public static final bi1 z = new bi1(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);

    @Override // defpackage.et5
    public final Object b() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
