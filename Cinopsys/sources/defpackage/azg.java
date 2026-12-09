package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class azg extends wr9 {
    public final int A;
    public final List B;
    public final gt5 C;
    public final io0 D;
    public final gt5 E;
    public final b40 q;
    public final t5h t;
    public final fn5 u;
    public final pd8 v;
    public final gt5 w;
    public final int x;
    public final boolean y;
    public final int z;

    public azg(b40 b40Var, t5h t5hVar, fn5 fn5Var, pd8 pd8Var, gt5 gt5Var, int i, boolean z, int i2, int i3, List list, gt5 gt5Var2, io0 io0Var, gt5 gt5Var3) {
        this.q = b40Var;
        this.t = t5hVar;
        this.u = fn5Var;
        this.v = pd8Var;
        this.w = gt5Var;
        this.x = i;
        this.y = z;
        this.z = i2;
        this.A = i3;
        this.B = list;
        this.C = gt5Var2;
        this.D = io0Var;
        this.E = gt5Var3;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        dzg dzgVar = new dzg();
        dzgVar.G = this.q;
        dzgVar.H = this.t;
        dzgVar.I = this.u;
        dzgVar.J = this.v;
        dzgVar.K = this.w;
        dzgVar.L = this.x;
        dzgVar.M = this.y;
        dzgVar.N = this.z;
        dzgVar.O = this.A;
        dzgVar.P = this.B;
        dzgVar.Q = this.C;
        dzgVar.R = this.D;
        dzgVar.S = this.E;
        return dzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        boolean z;
        b40 b40Var;
        boolean zI;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        fn5 fn5Var;
        fn5 fn5Var2;
        pd8 pd8Var;
        pd8 pd8Var2;
        int i5;
        int i6;
        io0 io0Var;
        io0 io0Var2;
        gt5 gt5Var;
        gt5 gt5Var2;
        gt5 gt5Var3;
        gt5 gt5Var4;
        gt5 gt5Var5;
        gt5 gt5Var6;
        dzg dzgVar = (dzg) rr9Var;
        t5h t5hVar = dzgVar.H;
        boolean z6 = false;
        boolean z7 = true;
        t5h t5hVar2 = this.t;
        if (t5hVar2 != t5hVar) {
            if (!t5hVar2.a.c(t5hVar.a)) {
                z = true;
            }
            String str = dzgVar.G.t;
            b40Var = this.q;
            zI = e77.i(str, b40Var.t);
            boolean zI2 = e77.i(dzgVar.G.q, b40Var.q);
            if (zI || !zI2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                dzgVar.G = b40Var;
            }
            if (!zI) {
                dzgVar.W = null;
            }
            z3 = !dzgVar.H.d(t5hVar2);
            dzgVar.H = t5hVar2;
            list = dzgVar.P;
            list2 = this.B;
            if (!e77.i(list, list2)) {
                dzgVar.P = list2;
                z3 = true;
            }
            i = dzgVar.O;
            i2 = this.A;
            if (i != i2) {
                dzgVar.O = i2;
                z3 = true;
            }
            i3 = dzgVar.N;
            i4 = this.z;
            if (i3 != i4) {
                dzgVar.N = i4;
                z3 = true;
            }
            z4 = dzgVar.M;
            z5 = this.y;
            if (z4 != z5) {
                dzgVar.M = z5;
                z3 = true;
            }
            fn5Var = dzgVar.I;
            fn5Var2 = this.u;
            if (!e77.i(fn5Var, fn5Var2)) {
                dzgVar.I = fn5Var2;
                z3 = true;
            }
            pd8Var = dzgVar.J;
            pd8Var2 = this.v;
            if (!e77.i(pd8Var, pd8Var2)) {
                dzgVar.J = pd8Var2;
                z3 = true;
            }
            i5 = dzgVar.L;
            i6 = this.x;
            if (i5 != i6) {
                dzgVar.L = i6;
                z3 = true;
            }
            io0Var = dzgVar.R;
            io0Var2 = this.D;
            if (!e77.i(io0Var, io0Var2)) {
                dzgVar.R = io0Var2;
                z3 = true;
            }
            gt5Var = dzgVar.K;
            gt5Var2 = this.w;
            if (gt5Var != gt5Var2) {
                dzgVar.K = gt5Var2;
                z6 = true;
            }
            gt5Var3 = dzgVar.Q;
            gt5Var4 = this.C;
            if (gt5Var3 != gt5Var4) {
                dzgVar.Q = gt5Var4;
                z6 = true;
            }
            gt5Var5 = dzgVar.S;
            gt5Var6 = this.E;
            if (gt5Var5 != gt5Var6) {
                dzgVar.S = gt5Var6;
            } else {
                z7 = z6;
            }
            if (z2 || z3 || z7) {
                dzgVar.t1().h(dzgVar.G, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, dzgVar.P, dzgVar.R);
            }
            if (dzgVar.F) {
                if (z2 || (z && dzgVar.V != null)) {
                    leg.v0(dzgVar);
                }
                if (z2 || z3 || z7) {
                    bf3.L(dzgVar);
                    leg.u0(dzgVar);
                }
                if (z) {
                    leg.u0(dzgVar);
                }
            }
        }
        t5hVar2.getClass();
        z = false;
        String str2 = dzgVar.G.t;
        b40Var = this.q;
        zI = e77.i(str2, b40Var.t);
        boolean zI3 = e77.i(dzgVar.G.q, b40Var.q);
        if (zI) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (z2) {
            dzgVar.G = b40Var;
        }
        if (!zI) {
            dzgVar.W = null;
        }
        z3 = !dzgVar.H.d(t5hVar2);
        dzgVar.H = t5hVar2;
        list = dzgVar.P;
        list2 = this.B;
        if (!e77.i(list, list2)) {
            dzgVar.P = list2;
            z3 = true;
        }
        i = dzgVar.O;
        i2 = this.A;
        if (i != i2) {
            dzgVar.O = i2;
            z3 = true;
        }
        i3 = dzgVar.N;
        i4 = this.z;
        if (i3 != i4) {
            dzgVar.N = i4;
            z3 = true;
        }
        z4 = dzgVar.M;
        z5 = this.y;
        if (z4 != z5) {
            dzgVar.M = z5;
            z3 = true;
        }
        fn5Var = dzgVar.I;
        fn5Var2 = this.u;
        if (!e77.i(fn5Var, fn5Var2)) {
            dzgVar.I = fn5Var2;
            z3 = true;
        }
        pd8Var = dzgVar.J;
        pd8Var2 = this.v;
        if (!e77.i(pd8Var, pd8Var2)) {
            dzgVar.J = pd8Var2;
            z3 = true;
        }
        i5 = dzgVar.L;
        i6 = this.x;
        if (i5 != i6) {
            dzgVar.L = i6;
            z3 = true;
        }
        io0Var = dzgVar.R;
        io0Var2 = this.D;
        if (!e77.i(io0Var, io0Var2)) {
            dzgVar.R = io0Var2;
            z3 = true;
        }
        gt5Var = dzgVar.K;
        gt5Var2 = this.w;
        if (gt5Var != gt5Var2) {
            dzgVar.K = gt5Var2;
            z6 = true;
        }
        gt5Var3 = dzgVar.Q;
        gt5Var4 = this.C;
        if (gt5Var3 != gt5Var4) {
            dzgVar.Q = gt5Var4;
            z6 = true;
        }
        gt5Var5 = dzgVar.S;
        gt5Var6 = this.E;
        if (gt5Var5 != gt5Var6) {
            dzgVar.S = gt5Var6;
        } else {
            z7 = z6;
        }
        if (z2) {
            dzgVar.t1().h(dzgVar.G, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, dzgVar.P, dzgVar.R);
        } else {
            dzgVar.t1().h(dzgVar.G, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, dzgVar.P, dzgVar.R);
        }
        if (dzgVar.F) {
            if (z2) {
                leg.v0(dzgVar);
            } else {
                leg.v0(dzgVar);
            }
            if (z2) {
                bf3.L(dzgVar);
                leg.u0(dzgVar);
            } else {
                bf3.L(dzgVar);
                leg.u0(dzgVar);
            }
            if (z) {
                leg.u0(dzgVar);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azg)) {
            return false;
        }
        azg azgVar = (azg) obj;
        return e77.i(this.q, azgVar.q) && e77.i(this.t, azgVar.t) && e77.i(this.B, azgVar.B) && e77.i(this.u, azgVar.u) && e77.i(this.v, azgVar.v) && this.w == azgVar.w && this.E == azgVar.E && this.x == azgVar.x && this.y == azgVar.y && this.z == azgVar.z && this.A == azgVar.A && this.C == azgVar.C;
    }

    public final int hashCode() {
        int iF = bjb.f((this.u.hashCode() + bvc.g(this.t, this.q.hashCode() * 31, 31)) * 31, 31, this.v.q);
        gt5 gt5Var = this.w;
        int iD = (((tb2.d(bjb.b(this.x, (iF + (gt5Var != null ? gt5Var.hashCode() : 0)) * 31, 31), 31, this.y) + this.z) * 31) + this.A) * 31;
        List list = this.B;
        int iHashCode = (iD + (list != null ? list.hashCode() : 0)) * 31;
        gt5 gt5Var2 = this.C;
        int iHashCode2 = (iHashCode + (gt5Var2 != null ? gt5Var2.hashCode() : 0)) * 29791;
        gt5 gt5Var3 = this.E;
        return iHashCode2 + (gt5Var3 != null ? gt5Var3.hashCode() : 0);
    }
}
