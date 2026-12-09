package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ltg extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ utg B;
    public final /* synthetic */ rmg C;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltg(utg utgVar, rmg rmgVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.B = utgVar;
        this.C = rmgVar;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ltg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ltg ltgVar = new ltg(this.A, this.B, this.C, ja3Var, (byte) 0);
                ltgVar.z = obj;
                return ltgVar;
            case 1:
                ltg ltgVar2 = new ltg(this.A, this.B, this.C, ja3Var, (byte) 1);
                ltgVar2.z = obj;
                return ltgVar2;
            default:
                ltg ltgVar3 = new ltg(this.B, this.C, this.A, ja3Var);
                ltgVar3.z = obj;
                return ltgVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        Throwable th3;
        jjd jjdVar3;
        byte b = this.w;
        String str = this.A;
        rmg rmgVar = this.C;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM sync_queue\n        WHERE backend_id = ?\n        AND operation_type = ?\n        AND media_type = 'COMMENT'\n    ");
                    try {
                        jjdVarF0.A(1, str);
                        hi2 hi2Var = this.B.c;
                        jjdVarF0.A(2, hi2.l(rmgVar));
                        jjdVarF0.Z();
                        this.z = null;
                        this.x = jjdVarF0;
                        this.y = true;
                        Integer numQ = e9e.q(bjdVar);
                        if (numQ == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ;
                        jjdVar = jjdVarF0;
                    } catch (Throwable th4) {
                        th = th4;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) obj).intValue());
            case 1:
                bjd bjdVar2 = (bjd) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("\n        DELETE FROM sync_queue\n        WHERE backend_id = ?\n        AND operation_type = ?\n        AND media_type = 'LIST'\n    ");
                    try {
                        jjdVarF1.A(1, str);
                        jjdVarF1.A(2, rmgVar.name());
                        jjdVarF1.Z();
                        this.z = null;
                        this.x = jjdVarF1;
                        this.y = true;
                        Integer numQ2 = e9e.q(bjdVar2);
                        if (numQ2 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ2;
                        jjdVar2 = jjdVarF1;
                    } catch (Throwable th6) {
                        th2 = th6;
                        jjdVar2 = jjdVarF1;
                        jjdVar2.close();
                        throw th2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar2 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th7) {
                        th2 = th7;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
            default:
                bjd bjdVar3 = (bjd) this.z;
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF2 = bjdVar3.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = 'EPISODE'\n        AND backend_id = ?\n    ");
                    try {
                        jjdVarF2.A(1, rmgVar.name());
                        jjdVarF2.A(2, str);
                        jjdVarF2.Z();
                        this.z = null;
                        this.x = jjdVarF2;
                        this.y = true;
                        Integer numQ3 = e9e.q(bjdVar3);
                        if (numQ3 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ3;
                        jjdVar3 = jjdVarF2;
                    } catch (Throwable th8) {
                        th3 = th8;
                        jjdVar3 = jjdVarF2;
                        jjdVar3.close();
                        throw th3;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar3 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th9) {
                        th3 = th9;
                        jjdVar3.close();
                        throw th3;
                    }
                }
                return lra.l(jjdVar3, ((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ltg(String str, utg utgVar, rmg rmgVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = str;
        this.B = utgVar;
        this.C = rmgVar;
    }
}
