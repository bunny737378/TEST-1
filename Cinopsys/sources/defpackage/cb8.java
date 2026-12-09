package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cb8 extends ojg implements ut5 {
    public final /* synthetic */ ob8 A;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb8(ob8 ob8Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        switch (b) {
            case 1:
                vh9 vh9Var = wh9.Companion;
                this.A = ob8Var;
                super(2, ja3Var);
                break;
            default:
                vh9 vh9Var2 = wh9.Companion;
                this.A = ob8Var;
                break;
        }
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
        }
        return ((cb8) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ob8 ob8Var = this.A;
        switch (b) {
            case 0:
                vh9 vh9Var = wh9.Companion;
                cb8 cb8Var = new cb8(ob8Var, ja3Var, (byte) 0);
                cb8Var.z = obj;
                return cb8Var;
            default:
                vh9 vh9Var2 = wh9.Companion;
                cb8 cb8Var2 = new cb8(ob8Var, ja3Var, (byte) 1);
                cb8Var2.z = obj;
                return cb8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        byte b = this.w;
        ob8 ob8Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        UPDATE local_list_items SET rating = (\n            SELECT m.rating FROM movies m WHERE m.backend_id = local_list_items.backend_id\n        )\n        WHERE media_type = ? AND EXISTS (\n            SELECT 1 FROM movies m WHERE m.backend_id = local_list_items.backend_id\n              AND m.rating IS NOT NULL AND m.rating IS NOT local_list_items.rating\n        )\n    ");
                    try {
                        hi2 hi2Var = ob8Var.c;
                        vh9 vh9Var = wh9.Companion;
                        jjdVarF0.A(1, "MOVIE");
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
                    } catch (Throwable th3) {
                        th = th3;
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
                    } catch (Throwable th4) {
                        th = th4;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) obj).intValue());
            default:
                bjd bjdVar2 = (bjd) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE local_list_items SET rating = (\n            SELECT s.rating FROM shows s WHERE s.backend_id = local_list_items.backend_id\n        )\n        WHERE media_type = ? AND EXISTS (\n            SELECT 1 FROM shows s WHERE s.backend_id = local_list_items.backend_id\n              AND s.rating IS NOT NULL AND s.rating IS NOT local_list_items.rating\n        )\n    ");
                    try {
                        hi2 hi2Var2 = ob8Var.c;
                        vh9 vh9Var2 = wh9.Companion;
                        jjdVarF1.A(1, "SHOW");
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
                    } catch (Throwable th5) {
                        th2 = th5;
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
                    } catch (Throwable th6) {
                        th2 = th6;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
        }
    }
}
