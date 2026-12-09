package defpackage;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mbl implements Runnable {
    public final /* synthetic */ Level q;
    public final /* synthetic */ Exception t;
    public final /* synthetic */ String u;
    public final /* synthetic */ Object[] v;

    public /* synthetic */ mbl(Level level, Exception exc, String str, Object[] objArr) {
        this.q = level;
        this.t = exc;
        this.u = str;
        this.v = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vgl vglVar = gbl.a;
        znk znkVar = (znk) vglVar.t;
        Level level = this.q;
        boolean zE = znkVar.E(level);
        String str = (String) znkVar.q;
        ((amk) wlk.a).getClass();
        fmk.b.a(str, level, zE);
        ((sgl) ((sgl) (!zE ? vgl.u : new tgl(vglVar, level)).c(this.t)).a()).b(this.u, this.v);
    }
}
