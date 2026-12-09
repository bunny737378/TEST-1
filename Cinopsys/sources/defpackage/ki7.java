package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ki7 implements xdg {
    public eh7 q = eh7.t;
    public float t;
    public float u;
    public final /* synthetic */ pi7 v;

    public ki7(pi7 pi7Var) {
        this.v = pi7Var;
    }

    @Override // defpackage.xdg
    public final List J(ut5 ut5Var, Object obj) {
        pi7 pi7Var = this.v;
        pi7Var.h();
        ci7 ci7Var = pi7Var.q;
        yh7 yh7Var = ci7Var.Z.d;
        yh7 yh7Var2 = yh7.u;
        yh7 yh7Var3 = yh7.q;
        if (yh7Var != yh7Var3 && yh7Var != yh7Var2 && yh7Var != yh7.t && yh7Var != yh7.v) {
            j17.c("subcompose can only be used inside the measure or layout blocks");
        }
        y3a y3aVar = pi7Var.y;
        Object objG = y3aVar.g(obj);
        if (objG == null) {
            objG = (ci7) pi7Var.B.k(obj);
            if (objG != null) {
                if (pi7Var.G <= 0) {
                    j17.c("Check failed.");
                }
                pi7Var.G--;
            } else {
                objG = pi7Var.o(obj);
                if (objG == null) {
                    int i = pi7Var.v;
                    ci7 ci7Var2 = new ci7(2);
                    ci7Var.J = true;
                    ci7Var.C(i, ci7Var2);
                    ci7Var.J = false;
                    objG = ci7Var2;
                }
            }
            y3aVar.m(obj, objG);
        }
        ci7 ci7Var3 = (ci7) objG;
        if (ql2.N0(pi7Var.v, ci7Var.p()) != ci7Var3) {
            int iK = ((g4a) ci7Var.p()).q.k(ci7Var3);
            if (iK < pi7Var.v) {
                j17.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = pi7Var.v;
            if (i2 != iK) {
                pi7Var.k(iK, i2);
            }
        }
        pi7Var.v++;
        pi7Var.n(ci7Var3, obj, false, ut5Var);
        return (yh7Var == yh7Var3 || yh7Var == yh7Var2) ? ci7Var3.n() : ci7Var3.m();
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ji7(i, i2, map, p60Var, this, this.v, gt5Var);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.t;
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.q;
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.u;
    }

    @Override // defpackage.w67
    public final boolean u0() {
        yh7 yh7Var = this.v.q.Z.d;
        return yh7Var == yh7.v || yh7Var == yh7.t;
    }
}
