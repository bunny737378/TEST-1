package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ro7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fp7 t;

    public /* synthetic */ ro7(fp7 fp7Var, byte b) {
        this.q = b;
        this.t = fp7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Integer numValueOf = null;
        fp7 fp7Var = this.t;
        switch (b) {
            case 0:
                syf syfVarR = xw2.r();
                gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syf syfVarU = xw2.u(syfVarR);
                try {
                    return Integer.valueOf(((int[]) ((yo7) fp7Var.d.getValue()).i.u).length);
                } finally {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                }
            case 1:
                syf syfVarR2 = xw2.r();
                gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                syf syfVarU2 = xw2.u(syfVarR2);
                try {
                    return Boolean.valueOf(fp7Var.k);
                } finally {
                    xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                }
            default:
                yo7 yo7VarH = fp7Var.h();
                Iterator it = yo7VarH.n.iterator();
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf(((ap7) it.next()).a);
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((ap7) it.next()).a);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                return new k3b(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : -1), Integer.valueOf(yo7VarH.m));
        }
    }
}
