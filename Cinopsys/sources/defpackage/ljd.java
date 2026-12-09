package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ljd extends la3 implements sg5 {
    public final sg5 v;
    public final yb3 w;
    public final int x;
    public yb3 y;
    public ja3 z;

    public ljd(sg5 sg5Var, yb3 yb3Var) {
        super(uv2.u, ip4.q);
        this.v = sg5Var;
        this.w = yb3Var;
        this.x = ((Number) yb3Var.B(new hl7((byte) 12), 0)).intValue();
    }

    @Override // defpackage.bd1, defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = this.z;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        try {
            Object objZ = z(ja3Var, obj);
            return objZ == jc3.q ? objZ : woi.a;
        } catch (Throwable th) {
            this.y = new bf4(ja3Var.s(), th);
            throw th;
        }
    }

    @Override // defpackage.la3, defpackage.ja3
    public final yb3 s() {
        yb3 yb3Var = this.y;
        return yb3Var == null ? ip4.q : yb3Var;
    }

    @Override // defpackage.bd1
    public final StackTraceElement w() {
        return null;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Throwable thA = dcd.a(obj);
        if (thA != null) {
            this.y = new bf4(s(), thA);
        }
        ja3 ja3Var = this.z;
        if (ja3Var != null) {
            ja3Var.f(obj);
        }
        return jc3.q;
    }

    public final Object z(ja3 ja3Var, Object obj) {
        yb3 yb3VarS = ja3Var.s();
        ick.O(yb3VarS);
        yb3 yb3Var = this.y;
        if (yb3Var != yb3VarS) {
            if (yb3Var instanceof bf4) {
                throw new IllegalStateException(ycg.m0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((bf4) yb3Var).t + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) yb3VarS.B(new m0(this, (byte) 8), 0)).intValue() != this.x) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.w + ",\n\t\tbut emission happened in " + yb3VarS + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.y = yb3VarS;
        }
        this.z = ja3Var;
        vt5 vt5Var = njd.a;
        sg5 sg5Var = this.v;
        sg5Var.getClass();
        Object objG = vt5Var.g(sg5Var, obj, this);
        if (!e77.i(objG, jc3.q)) {
            this.z = null;
        }
        return objG;
    }
}
