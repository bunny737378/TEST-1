package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class rs3 implements gt5 {
    public final /* synthetic */ et5 q;
    public final /* synthetic */ do7 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ sj5 v;
    public final /* synthetic */ hc3 w;

    public rs3(et5 et5Var, do7 do7Var, boolean z, sj5 sj5Var, hc3 hc3Var) {
        this.q = et5Var;
        this.t = do7Var;
        this.u = z;
        this.v = sj5Var;
        this.w = hc3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        KeyEvent keyEvent = ((od7) obj).a;
        if (dr4.M(keyEvent)) {
            this.q.b();
            return Boolean.TRUE;
        }
        do7 do7Var = this.t;
        if (do7Var.i.a()) {
            return Boolean.TRUE;
        }
        boolean z = this.u;
        boolean zQ = z ? us3.q(keyEvent) : us3.p(keyEvent);
        sj5 sj5Var = this.v;
        if (zQ) {
            i53.A(this.w, null, null, new ts3(do7Var, -1, sj5Var, 2, (ja3) null), 3);
            return Boolean.TRUE;
        }
        if (!(z ? us3.p(keyEvent) : us3.q(keyEvent))) {
            return Boolean.FALSE;
        }
        ((uj5) sj5Var).h(1, true);
        return Boolean.TRUE;
    }
}
