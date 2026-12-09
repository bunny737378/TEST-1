package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ntg extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ntg(long j, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = j;
        this.B = str;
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
        return ((ntg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ntg ntgVar = new ntg(this.A, this.B, ja3Var, (byte) 0);
                ntgVar.z = obj;
                return ntgVar;
            default:
                ntg ntgVar2 = new ntg(this.A, this.B, ja3Var, (byte) 1);
                ntgVar2.z = obj;
                return ntgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        byte b = this.w;
        String str = this.B;
        long j = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("DELETE FROM sync_queue WHERE id = ? AND payload IS ?");
                    try {
                        jjdVarF0.e(1, j);
                        if (str == null) {
                            jjdVarF0.j(2);
                        } else {
                            jjdVarF0.A(2, str);
                        }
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
                    jjd jjdVarF1 = bjdVar2.f0("UPDATE sync_queue SET last_error = ? WHERE id = ? AND payload IS ?");
                    try {
                        jjdVarF1.A(1, "error_wetrakr_waiting_for_play");
                        jjdVarF1.e(2, j);
                        if (str == null) {
                            jjdVarF1.j(3);
                        } else {
                            jjdVarF1.A(3, str);
                        }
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
