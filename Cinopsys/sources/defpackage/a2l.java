package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a2l implements noa {
    public final long q;
    public final /* synthetic */ Object t;

    public /* synthetic */ a2l(h3l h3lVar, long j) {
        this.t = h3lVar;
        ual.m("health_monitor");
        ual.k(j > 0);
        this.q = j;
    }

    public final void a() {
        h3l h3lVar = (h3l) this.t;
        h3lVar.P();
        ((f4l) h3lVar.q).C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = h3lVar.e0().edit();
        editorEdit.remove("health_monitor:count");
        editorEdit.remove("health_monitor:value");
        editorEdit.putLong("health_monitor:start", jCurrentTimeMillis);
        editorEdit.apply();
    }

    @Override // defpackage.noa
    public final /* synthetic */ void p(Exception exc) {
        ((AtomicLong) ((fsc) this.t).v).set(this.q);
    }

    public /* synthetic */ a2l(fsc fscVar, long j) {
        this.t = fscVar;
        this.q = j;
    }
}
