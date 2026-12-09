package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class ack {
    public final pck a;
    public final ssb b;
    public final gdk c;

    static {
        df8.g("WMFgUpdater");
    }

    public ack(WorkDatabase workDatabase, ssb ssbVar, pck pckVar) {
        this.b = ssbVar;
        this.a = pckVar;
        this.c = workDatabase.w();
    }
}
