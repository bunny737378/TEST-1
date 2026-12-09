package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class isb implements igc {
    public final /* synthetic */ byte q = 1;
    public final igc t;
    public final w25 u;

    public isb(w25 w25Var, igc igcVar) {
        this.u = w25Var;
        this.t = igcVar;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        w25 w25Var = this.u;
        igc igcVar = this.t;
        switch (b) {
            case 0:
                return new hsb((Context) w25Var.q, (gwi) igcVar.get());
            default:
                return new x4d((zc0) igcVar.get(), (yb3) w25Var.q);
        }
    }

    public isb(igc igcVar, w25 w25Var) {
        this.t = igcVar;
        this.u = w25Var;
    }
}
