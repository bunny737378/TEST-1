package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class zuf implements n13, Iterable, zc7 {
    public HashMap B;
    public a3a C;
    public int t;
    public int v;
    public int w;
    public boolean y;
    public int z;
    public int[] q = new int[0];
    public Object[] u = new Object[0];
    public final Object x = new Object();
    public ArrayList A = new ArrayList();

    public static final void l(cvf cvfVar, int i) {
        while (cvfVar.v >= 0 && cvfVar.u <= i) {
            cvfVar.O();
            cvfVar.k();
        }
    }

    public final int b(nu5 nu5Var) {
        if (this.y) {
            g13.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!nu5Var.a()) {
            gpb.a("Anchor refers to a group that was removed");
        }
        return nu5Var.a;
    }

    public final void d() {
        this.B = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final y3a f(dd0 dd0Var, p3a p3aVar) {
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        boolean z = false;
        for (?? r3 = z; r3 < i; r3++) {
            if (!p(v7h.J(((ut9) objArr[r3]).e))) {
                p3a p3aVar2 = new p3a();
                Object[] objArr2 = p3aVar.a;
                int i2 = p3aVar.b;
                for (?? r4 = z; r4 < i2; r4++) {
                    Object obj = objArr2[r4];
                    if (p(v7h.J(((ut9) obj).e))) {
                        p3aVar2.b(obj);
                    }
                }
                p3aVar = p3aVar2;
                break;
            }
        }
        p3a p3aVarD0 = cs4.d0(p3aVar, new tof((Object) this, (byte) 2));
        if (p3aVarD0.j()) {
            y3a y3aVar = cod.b;
            y3aVar.getClass();
            return y3aVar;
        }
        long[] jArr = cod.a;
        y3a y3aVar2 = new y3a();
        cvf cvfVarO = o();
        try {
            Object[] objArr3 = p3aVarD0.a;
            int i3 = p3aVarD0.b;
            for (?? r5 = z; r5 < i3; r5++) {
                ut9 ut9Var = (ut9) objArr3[r5];
                int iC = cvfVarO.c(v7h.J(ut9Var.e));
                int iG = cvfVarO.G(cvfVarO.b, iC);
                l(cvfVarO, iG);
                l(cvfVarO, iG);
                while (true) {
                    int i4 = cvfVarO.t;
                    if (i4 == iG) {
                        break;
                    }
                    if (i4 == cvfVarO.u) {
                        g13.a("Unexpected slot table structure");
                        break;
                    }
                    if (iG < cvfVarO.u(i4) + i4) {
                        cvfVarO.R();
                    } else {
                        cvfVarO.N();
                    }
                }
                cvfVarO.R();
                cvfVarO.a(iC - cvfVarO.t);
                y3aVar2.m(ut9Var, g13.c(ut9Var.c, ut9Var, cvfVarO, dd0Var));
            }
            l(cvfVarO, Integer.MAX_VALUE);
            boolean z2 = true;
            return y3aVar2;
        } finally {
            cvfVarO.f(z);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c66(this, 0, this.t);
    }

    public final yuf m() {
        if (this.y) {
            ds.r("Cannot read while a writer is pending");
            return null;
        }
        this.w++;
        return new yuf(this);
    }

    public final cvf o() {
        if (this.y) {
            g13.a("Cannot start a writer when another writer is pending");
        }
        if (this.w > 0) {
            g13.a("Cannot start a writer when a reader is pending");
        }
        this.y = true;
        this.z++;
        return new cvf(this);
    }

    public final boolean p(nu5 nu5Var) {
        int iC;
        return nu5Var.a() && (iC = bvf.c(this.A, nu5Var.a, this.t)) >= 0 && e77.i(this.A.get(iC), nu5Var);
    }

    public final wu5 q(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.B;
        if (map != null) {
            if (this.y) {
                g13.a("use active SlotWriter to crate an anchor for location instead");
            }
            nu5 nu5Var = (i < 0 || i >= (i2 = this.t) || (iC = bvf.c((arrayList = this.A), i, i2)) < 0) ? null : (nu5) arrayList.get(iC);
            if (nu5Var != null) {
                return (wu5) map.get(nu5Var);
            }
        }
        return null;
    }
}
