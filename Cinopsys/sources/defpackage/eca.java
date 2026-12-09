package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eca implements fca {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.fca
    public final boolean c(rr9 rr9Var) {
        ?? h4aVar = 0;
        while (rr9Var != 0) {
            if (rr9Var instanceof nmb) {
                ((nmb) rr9Var).e0();
            } else if ((rr9Var.u & 16) != 0 && (rr9Var instanceof sz3)) {
                rr9 rr9Var2 = ((sz3) rr9Var).H;
                int i = 0;
                h4aVar = h4aVar;
                rr9Var = rr9Var;
                while (rr9Var2 != null) {
                    if ((rr9Var2.u & 16) != 0) {
                        i++;
                        h4aVar = h4aVar;
                        if (i == 1) {
                            rr9Var = rr9Var2;
                        } else {
                            if (h4aVar == 0) {
                                h4aVar = new h4a(0, new rr9[16]);
                            }
                            if (rr9Var != 0) {
                                h4aVar.b(rr9Var);
                                rr9Var = 0;
                            }
                            h4aVar.b(rr9Var2);
                        }
                    }
                    rr9Var2 = rr9Var2.x;
                    h4aVar = h4aVar;
                    rr9Var = rr9Var;
                }
                if (i != 1) {
                }
            }
            rr9Var = rn3.K(h4aVar);
        }
        return false;
    }

    @Override // defpackage.fca
    public final int d() {
        return 16;
    }

    @Override // defpackage.fca
    public final void f(ci7 ci7Var, long j, jf6 jf6Var, int i, boolean z) {
        ci7Var.B(j, jf6Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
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
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // defpackage.fca
    public final boolean j(jf6 jf6Var, ci7 ci7Var) {
        gca gcaVar = (gca) ci7Var.Y.e;
        gcaVar.getClass();
        rr9 rr9VarT1 = gcaVar.t1(hca.g(16));
        if (rr9VarT1 != null && rr9VarT1.F) {
            if (!rr9VarT1.q.F) {
                j17.c("visitLocalDescendants called on an unattached node");
            }
            rr9 rr9Var = rr9VarT1.q;
            if ((rr9Var.v & 16) != 0) {
                while (rr9Var != null) {
                    if ((rr9Var.u & 16) != 0) {
                        ?? K = rr9Var;
                        ?? h4aVar = 0;
                        while (K != 0) {
                            if (K instanceof nmb) {
                                if (((nmb) K).R0()) {
                                    jf6Var.u = jf6Var.q.b - 1;
                                    return true;
                                }
                            } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var2 = ((sz3) K).H;
                                int i = 0;
                                K = K;
                                h4aVar = h4aVar;
                                while (rr9Var2 != null) {
                                    if ((rr9Var2.u & 16) != 0) {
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
                    rr9Var = rr9Var.x;
                }
            }
        }
        return false;
    }

    @Override // defpackage.fca
    public final boolean k(ci7 ci7Var) {
        return true;
    }
}
