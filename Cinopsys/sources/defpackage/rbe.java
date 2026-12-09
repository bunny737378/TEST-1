package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rbe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rc0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rbe(rc0 rc0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = rc0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bbe bbeVar = (bbe) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((rbe) v(ja3Var, bbeVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rc0 rc0Var = this.z;
        switch (b) {
            case 0:
                rbe rbeVar = new rbe(rc0Var, ja3Var, (byte) 0);
                rbeVar.y = obj;
                return rbeVar;
            default:
                rbe rbeVar2 = new rbe(rc0Var, ja3Var, (byte) 1);
                rbeVar2.y = obj;
                return rbeVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        rc0 rc0Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bbe bbeVar = (bbe) this.y;
                this.x = true;
                Object objB = bbeVar.b(rc0Var, this);
                return objB == jc3Var ? jc3Var : objB;
            default:
                boolean z2 = this.x;
                woi woiVar = woi.a;
                if (!z2) {
                    d26.N(obj);
                    bbe bbeVar2 = (bbe) this.y;
                    String str = rc0Var.a;
                    this.x = true;
                    rc0 rc0Var2 = (rc0) bbeVar2.a.remove(str);
                    if (rc0Var2 != null) {
                        rc0Var2.d.d(null);
                        rc0Var2.b.set(false);
                        rc0Var2.k.l(null);
                    }
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
