package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class no2 implements yb3, Serializable {
    public final yb3 q;
    public final wb3 t;

    public no2(wb3 wb3Var, yb3 yb3Var) {
        yb3Var.getClass();
        this.q = yb3Var;
        this.t = wb3Var;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(this.q.B(ut5Var, obj), this.t);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        xb3Var.getClass();
        wb3 wb3Var = this.t;
        wb3 wb3VarR = wb3Var.R(xb3Var);
        yb3 yb3Var = this.q;
        if (wb3VarR != null) {
            return yb3Var;
        }
        yb3 yb3VarE = yb3Var.E(xb3Var);
        if (yb3VarE == yb3Var) {
            return this;
        }
        return yb3VarE == ip4.q ? wb3Var : new no2(wb3Var, yb3VarE);
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        yb3Var.getClass();
        return yb3Var == ip4.q ? this : (yb3) yb3Var.B(new uz2((byte) 29), this);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        xb3Var.getClass();
        while (true) {
            wb3 wb3VarR = this.t.R(xb3Var);
            if (wb3VarR != null) {
                return wb3VarR;
            }
            yb3 yb3Var = this.q;
            if (!(yb3Var instanceof no2)) {
                return yb3Var.R(xb3Var);
            }
            this = (no2) yb3Var;
        }
    }

    public final boolean equals(Object obj) {
        boolean zI;
        if (this == obj) {
            return true;
        }
        if (obj instanceof no2) {
            no2 no2Var = (no2) obj;
            int i = 2;
            no2 no2Var2 = no2Var;
            int i2 = 2;
            while (true) {
                yb3 yb3Var = no2Var2.q;
                no2Var2 = yb3Var instanceof no2 ? (no2) yb3Var : null;
                if (no2Var2 == null) {
                    break;
                }
                i2++;
            }
            no2 no2Var3 = this;
            while (true) {
                yb3 yb3Var2 = no2Var3.q;
                no2Var3 = yb3Var2 instanceof no2 ? (no2) yb3Var2 : null;
                if (no2Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    wb3 wb3Var = this.t;
                    if (!e77.i(no2Var.R(wb3Var.getKey()), wb3Var)) {
                        zI = false;
                        break;
                    }
                    yb3 yb3Var3 = this.q;
                    if (!(yb3Var3 instanceof no2)) {
                        yb3Var3.getClass();
                        wb3 wb3Var2 = (wb3) yb3Var3;
                        zI = e77.i(no2Var.R(wb3Var2.getKey()), wb3Var2);
                        break;
                    }
                    this = (no2) yb3Var3;
                }
                if (zI) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.t.hashCode() + this.q.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("["), (String) B(new nz((byte) 29), ""), ']');
    }
}
