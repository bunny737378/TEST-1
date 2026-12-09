package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class iel implements lel {
    public static boolean b;
    public final vfg a;

    public iel(vfg vfgVar) {
        this.a = vfgVar;
    }

    @Override // defpackage.lel
    public final void a() {
        synchronized (iel.class) {
            if (!b) {
                hik hikVar = new hik(this);
                TimeUnit timeUnit = TimeUnit.MINUTES;
                ts9 ts9Var = (ts9) this.a.get();
                qdl qdlVar = new qdl(this, hikVar, ts9Var);
                ts9Var.getClass();
                nji njiVarS = nji.s(qdlVar, null);
                nsh.z(new ps9(njiVarS, ts9Var.t.schedule(njiVarS, 10L, timeUnit)));
                b = true;
            }
        }
    }
}
