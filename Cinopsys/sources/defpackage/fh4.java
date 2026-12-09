package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fh4 extends ojg implements ut5 {
    public final /* synthetic */ ut5 A;
    public final /* synthetic */ gt5 B;
    public final /* synthetic */ e4a C;
    public final /* synthetic */ hc3 D;
    public final /* synthetic */ e4a E;
    public final /* synthetic */ et5 F;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh4(boolean z, g gVar, ut5 ut5Var, gt5 gt5Var, e4a e4aVar, hc3 hc3Var, e4a e4aVar2, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.z = gVar;
        this.A = ut5Var;
        this.B = gt5Var;
        this.C = e4aVar;
        this.D = hc3Var;
        this.E = e4aVar2;
        this.F = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((fh4) v((ja3) obj2, (omb) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        fh4 fh4Var = new fh4(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
        fh4Var.x = obj;
        return fh4Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        boolean z = this.w;
        woi woiVar = woi.a;
        if (z) {
            if (z) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        omb ombVar = (omb) this.x;
        if (this.y) {
            gt5 gt5Var = this.B;
            e4a e4aVar = this.C;
            hc3 hc3Var = this.D;
            e4a e4aVar2 = this.E;
            dh4 dh4Var = new dh4(gt5Var, e4aVar, hc3Var, e4aVar2);
            et5 et5Var = this.F;
            eh4 eh4Var = new eh4(et5Var, e4aVar2, hc3Var, e4aVar, (byte) 0);
            eh4 eh4Var2 = new eh4(et5Var, e4aVar2, hc3Var, e4aVar, (byte) 1);
            this.w = true;
            byte b = this.z.q;
            jc3 jc3Var = jc3.q;
            ut5 ut5Var = this.A;
            switch (b) {
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    objV = zr4.v(ombVar, new ig4(dh4Var, eh4Var, eh4Var2, ut5Var, null), this);
                    if (objV != jc3Var) {
                        objV = woiVar;
                    }
                    if (objV != jc3Var) {
                        objV = woiVar;
                    }
                    break;
                default:
                    objV = yy1.S(ombVar, dh4Var, eh4Var, eh4Var2, ut5Var, this);
                    if (objV != jc3Var) {
                        objV = woiVar;
                    }
                    break;
            }
            if (objV == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
