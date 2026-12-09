package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rm3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ gt5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rm3(byte b, ja3 ja3Var, gt5 gt5Var) {
        super(2, ja3Var);
        this.w = b;
        this.y = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((rm3) v((ja3) obj2, (sgg) obj)).x(woiVar);
            case 1:
                return ((rm3) v((ja3) obj2, (sgg) obj)).x(woiVar);
            default:
                ((rm3) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        gt5 gt5Var = this.y;
        switch (b) {
            case 0:
                rm3 rm3Var = new rm3((byte) 0, ja3Var, gt5Var);
                rm3Var.x = obj;
                return rm3Var;
            case 1:
                rm3 rm3Var2 = new rm3((byte) 1, ja3Var, gt5Var);
                rm3Var2.x = obj;
                return rm3Var2;
            default:
                rm3 rm3Var3 = new rm3(ja3Var, gt5Var);
                rm3Var3.x = obj;
                return rm3Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        gt5 gt5Var = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                sgg sggVar = (sgg) this.x;
                sggVar.getClass();
                return gt5Var.j(sggVar.b());
            case 1:
                d26.N(obj);
                sgg sggVar2 = (sgg) this.x;
                sggVar2.getClass();
                return gt5Var.j(sggVar2.b());
            default:
                d26.N(obj);
                gt5Var.j((t3a) this.x);
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm3(ja3 ja3Var, gt5 gt5Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = gt5Var;
    }
}
