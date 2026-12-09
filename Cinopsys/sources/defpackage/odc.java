package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class odc extends ojg implements ut5 {
    public final /* synthetic */ yec A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rg5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odc(rg5 rg5Var, yec yecVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = rg5Var;
        this.A = yecVar;
        this.B = z;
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
        return ((odc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.B;
        yec yecVar = this.A;
        rg5 rg5Var = this.z;
        switch (b) {
            case 0:
                odc odcVar = new odc(yecVar, rg5Var, z, ja3Var);
                odcVar.y = obj;
                return odcVar;
            default:
                odc odcVar2 = new odc(rg5Var, yecVar, z, ja3Var);
                odcVar2.y = obj;
                return odcVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.B;
        rg5 rg5Var = this.z;
        jc3 jc3Var = jc3.q;
        yec yecVar = this.A;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f42 f42VarB = di5.b(new ba0(yecVar.b, (byte) 7), new yq(ja3Var, (Object) rg5Var, (byte) 9));
                oyc oycVar = yecVar.g.j;
                mdc mdcVar = new mdc(3, null, (byte) 0);
                ndc ndcVar = new ndc(yecVar, z, hc3Var);
                this.y = null;
                this.x = true;
                Object objM = d26.m(this, ndcVar, z63.u, new ci5(mdcVar, (ja3) null, (byte) 4), new rg5[]{f42VarB, oycVar});
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                return objM == jc3Var ? jc3Var : woiVar;
            default:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarK = qgl.K(new udc(new c83(rg5Var, yecVar.g.j, new mdc(3, null, (byte) 3), (byte) 1), yecVar, z, (byte) 1), xc4.a);
                gdc gdcVar = new gdc(yecVar, hc3Var2, (byte) 1);
                this.y = null;
                this.x = true;
                return rg5VarK.a(gdcVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odc(yec yecVar, rg5 rg5Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = yecVar;
        this.z = rg5Var;
        this.B = z;
    }
}
