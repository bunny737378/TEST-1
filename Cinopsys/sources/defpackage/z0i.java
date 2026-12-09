package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z0i extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f1i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0i(f1i f1iVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = f1iVar;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((z0i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                z0i z0iVar = new z0i(this.z, this.A, ja3Var, (byte) 0);
                z0iVar.y = obj;
                return z0iVar;
            default:
                z0i z0iVar2 = new z0i(this.z, this.A, ja3Var, (byte) 1);
                z0iVar2.y = obj;
                return z0iVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object acdVar2;
        byte b = this.w;
        String str = this.A;
        f1i f1iVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        ydi ydiVar = f1iVar.b;
                        this.y = null;
                        this.x = true;
                        obj = ydiVar.g(str, "full", this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = (pbd) obj;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                return new dcd(acdVar);
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        ydi ydiVar2 = f1iVar.b;
                        this.y = null;
                        this.x = true;
                        bm2 bm2Var = ydiVar2.a;
                        obj = bm2Var.e(qo6.b, "shows/{id}/seasons", new rdi(str, "full,episodes,images", (byte) 3), new wdi(bm2Var, (byte) 9), this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = (pbd) obj;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                return new dcd(acdVar2);
        }
    }
}
