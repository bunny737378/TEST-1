package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l1j extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ long B;
    public final /* synthetic */ long C;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1j(String str, long j, long j2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = str;
        this.B = j;
        this.C = j2;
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
        return ((l1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                l1j l1jVar = new l1j(this.A, this.B, this.C, ja3Var, (byte) 0);
                l1jVar.z = obj;
                return l1jVar;
            default:
                l1j l1jVar2 = new l1j(this.A, this.B, this.C, ja3Var, (byte) 1);
                l1jVar2.z = obj;
                return l1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        byte b = this.w;
        long j = this.C;
        long j2 = this.B;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("DELETE FROM watch_history WHERE media_type = 'movie' AND media_backend_id = ? AND provenance IN ('LOCAL','UNBOUND','RESTORED') AND pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?");
                    try {
                        jjdVarF0.A(1, str);
                        jjdVarF0.e(2, j2);
                        jjdVarF0.e(3, j);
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
                    jjd jjdVarF1 = bjdVar2.f0("DELETE FROM watch_history WHERE media_type = 'episode' AND show_backend_id = ? AND provenance IN ('LOCAL','UNBOUND','RESTORED') AND pushed_at > 0 AND pushed_at >= ? AND pushed_at < ?");
                    try {
                        jjdVarF1.A(1, str);
                        jjdVarF1.e(2, j2);
                        jjdVarF1.e(3, j);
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
