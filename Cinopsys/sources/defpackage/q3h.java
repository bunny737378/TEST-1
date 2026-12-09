package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q3h extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ s3h y;
    public final /* synthetic */ omb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3h(omb ombVar, s3h s3hVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = ombVar;
        this.y = s3hVar;
        this.A = z;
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
        return ((q3h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.A;
        omb ombVar = this.z;
        s3h s3hVar = this.y;
        switch (b) {
            case 0:
                return new q3h(ombVar, s3hVar, z, ja3Var);
            default:
                return new q3h(s3hVar, ombVar, z, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.A;
        omb ombVar = this.z;
        s3h s3hVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                lbb lbbVar = new lbb(s3hVar, z);
                we1 we1Var = new we1(s3hVar, (byte) 6);
                this.x = true;
                Object objV = zr4.v(ombVar, new tm7(lbbVar, we1Var, null), this);
                if (objV != jc3Var) {
                    objV = woiVar;
                }
                return objV == jc3Var ? jc3Var : woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return s3hVar.i(ombVar, z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3h(s3h s3hVar, omb ombVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = s3hVar;
        this.z = ombVar;
        this.A = z;
    }
}
