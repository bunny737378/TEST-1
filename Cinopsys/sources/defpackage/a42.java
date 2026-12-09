package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class a42 extends u32 {
    public final rg5 v;

    public a42(rg5 rg5Var, yb3 yb3Var, int i, hp1 hp1Var) {
        super(yb3Var, i, hp1Var);
        this.v = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[RETURN] */
    @Override // defpackage.u32, defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        Object objA;
        int i = this.t;
        jc3 jc3Var = jc3.q;
        if (i == -3) {
            yb3 yb3VarS = ja3Var.s();
            Boolean bool = Boolean.FALSE;
            e00 e00Var = new e00((byte) 23);
            yb3 yb3Var = this.q;
            yb3 yb3VarO = !((Boolean) yb3Var.B(e00Var, bool)).booleanValue() ? yb3VarS.O(yb3Var) : bf3.z(yb3VarS, yb3Var, false);
            if (e77.i(yb3VarO, yb3VarS)) {
                Object objI = i(sg5Var, ja3Var);
                if (objI == jc3Var) {
                    return objI;
                }
            } else {
                xe8 xe8Var = xe8.L;
                if (e77.i(yb3VarO.R(xe8Var), yb3VarS.R(xe8Var))) {
                    Object objA0 = ez1.a0(yb3VarO, ez1.i(sg5Var, ja3Var.s()), w7h.b(yb3VarO), new a0(this, null, (byte) 18), ja3Var);
                    if (objA0 == jc3Var) {
                        return objA0;
                    }
                } else {
                    objA = super.a(sg5Var, ja3Var);
                    if (objA == jc3Var) {
                        return objA;
                    }
                }
            }
        } else {
            objA = super.a(sg5Var, ja3Var);
            if (objA == jc3Var) {
                return objA;
            }
        }
        return woi.a;
    }

    @Override // defpackage.u32
    public final Object e(vsb vsbVar, ja3 ja3Var) {
        Object objI = i(new x8e(vsbVar), ja3Var);
        return objI == jc3.q ? objI : woi.a;
    }

    public Object i(sg5 sg5Var, ja3 ja3Var) {
        Object objA = this.v.a(sg5Var, ja3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    @Override // defpackage.u32
    public final String toString() {
        return this.v + " -> " + super.toString();
    }
}
