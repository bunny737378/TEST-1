package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d4d implements l33 {
    public final /* synthetic */ h4d a;

    public d4d(h4d h4dVar) {
        this.a = h4dVar;
    }

    @Override // defpackage.l33
    public final void a(oo0 oo0Var) {
        vc7 vc7Var = ef8.b;
        Objects.toString(oo0Var.a());
        h4d h4dVar = this.a;
        h4dVar.a.a().b(new cc(h4dVar, (byte) 13));
    }

    @Override // defpackage.l33
    public final void b(qe5 qe5Var) {
        int i = qe5Var.q;
        if (i == 2) {
            leg.X0("RemoteConfigManager", qe5Var, "Config update listener error", true);
            return;
        }
        vc7 vc7Var = ef8.b;
        leg.g0("RemoteConfigManager", "Config update listener error (" + fk2.C(i) + ")", qe5Var);
    }
}
