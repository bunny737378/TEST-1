package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class lbl {
    public final String a;
    public final long b;

    public lbl(sbl sblVar, String str) {
        this.a = str;
        sblVar.e().getClass();
        this.b = SystemClock.elapsedRealtime();
    }
}
