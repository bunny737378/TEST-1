package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ta7 extends leg {
    public final b2 i;
    public final bm2 j;

    public ta7(b2 b2Var, ha7 ha7Var) {
        ha7Var.getClass();
        this.i = b2Var;
        this.j = ha7Var.b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    @Override // defpackage.leg, defpackage.jv3
    public final byte A() {
        yki ykiVar;
        b2 b2Var = this.i;
        String strP = b2Var.p();
        try {
            strP.getClass();
            dli dliVarT = bv3.T(strP);
            if (dliVarT != null) {
                int i = dliVarT.q;
                if (Integer.compare(Integer.MIN_VALUE ^ i, -2147483393) <= 0) {
                    ykiVar = new yki((byte) i);
                } else {
                    ykiVar = null;
                }
            } else {
                ykiVar = null;
            }
            if (ykiVar != null) {
                return ykiVar.q;
            }
            edg.y0(strP);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'UByte' for input '", strP), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    @Override // defpackage.leg, defpackage.jv3
    public final short C() {
        rli rliVar;
        b2 b2Var = this.i;
        String strP = b2Var.p();
        try {
            strP.getClass();
            dli dliVarT = bv3.T(strP);
            if (dliVarT != null) {
                int i = dliVarT.q;
                if (Integer.compare(Integer.MIN_VALUE ^ i, -2147418113) <= 0) {
                    rliVar = new rli((short) i);
                } else {
                    rliVar = null;
                }
            } else {
                rliVar = null;
            }
            if (rliVar != null) {
                return rliVar.q;
            }
            edg.y0(strP);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'UShort' for input '", strP), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.h13
    public final bm2 b() {
        return this.j;
    }

    @Override // defpackage.h13
    public final int k(i9e i9eVar) {
        i9eVar.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.leg, defpackage.jv3
    public final int p() {
        b2 b2Var = this.i;
        String strP = b2Var.p();
        try {
            strP.getClass();
            dli dliVarT = bv3.T(strP);
            if (dliVarT != null) {
                return dliVarT.q;
            }
            edg.y0(strP);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'UInt' for input '", strP), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.leg, defpackage.jv3
    public final long w() {
        b2 b2Var = this.i;
        String strP = b2Var.p();
        try {
            strP.getClass();
            ili iliVarU = bv3.U(strP);
            if (iliVarU != null) {
                return iliVarU.q;
            }
            edg.y0(strP);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'ULong' for input '", strP), 0, null, 6);
            throw null;
        }
    }
}
