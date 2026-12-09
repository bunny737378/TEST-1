package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ayb extends ojg implements ut5 {
    public final /* synthetic */ fua A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cyf y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ayb(cyf cyfVar, String str, fua fuaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cyfVar;
        this.z = str;
        this.A = fuaVar;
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
        return ((ayb) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ayb(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ayb(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        fua fuaVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (cyf.b(this.y, this.z, null, null, this, 14) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                fuaVar.s(hsa.a);
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (cyf.b(this.y, this.z, null, null, this, 14) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                fuaVar.s(gsa.a);
                return woiVar;
        }
    }
}
