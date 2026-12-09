package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class u32 implements gu5 {
    public final yb3 q;
    public final int t;
    public final hp1 u;

    public u32(yb3 yb3Var, int i, hp1 hp1Var) {
        this.q = yb3Var;
        this.t = i;
        this.u = hp1Var;
    }

    @Override // defpackage.rg5
    public Object a(sg5 sg5Var, ja3 ja3Var) {
        Object objQ = bv3.q(ja3Var, new oy0((byte) 2, (ja3) null, (Object) sg5Var, (Object) this));
        return objQ == jc3.q ? objQ : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    @Override // defpackage.gu5
    public final rg5 b(yb3 yb3Var, int i, hp1 hp1Var) {
        yb3 yb3Var2 = this.q;
        yb3 yb3VarO = yb3Var.O(yb3Var2);
        hp1 hp1Var2 = hp1.q;
        hp1 hp1Var3 = this.u;
        int i2 = this.t;
        if (hp1Var == hp1Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            hp1Var = hp1Var3;
        }
        return (e77.i(yb3VarO, yb3Var2) && i == i2 && hp1Var == hp1Var3) ? this : f(yb3VarO, i, hp1Var);
    }

    public String d() {
        return null;
    }

    public abstract Object e(vsb vsbVar, ja3 ja3Var);

    public abstract u32 f(yb3 yb3Var, int i, hp1 hp1Var);

    public rg5 g() {
        return null;
    }

    public s32 h(hc3 hc3Var) {
        int i = this.t;
        if (i == -3) {
            i = -2;
        }
        ut5 vtVar = new vt(this, null, (byte) 2);
        vsb vsbVar = new vsb(bf3.R(hc3Var, this.q), rn3.d(i, 4, this.u));
        vsbVar.u0(lc3.u, vsbVar, vtVar);
        return vsbVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        ip4 ip4Var = ip4.q;
        yb3 yb3Var = this.q;
        if (yb3Var != ip4Var) {
            arrayList.add("context=" + yb3Var);
        }
        int i = this.t;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        hp1 hp1Var = hp1.q;
        hp1 hp1Var2 = this.u;
        if (hp1Var2 != hp1Var) {
            arrayList.add("onBufferOverflow=" + hp1Var2);
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return tb2.p(sb, ql2.R0(arrayList, ", ", null, null, null, 62), ']');
    }
}
