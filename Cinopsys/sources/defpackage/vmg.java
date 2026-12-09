package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class vmg implements y01 {
    public final n5g a;

    public vmg() {
        vc7 vc7Var = ef8.b;
        this.a = o5g.a(atg.a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f0 A[Catch: all -> 0x017b, TryCatch #6 {all -> 0x017b, blocks: (B:55:0x0119, B:49:0x00e8, B:51:0x00f0, B:52:0x0103), top: B:92:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[Catch: all -> 0x0176, TryCatch #2 {all -> 0x0176, blocks: (B:62:0x0144, B:64:0x0156, B:65:0x0162, B:68:0x016f), top: B:84:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v5, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v6, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v7, types: [vmg] */
    /* JADX WARN: Type inference failed for: r1v8, types: [vmg] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16, types: [dtg] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dtg] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dtg] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    public static Object q(vmg vmgVar, la3 la3Var) throws Throwable {
        umg umgVar;
        dtg dtgVar;
        ?? btgVar;
        dtg dtgVar2;
        smg smgVar;
        dtg dtgVar3;
        smg smgVar2;
        smg smgVar3;
        smg smgVar4;
        int i;
        int i2;
        dtg dtgVar4;
        smg smgVar5;
        smg smgVar6;
        smg smgVar7;
        smg smgVar8;
        Object objN;
        ?? r1 = vmgVar;
        if (la3Var instanceof umg) {
            umgVar = (umg) la3Var;
            int i3 = umgVar.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                umgVar.C = i3 - Integer.MIN_VALUE;
            } else {
                umgVar = new umg(r1, la3Var);
            }
        } else {
            umgVar = new umg(r1, la3Var);
        }
        Object objS = umgVar.A;
        int i4 = umgVar.C;
        ?? r7 = 2;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    try {
                        if (i4 == 3) {
                            smg smgVar9 = umgVar.y;
                            smg smgVar10 = umgVar.x;
                            dtg dtgVar5 = umgVar.w;
                            vmg vmgVar2 = umgVar.v;
                            d26.N(objS);
                            smgVar6 = smgVar10;
                            smgVar3 = smgVar9;
                            r1 = vmgVar2;
                            dtgVar3 = dtgVar5;
                            smgVar7 = smgVar6;
                            smgVar4 = (smg) objS;
                            umgVar.v = r1;
                            umgVar.w = dtgVar3;
                            umgVar.x = smgVar7;
                            umgVar.y = smgVar3;
                            umgVar.z = smgVar4;
                            umgVar.C = 4;
                            if (r1.p(umgVar) != jc3Var) {
                                smgVar5 = smgVar7;
                                dtgVar4 = dtgVar3;
                                r1 = r1;
                                umgVar.v = r1;
                                umgVar.w = dtgVar4;
                                umgVar.x = smgVar5;
                                umgVar.y = smgVar3;
                                umgVar.z = smgVar4;
                                umgVar.C = 5;
                                if (r1.t(umgVar) != jc3Var) {
                                    smgVar2 = smgVar5;
                                    btgVar = dtgVar4;
                                    r1 = r1;
                                    i = smgVar2.a + smgVar3.a + smgVar4.a;
                                    i2 = smgVar2.c + smgVar3.c + smgVar4.c;
                                    btgVar = btgVar;
                                    if (i2 > 0) {
                                        gu3 gu3Var = gu3.a;
                                        btgVar = new btg(i, i2, gu3.A());
                                    }
                                    v1d v1dVar = new v1d(i, smgVar2.b + smgVar3.b + smgVar4.b, i2, i2 > 0);
                                    r1.l(btgVar);
                                    return v1dVar;
                                }
                            }
                            return jc3Var;
                        }
                        if (i4 == 4) {
                            smg smgVar11 = umgVar.z;
                            smgVar3 = umgVar.y;
                            smgVar5 = umgVar.x;
                            dtgVar4 = umgVar.w;
                            vmg vmgVar3 = umgVar.v;
                            d26.N(objS);
                            smgVar4 = smgVar11;
                            r1 = vmgVar3;
                            try {
                                umgVar.v = r1;
                                umgVar.w = dtgVar4;
                                umgVar.x = smgVar5;
                                umgVar.y = smgVar3;
                                umgVar.z = smgVar4;
                                umgVar.C = 5;
                                if (r1.t(umgVar) != jc3Var) {
                                    smgVar2 = smgVar5;
                                    btgVar = dtgVar4;
                                    r1 = r1;
                                    i = smgVar2.a + smgVar3.a + smgVar4.a;
                                    i2 = smgVar2.c + smgVar3.c + smgVar4.c;
                                    btgVar = btgVar;
                                    if (i2 > 0) {
                                        gu3 gu3Var2 = gu3.a;
                                        btgVar = new btg(i, i2, gu3.A());
                                    }
                                    v1d v1dVar2 = new v1d(i, smgVar2.b + smgVar3.b + smgVar4.b, i2, i2 > 0);
                                    r1.l(btgVar);
                                    return v1dVar2;
                                }
                                return jc3Var;
                            } catch (Throwable th) {
                                th = th;
                                btgVar = dtgVar4;
                            }
                        } else {
                            if (i4 != 5) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            smg smgVar12 = umgVar.z;
                            smgVar3 = umgVar.y;
                            smgVar2 = umgVar.x;
                            btgVar = umgVar.w;
                            vmg vmgVar4 = umgVar.v;
                            try {
                                d26.N(objS);
                                smgVar4 = smgVar12;
                                r1 = vmgVar4;
                                btgVar = btgVar;
                                try {
                                    i = smgVar2.a + smgVar3.a + smgVar4.a;
                                    i2 = smgVar2.c + smgVar3.c + smgVar4.c;
                                    btgVar = btgVar;
                                    if (i2 > 0) {
                                        gu3 gu3Var3 = gu3.a;
                                        btgVar = new btg(i, i2, gu3.A());
                                    }
                                    v1d v1dVar3 = new v1d(i, smgVar2.b + smgVar3.b + smgVar4.b, i2, i2 > 0);
                                    r1.l(btgVar);
                                    return v1dVar3;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r1 = vmgVar4;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        btgVar = 3;
                        r1 = r7;
                    }
                } else {
                    smg smgVar13 = umgVar.x;
                    dtg dtgVar6 = umgVar.w;
                    vmg vmgVar5 = umgVar.v;
                    try {
                        d26.N(objS);
                        dtgVar2 = dtgVar6;
                        smgVar = smgVar13;
                        r1 = vmgVar5;
                        dtgVar3 = dtgVar2;
                        try {
                            smgVar8 = (smg) objS;
                            if (r1.m()) {
                                r1.l(new ctg(cng.C, (nlg) null, (String) null, 0, 0, (String) null, 126));
                            }
                            umgVar.v = r1;
                            umgVar.w = dtgVar3;
                            umgVar.x = smgVar;
                            umgVar.y = smgVar8;
                            umgVar.C = 3;
                            objN = r1.n(umgVar);
                            if (objN != jc3Var) {
                                smgVar6 = smgVar;
                                smgVar3 = smgVar8;
                                objS = objN;
                                r1 = r1;
                                smgVar7 = smgVar6;
                                smgVar4 = (smg) objS;
                                umgVar.v = r1;
                                umgVar.w = dtgVar3;
                                umgVar.x = smgVar7;
                                umgVar.y = smgVar3;
                                umgVar.z = smgVar4;
                                umgVar.C = 4;
                                if (r1.p(umgVar) != jc3Var) {
                                    smgVar5 = smgVar7;
                                    dtgVar4 = dtgVar3;
                                    r1 = r1;
                                    umgVar.v = r1;
                                    umgVar.w = dtgVar4;
                                    umgVar.x = smgVar5;
                                    umgVar.y = smgVar3;
                                    umgVar.z = smgVar4;
                                    umgVar.C = 5;
                                    if (r1.t(umgVar) != jc3Var) {
                                        smgVar2 = smgVar5;
                                        btgVar = dtgVar4;
                                        r1 = r1;
                                        i = smgVar2.a + smgVar3.a + smgVar4.a;
                                        i2 = smgVar2.c + smgVar3.c + smgVar4.c;
                                        btgVar = btgVar;
                                        if (i2 > 0) {
                                            gu3 gu3Var4 = gu3.a;
                                            btgVar = new btg(i, i2, gu3.A());
                                        }
                                        v1d v1dVar4 = new v1d(i, smgVar2.b + smgVar3.b + smgVar4.b, i2, i2 > 0);
                                        r1.l(btgVar);
                                        return v1dVar4;
                                    }
                                }
                            }
                            return jc3Var;
                        } catch (Throwable th5) {
                            th = th5;
                            btgVar = dtgVar3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        btgVar = dtgVar6;
                        r7 = vmgVar5;
                        r1 = r7;
                    }
                }
                r1 = r7;
            } else {
                dtg dtgVar7 = umgVar.w;
                vmg vmgVar6 = umgVar.v;
                try {
                    d26.N(objS);
                    dtgVar = dtgVar7;
                    r1 = vmgVar6;
                } catch (Throwable th7) {
                    th = th7;
                    btgVar = dtgVar7;
                    r1 = vmgVar6;
                }
            }
            r1.l(btgVar);
            throw th;
        }
        d26.N(objS);
        dtgVar = atg.a;
        try {
            r1.l(new ctg(cng.A, (nlg) null, (String) null, 0, 0, (String) null, 126));
            umgVar.v = r1;
            umgVar.w = dtgVar;
            umgVar.C = 1;
            objS = r1.s(umgVar);
            r1 = r1;
            if (objS != jc3Var) {
            }
            return jc3Var;
        } catch (Throwable th8) {
            th = th8;
            btgVar = dtgVar;
        }
        smg smgVar14 = (smg) objS;
        r1.l(new ctg(cng.B, (nlg) null, (String) null, 0, 0, (String) null, 126));
        umgVar.v = r1;
        umgVar.w = dtgVar;
        umgVar.x = smgVar14;
        umgVar.C = 2;
        Object objR = r1.r(umgVar);
        if (objR != jc3Var) {
            dtgVar2 = dtgVar;
            smgVar = smgVar14;
            objS = objR;
            r1 = r1;
            dtgVar3 = dtgVar2;
            smgVar8 = (smg) objS;
            if (r1.m()) {
                r1.l(new ctg(cng.C, (nlg) null, (String) null, 0, 0, (String) null, 126));
            }
            umgVar.v = r1;
            umgVar.w = dtgVar3;
            umgVar.x = smgVar;
            umgVar.y = smgVar8;
            umgVar.C = 3;
            objN = r1.n(umgVar);
            if (objN != jc3Var) {
                smgVar6 = smgVar;
                smgVar3 = smgVar8;
                objS = objN;
                r1 = r1;
                smgVar7 = smgVar6;
                smgVar4 = (smg) objS;
                umgVar.v = r1;
                umgVar.w = dtgVar3;
                umgVar.x = smgVar7;
                umgVar.y = smgVar3;
                umgVar.z = smgVar4;
                umgVar.C = 4;
                if (r1.p(umgVar) != jc3Var) {
                    smgVar5 = smgVar7;
                    dtgVar4 = dtgVar3;
                    r1 = r1;
                    umgVar.v = r1;
                    umgVar.w = dtgVar4;
                    umgVar.x = smgVar5;
                    umgVar.y = smgVar3;
                    umgVar.z = smgVar4;
                    umgVar.C = 5;
                    if (r1.t(umgVar) != jc3Var) {
                        smgVar2 = smgVar5;
                        btgVar = dtgVar4;
                        r1 = r1;
                        i = smgVar2.a + smgVar3.a + smgVar4.a;
                        i2 = smgVar2.c + smgVar3.c + smgVar4.c;
                        btgVar = btgVar;
                        if (i2 > 0) {
                            gu3 gu3Var5 = gu3.a;
                            btgVar = new btg(i, i2, gu3.A());
                        }
                        v1d v1dVar5 = new v1d(i, smgVar2.b + smgVar3.b + smgVar4.b, i2, i2 > 0);
                        r1.l(btgVar);
                        return v1dVar5;
                    }
                }
            }
        }
        return jc3Var;
    }

    @Override // defpackage.y01
    public Object b(ja3 ja3Var) {
        return q(this, (la3) ja3Var);
    }

    @Override // defpackage.y01
    public rg5 c() {
        return rn3.s(this.a);
    }

    public void l(dtg dtgVar) {
        dtgVar.getClass();
        this.a.n(null, dtgVar);
    }

    public boolean m() {
        return false;
    }

    public Object n(ja3 ja3Var) {
        return smg.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(qgh qghVar, la3 la3Var) {
        tmg tmgVar;
        if (la3Var instanceof tmg) {
            tmgVar = (tmg) la3Var;
            int i = tmgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tmgVar.x = i - Integer.MIN_VALUE;
            } else {
                tmgVar = new tmg(this, la3Var);
            }
        } else {
            tmgVar = new tmg(this, la3Var);
        }
        Object obj = tmgVar.v;
        int i2 = tmgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ut5 f7eVar = new f7e(this, (byte) 9);
            tmgVar.x = 1;
            Object objD = qghVar.d(f7eVar, tmgVar);
            Object obj2 = jc3.q;
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public abstract Object p(umg umgVar);

    public abstract Object r(ja3 ja3Var);

    public abstract Object s(ja3 ja3Var);

    public Object t(ja3 ja3Var) {
        return woi.a;
    }
}
