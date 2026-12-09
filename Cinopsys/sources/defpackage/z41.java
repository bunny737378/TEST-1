package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z41 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ i41 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z41(i41 i41Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i41Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((z41) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((z41) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                z41 z41Var = new z41(this.y, ja3Var, (byte) 0);
                z41Var.x = obj;
                return z41Var;
            default:
                z41 z41Var2 = new z41(this.y, ja3Var, (byte) 1);
                z41Var2.x = obj;
                return z41Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i41 i41Var = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(n61.q, i41Var.q);
                break;
            default:
                d26.N(obj);
                t3aVar.e(n61.z, i41Var.q);
                break;
        }
        return woiVar;
    }
}
