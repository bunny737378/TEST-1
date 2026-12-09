package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ur9 extends pz3 {
    default void F0(fgc fgcVar, Object obj) {
        if (p0() == op4.l) {
            j17.a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!p0().l(fgcVar)) {
            j17.a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + fgcVar + " was not found.");
        }
        p0().d0(fgcVar, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [pz3, ur9] */
    default Object R(fgc fgcVar) {
        aca acaVar;
        rr9 rr9Var = (rr9) this;
        if (!rr9Var.q.F) {
            j17.a("ModifierLocal accessed from an unattached node");
        }
        if (!rr9Var.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var2 = rr9Var.q.w;
        ci7 ci7VarS = rn3.S(this);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 32) != 0) {
                while (rr9Var2 != null) {
                    if ((rr9Var2.u & 32) != 0) {
                        ?? K = rr9Var2;
                        ?? h4aVar = 0;
                        while (K != 0) {
                            if (K instanceof ur9) {
                                ur9 ur9Var = (ur9) K;
                                if (ur9Var.p0().l(fgcVar)) {
                                    return ur9Var.p0().B(fgcVar);
                                }
                            } else if ((K.u & 32) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var3 = ((sz3) K).H;
                                int i = 0;
                                K = K;
                                h4aVar = h4aVar;
                                while (rr9Var3 != null) {
                                    if ((rr9Var3.u & 32) != 0) {
                                        i++;
                                        h4aVar = h4aVar;
                                        if (i == 1) {
                                            K = rr9Var3;
                                        } else {
                                            if (h4aVar == 0) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (K != 0) {
                                                h4aVar.b(K);
                                                K = 0;
                                            }
                                            h4aVar.b(rr9Var3);
                                        }
                                    }
                                    rr9Var3 = rr9Var3.x;
                                    K = K;
                                    h4aVar = h4aVar;
                                }
                                if (i != 1) {
                                }
                            }
                            K = rn3.K(h4aVar);
                        }
                    }
                    rr9Var2 = rr9Var2.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return fgcVar.a.b();
    }

    default bf3 p0() {
        return op4.l;
    }
}
