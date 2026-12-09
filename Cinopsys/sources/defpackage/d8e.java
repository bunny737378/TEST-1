package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d8e {
    public final rr9 a;
    public final boolean b;
    public final ci7 c;
    public final w7e d;
    public d8e e;
    public final int f;

    public d8e(rr9 rr9Var, boolean z, ci7 ci7Var, w7e w7eVar) {
        this.a = rr9Var;
        this.b = z;
        this.c = ci7Var;
        this.d = w7eVar;
        this.f = ci7Var.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final b1d a(gca gcaVar) {
        ?? K;
        d8e d8eVarL = l();
        if (d8eVarL == null) {
            return b1d.e;
        }
        rr9 rr9Var = (rr9) d8eVarL.c.Y.g;
        if ((rr9Var.v & 8) == 0) {
            K = 0;
            break;
        }
        loop0: while (true) {
            if (rr9Var != null) {
                if ((rr9Var.u & 8) != 0) {
                    K = rr9Var;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof b8e) {
                            if (((b8e) K).o()) {
                                break loop0;
                            }
                        } else if ((K.u & 8) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var2 = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var2 != null) {
                                if ((rr9Var2.u & 8) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var2;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                                rr9Var2 = rr9Var2.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                }
                if ((rr9Var.v & 8) != 0) {
                    rr9Var = rr9Var.x;
                }
            }
            K = 0;
            break;
        }
        b8e b8eVar = (b8e) K;
        gca gcaVarP = b8eVar != null ? rn3.P(b8eVar, 8) : null;
        return gcaVarP == null ? d8eVarL.a(gcaVar) : gcaVarP.W(gcaVar, true);
    }

    public final d8e b(hgd hgdVar, gt5 gt5Var) {
        w7e w7eVar = new w7e();
        w7eVar.u = false;
        w7eVar.v = false;
        gt5Var.j(w7eVar);
        d8e d8eVar = new d8e(new c8e(gt5Var), false, new ci7(this.f + (hgdVar != null ? 1000000000 : 2000000000), true), w7eVar);
        d8eVar.e = this;
        return d8eVar;
    }

    public final void c(ci7 ci7Var, ArrayList arrayList) {
        h4a h4aVarZ = ci7Var.z();
        Object[] objArr = h4aVarZ.q;
        int i = h4aVarZ.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            if (ci7Var2.J() && !ci7Var2.j0) {
                if (ci7Var2.Y.d(8)) {
                    arrayList.add(v7h.F(ci7Var2, this.b));
                } else {
                    c(ci7Var2, arrayList);
                }
            }
        }
    }

    public final gca d() {
        if (!n()) {
            b8e b8eVarF = f();
            return b8eVarF != null ? rn3.P(b8eVarF, 8) : (b27) this.c.Y.d;
        }
        d8e d8eVarL = l();
        if (d8eVarL != null) {
            return d8eVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            d8e d8eVar = (d8e) arrayList.get(size2);
            if (d8eVar.o()) {
                arrayList2.add(d8eVar);
            } else if (!d8eVar.d.v) {
                d8eVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [rr9] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final b8e f() {
        ?? K;
        boolean z;
        boolean z2 = this.d.u;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        ci7 ci7Var = this.c;
        if (!z2) {
            rr9 rr9Var = (rr9) ci7Var.Y.g;
            if ((rr9Var.v & 8) != 0) {
                loop3: while (rr9Var != null) {
                    if ((rr9Var.u & 8) != 0) {
                        K = rr9Var;
                        ?? h4aVar = 0;
                        while (true) {
                            if (K != 0) {
                                if (K instanceof b8e) {
                                    if (((b8e) K).o()) {
                                        r4 = K;
                                    }
                                } else if ((K.u & 8) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var2 = ((sz3) K).H;
                                    int i = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var2 != null) {
                                        if ((rr9Var2.u & 8) != 0) {
                                            i++;
                                            h4aVar = h4aVar;
                                            if (i == 1) {
                                                K = rr9Var2;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var2);
                                            }
                                        }
                                        rr9Var2 = rr9Var2.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                    }
                    if ((rr9Var.v & 8) == 0) {
                        break;
                    }
                    rr9Var = rr9Var.x;
                }
            }
        } else {
            rr9 rr9Var3 = (rr9) ci7Var.Y.g;
            if ((rr9Var3.v & 8) != 0) {
                K = 0;
                while (rr9Var3 != null) {
                    if ((rr9Var3.u & 8) != 0) {
                        rr9 rr9VarK = rr9Var3;
                        h4a h4aVar2 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof b8e) {
                                b8e b8eVar = (b8e) rr9VarK;
                                ?? r0 = K;
                                if (b8eVar.o()) {
                                    r0 = K;
                                    if (b8eVar.Z0()) {
                                        return b8eVar;
                                    }
                                    if (K == 0) {
                                        r0 = b8eVar;
                                    }
                                }
                                z = false;
                                K = r0;
                            } else {
                                z = true;
                                K = K;
                            }
                            if (z && (rr9VarK.u & 8) != 0 && (rr9VarK instanceof sz3)) {
                                int i2 = 0;
                                for (rr9 rr9Var4 = ((sz3) rr9VarK).H; rr9Var4 != null; rr9Var4 = rr9Var4.x) {
                                    if ((rr9Var4.u & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            rr9VarK = rr9Var4;
                                        } else {
                                            if (h4aVar2 == null) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar2.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar2.b(rr9Var4);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar2);
                        }
                    }
                    if ((rr9Var3.v & 8) == 0) {
                        break;
                    }
                    rr9Var3 = rr9Var3.x;
                    K = K;
                }
                r4 = K;
            }
        }
        return (b8e) r4;
    }

    public final b1d g() {
        gca gcaVarD = d();
        if (gcaVarD != null) {
            if (!gcaVarD.q1().F) {
                gcaVarD = null;
            }
            if (gcaVarD != null) {
                return i53.t(gcaVarD).W(gcaVarD, true);
            }
        }
        return b1d.e;
    }

    public final b1d h() {
        gca gcaVarD = d();
        if (gcaVarD != null) {
            if (!gcaVarD.q1().F) {
                gcaVarD = null;
            }
            if (gcaVarD != null) {
                return i53.e(gcaVarD, true);
            }
        }
        return b1d.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.v) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final w7e k() {
        boolean zO = o();
        w7e w7eVar = this.d;
        if (!zO) {
            return w7eVar;
        }
        w7e w7eVar2 = new w7e();
        w7eVar2.u = w7eVar.u;
        w7eVar2.v = w7eVar.v;
        w7eVar2.q.j(w7eVar.q);
        p(new ArrayList(), w7eVar2);
        return w7eVar2;
    }

    public final d8e l() {
        ci7 ci7VarV;
        d8e d8eVar = this.e;
        if (d8eVar != null) {
            return d8eVar;
        }
        ci7 ci7Var = this.c;
        boolean z = this.b;
        if (!z) {
            ci7VarV = null;
            break;
        }
        ci7VarV = ci7Var.v();
        while (true) {
            if (ci7VarV == null) {
                ci7VarV = null;
                break;
            }
            w7e w7eVarX = ci7VarV.x();
            if (w7eVarX != null && w7eVarX.u) {
                break;
            }
            ci7VarV = ci7VarV.v();
        }
        if (ci7VarV == null) {
            for (ci7 ci7VarV2 = ci7Var.v(); ci7VarV2 != null; ci7VarV2 = ci7VarV2.v()) {
                if (ci7VarV2.Y.d(8)) {
                    ci7VarV = ci7VarV2;
                }
            }
            ci7VarV = null;
        }
        if (ci7VarV == null) {
            return null;
        }
        return v7h.F(ci7VarV, z);
    }

    public final b1d m() {
        pz3 pz3VarF = f();
        if (pz3VarF == null) {
            return ((b27) this.c.Y.d).N1();
        }
        rr9 rr9Var = ((rr9) pz3VarF).q;
        Object objG = this.d.q.g(u7e.b);
        if (objG == null) {
            objG = null;
        }
        return leg.e0(rr9Var, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.u;
    }

    public final void p(ArrayList arrayList, w7e w7eVar) {
        if (this.d.v) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            d8e d8eVar = (d8e) arrayList.get(size2);
            if (!d8eVar.o()) {
                w7eVar.f(d8eVar.d);
                d8eVar.p(arrayList, w7eVar);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return mp4.q;
        }
        c(this.c, arrayList);
        if (z) {
            w7e w7eVar = this.d;
            y3a y3aVar = w7eVar.q;
            Object objG = y3aVar.g(i8e.A);
            if (objG == null) {
                objG = null;
            }
            hgd hgdVar = (hgd) objG;
            if (hgdVar != null && w7eVar.u && !arrayList.isEmpty()) {
                arrayList.add(b(hgdVar, new iqd((Object) hgdVar, (byte) 2)));
            }
            k8e k8eVar = i8e.a;
            if (y3aVar.c(k8eVar) && !arrayList.isEmpty() && w7eVar.u) {
                Object objG2 = y3aVar.g(k8eVar);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) ql2.M0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new e60(str, (byte) 6)));
                }
            }
        }
        return arrayList;
    }
}
