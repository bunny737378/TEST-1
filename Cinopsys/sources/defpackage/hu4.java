package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hu4 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu4(int i, ja3 ja3Var, String str) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.B = i;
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((hu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        int i = this.B;
        switch (b) {
            case 0:
                hu4 hu4Var = new hu4(str, i, ja3Var, (byte) 0);
                hu4Var.z = obj;
                return hu4Var;
            case 1:
                hu4 hu4Var2 = new hu4(str, i, ja3Var, (byte) 1);
                hu4Var2.z = obj;
                return hu4Var2;
            case 2:
                hu4 hu4Var3 = new hu4(str, i, ja3Var, (byte) 2);
                hu4Var3.z = obj;
                return hu4Var3;
            case 3:
                hu4 hu4Var4 = new hu4(str, i, ja3Var, (byte) 3);
                hu4Var4.z = obj;
                return hu4Var4;
            default:
                hu4 hu4Var5 = new hu4(i, ja3Var, str);
                hu4Var5.z = obj;
                return hu4Var5;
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
        Throwable th4;
        jjd jjdVar4;
        Throwable th5;
        jjd jjdVar5;
        byte b = this.w;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        int i = this.B;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        UPDATE episodes SET plays = plays + 1\n        WHERE show_backend_id = ? AND season_number = ? AND is_watched = 1\n    ");
                    try {
                        jjdVarF0.A(1, str);
                        jjdVarF0.e(2, i);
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
                    } catch (Throwable th6) {
                        th = th6;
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
                    } catch (Throwable th7) {
                        th = th7;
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
                    jjd jjdVarF1 = bjdVar2.f0("UPDATE people SET birthday = ? WHERE tmdb_id = ? AND birthday IS NULL");
                    try {
                        jjdVarF1.A(1, str);
                        jjdVarF1.e(2, i);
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
                    } catch (Throwable th8) {
                        th2 = th8;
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
                    } catch (Throwable th9) {
                        th2 = th9;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
            case 2:
                bjd bjdVar3 = (bjd) this.z;
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF2 = bjdVar3.f0("UPDATE seasons SET rating_remote_confirmed = 1 WHERE show_backend_id = ? AND season_number = ? AND user_rating IS NOT NULL");
                    try {
                        jjdVarF2.A(1, str);
                        jjdVarF2.e(2, i);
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
                    } catch (Throwable th10) {
                        th3 = th10;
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
                    } catch (Throwable th11) {
                        th3 = th11;
                        jjdVar3.close();
                        throw th3;
                    }
                }
                return lra.l(jjdVar3, ((Number) obj).intValue());
            case 3:
                bjd bjdVar4 = (bjd) this.z;
                boolean z4 = this.y;
                if (!z4) {
                    d26.N(obj);
                    jjd jjdVarF3 = bjdVar4.f0("DELETE FROM watch_history WHERE show_backend_id = ? AND season_number = ?");
                    try {
                        jjdVarF3.A(1, str);
                        jjdVarF3.e(2, i);
                        jjdVarF3.Z();
                        this.z = null;
                        this.x = jjdVarF3;
                        this.y = true;
                        Integer numQ4 = e9e.q(bjdVar4);
                        if (numQ4 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ4;
                        jjdVar4 = jjdVarF3;
                    } catch (Throwable th12) {
                        th4 = th12;
                        jjdVar4 = jjdVarF3;
                        jjdVar4.close();
                        throw th4;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar4 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th13) {
                        th4 = th13;
                        jjdVar4.close();
                        throw th4;
                    }
                }
                return lra.l(jjdVar4, ((Number) obj).intValue());
            default:
                bjd bjdVar5 = (bjd) this.z;
                boolean z5 = this.y;
                if (!z5) {
                    d26.N(obj);
                    jjd jjdVarF4 = bjdVar5.f0("\n        UPDATE watch_history\n        SET runtime = ?\n        WHERE media_type = 'movie'\n        AND media_backend_id = ?\n        AND runtime IS NOT ?\n    ");
                    long j = i;
                    try {
                        jjdVarF4.e(1, j);
                        jjdVarF4.A(2, str);
                        jjdVarF4.e(3, j);
                        jjdVarF4.Z();
                        this.z = null;
                        this.x = jjdVarF4;
                        this.y = true;
                        Integer numQ5 = e9e.q(bjdVar5);
                        if (numQ5 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ5;
                        jjdVar5 = jjdVarF4;
                    } catch (Throwable th14) {
                        th5 = th14;
                        jjdVar5 = jjdVarF4;
                        jjdVar5.close();
                        throw th5;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar5 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th15) {
                        th5 = th15;
                        jjdVar5.close();
                        throw th5;
                    }
                }
                return lra.l(jjdVar5, ((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hu4(String str, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = str;
        this.B = i;
    }
}
