package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e73 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 2;
    public boolean x;
    public final /* synthetic */ long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e73(tjb tjbVar, String str, long j, h5h h5hVar, z2h z2hVar, ana anaVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = tjbVar;
        this.A = str;
        this.y = j;
        this.B = h5hVar;
        this.C = z2hVar;
        this.D = anaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((e73) v((ja3) obj2, (krd) obj)).x(woiVar);
            case 1:
                return ((e73) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((e73) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        switch (b) {
            case 0:
                e73 e73Var = new e73((fri) this.A, (g73) obj4, (po1) obj3, this.y, (u97) obj2, ja3Var);
                e73Var.z = obj;
                return e73Var;
            case 1:
                return new e73((tjb) this.z, (String) this.A, this.y, (h5h) obj4, (z2h) obj3, (ana) obj2, ja3Var);
            default:
                e73 e73Var2 = new e73(this.y, (String) obj4, (String) obj3, (String) obj2, ja3Var);
                e73Var2.z = obj;
                return e73Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object objT;
        jjd jjdVar;
        Object objQ;
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.y;
        Object obj2 = this.D;
        Object obj3 = this.B;
        jc3 jc3Var = jc3.q;
        Object obj4 = this.C;
        switch (b) {
            case 0:
                po1 po1Var = (po1) obj4;
                g73 g73Var = (g73) obj3;
                fri friVar = (fri) this.A;
                krd krdVar = (krd) this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                friVar.e = g73Var.u1(po1Var, j);
                f5 f5Var = new f5(g73Var, friVar, (u97) obj2, krdVar);
                u01 u01Var = new u01((Object) g73Var, (Object) friVar, (Object) po1Var, (byte) 7);
                this.z = null;
                this.x = true;
                return friVar.a(f5Var, u01Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                ana anaVar = (ana) obj2;
                String str = (String) this.A;
                z2h z2hVar = (z2h) obj4;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    tjb tjbVar = (tjb) this.z;
                    this.x = true;
                    bkb bkbVar = (bkb) tjbVar;
                    bkbVar.getClass();
                    if (str.length() != 0) {
                        long j2 = this.y;
                        if (h5h.d(j2)) {
                            objT = null;
                        } else {
                            objT = i53.T(bkbVar.a, new zjb(bkbVar, new akb(j2, null, bkbVar, str), null), this);
                        }
                    } else {
                        objT = null;
                    }
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                    str = str;
                }
                h5h h5hVar = (h5h) objT;
                if (h5hVar == null) {
                    return woiVar;
                }
                long j3 = h5hVar.a;
                long jC = ual.c(anaVar.a((int) (j3 >> 32)), anaVar.a((int) (j3 & 4294967295L)));
                if (h5h.b(jC, (h5h) obj3) || !e77.i(z2hVar.l().a.t, str) || anaVar != z2hVar.b) {
                    return woiVar;
                }
                z2hVar.c.j(z2h.b(z2hVar.l().a, jC));
                z2hVar.v = new h5h(jC);
                return woiVar;
            default:
                String str2 = (String) obj4;
                bjd bjdVar = (bjd) this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("UPDATE watch_history SET pushed_at = ? WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'movie' AND media_backend_id = ? AND (? IS NULL OR substr(watched_at, 1, 16) = substr(?, 1, 16) OR (length(watched_at) = 10 AND watched_at = ?))");
                    try {
                        jjdVarF0.e(1, j);
                        jjdVarF0.A(2, (String) obj3);
                        if (str2 == null) {
                            jjdVarF0.j(3);
                        } else {
                            jjdVarF0.A(3, str2);
                        }
                        if (str2 == null) {
                            jjdVarF0.j(4);
                        } else {
                            jjdVarF0.A(4, str2);
                        }
                        String str3 = (String) obj2;
                        if (str3 == null) {
                            jjdVarF0.j(5);
                        } else {
                            jjdVarF0.A(5, str3);
                        }
                        jjdVarF0.Z();
                        this.z = null;
                        this.A = jjdVarF0;
                        this.x = true;
                        objQ = e9e.q(bjdVar);
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF0;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.A;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e73(long j, String str, String str2, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j;
        this.B = str;
        this.C = str2;
        this.D = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e73(fri friVar, g73 g73Var, po1 po1Var, long j, u97 u97Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = friVar;
        this.B = g73Var;
        this.C = po1Var;
        this.y = j;
        this.D = u97Var;
    }
}
