package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class su4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(Integer num, Double d, String str, boolean z, String str2, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = num;
        this.D = d;
        this.z = str;
        this.x = z;
        this.E = str2;
        this.A = i;
        this.B = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((su4) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                return ((su4) v(ja3Var, bjdVar)).x(woiVar);
            case 2:
                return ((su4) v(ja3Var, bjdVar)).x(woiVar);
            default:
                return ((su4) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.E;
        switch (b) {
            case 0:
                int i = this.A;
                int i2 = this.B;
                su4 su4Var = new su4((Integer) this.C, (Double) obj2, this.z, this.x, (String) obj3, i, i2, ja3Var);
                su4Var.y = obj;
                return su4Var;
            case 1:
                vh9 vh9Var = wh9.Companion;
                su4 su4Var2 = new su4((utg) obj2, (rmg) obj3, this.z, this.A, this.B, ja3Var);
                su4Var2.y = obj;
                return su4Var2;
            case 2:
                vh9 vh9Var2 = wh9.Companion;
                su4 su4Var3 = new su4((utg) obj2, this.z, this.A, this.B, (String) obj3, ja3Var);
                su4Var3.y = obj;
                return su4Var3;
            default:
                su4 su4Var4 = new su4(this.z, (String) obj3, this.A, this.B, (String) obj2, ja3Var);
                su4Var4.y = obj;
                return su4Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        jjd jjdVar;
        Object objQ;
        jjd jjdVar2;
        Object objQ2;
        jjd jjdVar3;
        Object objQ3;
        byte b = this.w;
        Object obj2 = this.D;
        jc3 jc3Var = jc3.q;
        int i = this.B;
        int i2 = this.A;
        Object obj3 = this.E;
        String str = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE episodes SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = ? WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?");
                try {
                    Integer num = (Integer) this.C;
                    if (num == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.e(1, num.intValue());
                    }
                    Double d = (Double) obj2;
                    if (d == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.h(d.doubleValue(), 2);
                    }
                    if (str == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str);
                    }
                    jjdVarF0.e(4, this.x ? 1L : 0L);
                    jjdVarF0.A(5, (String) obj3);
                    jjdVarF0.e(6, i2);
                    jjdVarF0.e(7, i);
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0("\n        DELETE FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n    ");
                    try {
                        jjdVarF1.A(1, ((rmg) obj3).name());
                        vh9 vh9Var = wh9.Companion;
                        jjdVarF1.A(2, "EPISODE");
                        jjdVarF1.A(3, str);
                        jjdVarF1.e(4, i2);
                        jjdVarF1.e(5, i);
                        jjdVarF1.Z();
                        this.y = null;
                        this.C = jjdVarF1;
                        this.x = true;
                        objQ = e9e.q(bjdVar2);
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF1;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF1;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.C;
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
            case 2:
                bjd bjdVar3 = (bjd) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF2 = bjdVar3.f0("\n        DELETE FROM sync_queue WHERE id = (\n            SELECT id FROM sync_queue\n            WHERE operation_type = ? AND media_type = ? AND backend_id = ?\n            AND season_number = ? AND episode_number = ?\n            AND watched_at = ?\n            ORDER BY created_at DESC LIMIT 1\n        )\n    ");
                    try {
                        jjdVarF2.A(1, "ADD_HISTORY");
                        vh9 vh9Var2 = wh9.Companion;
                        jjdVarF2.A(2, "EPISODE");
                        jjdVarF2.A(3, str);
                        jjdVarF2.e(4, i2);
                        jjdVarF2.e(5, i);
                        jjdVarF2.A(6, (String) obj3);
                        jjdVarF2.Z();
                        this.y = null;
                        this.C = jjdVarF2;
                        this.x = true;
                        objQ2 = e9e.q(bjdVar3);
                        if (objQ2 == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar2 = jjdVarF2;
                    } catch (Throwable th3) {
                        th = th3;
                        jjdVar2 = jjdVarF2;
                        jjdVar2.close();
                        throw th;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar2 = (jjd) this.C;
                    try {
                        d26.N(obj);
                        objQ2 = obj;
                    } catch (Throwable th4) {
                        th = th4;
                        jjdVar2.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar2, ((Number) objQ2).intValue());
            default:
                bjd bjdVar4 = (bjd) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF3 = bjdVar4.f0("UPDATE watch_history SET backend_history_id = ?, provenance = 'SYNCED', kind = 'REWATCH' WHERE id = (SELECT id FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'episode' AND show_backend_id = ? AND season_number = ? AND episode_number = ? AND watched_at = ? ORDER BY id LIMIT 1)");
                    try {
                        jjdVarF3.A(1, str);
                        jjdVarF3.A(2, (String) obj3);
                        jjdVarF3.e(3, i2);
                        jjdVarF3.e(4, i);
                        jjdVarF3.A(5, (String) obj2);
                        jjdVarF3.Z();
                        this.y = null;
                        this.C = jjdVarF3;
                        this.x = true;
                        objQ3 = e9e.q(bjdVar4);
                        if (objQ3 == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar3 = jjdVarF3;
                    } catch (Throwable th5) {
                        th = th5;
                        jjdVar3 = jjdVarF3;
                        jjdVar3.close();
                        throw th;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar3 = (jjd) this.C;
                    try {
                        d26.N(obj);
                        objQ3 = obj;
                    } catch (Throwable th6) {
                        th = th6;
                        jjdVar3.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar3, ((Number) objQ3).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(utg utgVar, String str, int i, int i2, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        vh9 vh9Var = wh9.Companion;
        this.D = utgVar;
        this.z = str;
        this.A = i;
        this.B = i2;
        this.E = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(utg utgVar, rmg rmgVar, String str, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        vh9 vh9Var = wh9.Companion;
        this.D = utgVar;
        this.E = rmgVar;
        this.z = str;
        this.A = i;
        this.B = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(String str, String str2, int i, int i2, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = str;
        this.E = str2;
        this.A = i;
        this.B = i2;
        this.D = str3;
    }
}
