package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class ss3 implements gt5 {
    public final /* synthetic */ sj5 q;
    public final /* synthetic */ do7 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ hc3 v;

    public ss3(sj5 sj5Var, do7 do7Var, boolean z, hc3 hc3Var) {
        this.q = sj5Var;
        this.t = do7Var;
        this.u = z;
        this.v = hc3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        KeyEvent keyEvent = ((od7) obj).a;
        boolean zO = dr4.O(keyEvent);
        sj5 sj5Var = this.q;
        if (zO) {
            ((uj5) sj5Var).h(6, true);
            return Boolean.TRUE;
        }
        do7 do7Var = this.t;
        if (do7Var.i.a()) {
            return Boolean.TRUE;
        }
        boolean z = this.u;
        if (z ? us3.p(keyEvent) : us3.q(keyEvent)) {
            i53.A(this.v, null, null, new ts3(do7Var, 1, sj5Var, 1, (ja3) null), 3);
            return Boolean.TRUE;
        }
        if (!(z ? us3.q(keyEvent) : us3.p(keyEvent))) {
            return Boolean.FALSE;
        }
        ((uj5) sj5Var).h(2, true);
        return Boolean.TRUE;
    }
}
