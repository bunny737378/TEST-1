package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bz3 implements yb3 {
    public final yb3 q;

    public bz3(yb3 yb3Var) {
        this.q = yb3Var;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return this.q.B(ut5Var, obj);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        yb3 yb3VarE = this.q.E(xb3Var);
        int i = awi.b;
        xe8 xe8Var = xe8.L;
        wb3 wb3VarR = R(xe8Var);
        ac3 ac3Var = wb3VarR instanceof ac3 ? (ac3) wb3VarR : null;
        wb3 wb3VarR2 = yb3VarE.R(xe8Var);
        ac3 ac3Var2 = wb3VarR2 instanceof ac3 ? (ac3) wb3VarR2 : null;
        if ((ac3Var instanceof cz3) && ac3Var != ac3Var2) {
            ((cz3) ac3Var).v = 0;
        }
        return new bz3(yb3VarE);
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        yb3 yb3VarO = this.q.O(yb3Var);
        int i = awi.b;
        xe8 xe8Var = xe8.L;
        wb3 wb3VarR = R(xe8Var);
        ac3 ac3Var = wb3VarR instanceof ac3 ? (ac3) wb3VarR : null;
        wb3 wb3VarR2 = yb3VarO.R(xe8Var);
        ac3 ac3Var2 = wb3VarR2 instanceof ac3 ? (ac3) wb3VarR2 : null;
        if ((ac3Var instanceof cz3) && ac3Var != ac3Var2) {
            ((cz3) ac3Var).v = 0;
        }
        return new bz3(yb3VarO);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return this.q.R(xb3Var);
    }

    public final boolean equals(Object obj) {
        return e77.i(this.q, obj);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.q + ")";
    }
}
