package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class cbk implements ls7 {
    public final /* synthetic */ da3 q;
    public final /* synthetic */ yy t;
    public final /* synthetic */ p0d u;
    public final /* synthetic */ o1d v;

    public cbk(da3 da3Var, yy yyVar, p0d p0dVar, o1d o1dVar) {
        this.q = da3Var;
        this.t = yyVar;
        this.u = p0dVar;
        this.v = o1dVar;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        boolean z;
        ey1 ey1VarD = null;
        switch (bbk.a[cs7Var.ordinal()]) {
            case 1:
                i53.A(this.q, null, lc3.v, new ub2(this.v, this.u, ns7Var, this, null, (byte) 9), 1);
                return;
            case 2:
                yy yyVar = this.t;
                if (yyVar != null) {
                    bc4 bc4Var = (bc4) yyVar.u;
                    synchronized (bc4Var.c) {
                        synchronized (bc4Var.c) {
                            z = bc4Var.a;
                        }
                        if (!z) {
                            ArrayList arrayList = (ArrayList) bc4Var.b;
                            bc4Var.b = (ArrayList) bc4Var.d;
                            bc4Var.d = arrayList;
                            bc4Var.a = true;
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((ja3) arrayList.get(i)).f(woi.a);
                            }
                            arrayList.clear();
                        }
                    }
                }
                p0d p0dVar = this.u;
                synchronized (p0dVar.d) {
                    if (p0dVar.u) {
                        p0dVar.u = false;
                        ey1VarD = p0dVar.D();
                    }
                    break;
                }
                if (ey1VarD != null) {
                    ((fy1) ey1VarD).f(woi.a);
                    return;
                }
                return;
            case 3:
                p0d p0dVar2 = this.u;
                synchronized (p0dVar2.d) {
                    p0dVar2.u = true;
                }
                return;
            case 4:
                this.u.B();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                qp3.c();
                return;
        }
    }
}
