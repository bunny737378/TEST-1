package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class o97 implements p8a {
    public final /* synthetic */ et5 q;
    public final /* synthetic */ tbb t;

    public o97(et5 et5Var, tbb tbbVar) {
        this.q = et5Var;
        this.t = tbbVar;
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        ih0 ih0Var;
        if (!((Boolean) this.q.b()).booleanValue() || (ih0Var = this.t.a) == null) {
            return 0L;
        }
        synchronized (((ArrayList) ih0Var.b)) {
            long jNanoTime = System.nanoTime();
            ih0Var.j(jNanoTime, "scrolling", (ArrayList) ih0Var.b);
            ((ArrayList) ih0Var.b).add(ih0Var.f(jNanoTime, new q5g("scrolling", "true")));
        }
        return 0L;
    }
}
