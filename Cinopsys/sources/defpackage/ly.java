package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ly implements x3h {
    public final /* synthetic */ j27 a;
    public final /* synthetic */ j1d b;
    public final /* synthetic */ m1d c;

    public /* synthetic */ ly(j27 j27Var, j1d j1dVar, m1d m1dVar) {
        this.a = j27Var;
        this.b = j1dVar;
        this.c = m1dVar;
    }

    @Override // defpackage.x3h
    public final void a(r0h r0hVar, r0h r0hVar2, boolean z) {
        int i;
        int iF;
        long j = r0hVar.v;
        h5h h5hVar = r0hVar.w;
        long j2 = r0hVar2.v;
        h5h h5hVar2 = r0hVar2.w;
        j27 j27Var = this.a;
        if (z) {
            j27Var.H().restartInput((View) j27Var.t);
            return;
        }
        if (this.b.q) {
            j27Var.H().updateExtractedText((View) j27Var.t, this.c.q, c6e.B0(r0hVar2));
        }
        if (h5h.c(j, j2) && e77.i(h5hVar, h5hVar2)) {
            return;
        }
        int iG = h5h.g(j2);
        int iF2 = h5h.f(j2);
        if (h5hVar2 != null) {
            long j3 = h5hVar2.a;
            int iG2 = h5h.g(j3);
            iF = h5h.f(j3);
            i = iG2;
        } else {
            i = -1;
            iF = -1;
        }
        j27Var.H().updateSelection((View) j27Var.t, iG, iF2, i, iF);
    }
}
