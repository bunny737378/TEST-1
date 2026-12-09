package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dk1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ et5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk1(et5 et5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 2:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 3:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 4:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 5:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((dk1) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        et5 et5Var = this.x;
        switch (b) {
            case 0:
                return new dk1(et5Var, ja3Var, (byte) 0);
            case 1:
                return new dk1(et5Var, ja3Var, (byte) 1);
            case 2:
                return new dk1(et5Var, ja3Var, (byte) 2);
            case 3:
                return new dk1(et5Var, ja3Var, (byte) 3);
            case 4:
                return new dk1(et5Var, ja3Var, (byte) 4);
            case 5:
                return new dk1(et5Var, ja3Var, (byte) 5);
            default:
                return new dk1(et5Var, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        et5 et5Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                et5Var.b();
                break;
            case 1:
                d26.N(obj);
                et5Var.b();
                break;
            case 2:
                d26.N(obj);
                et5Var.b();
                break;
            case 3:
                d26.N(obj);
                et5Var.b();
                break;
            case 4:
                d26.N(obj);
                et5Var.b();
                break;
            case 5:
                d26.N(obj);
                et5Var.b();
                break;
            default:
                d26.N(obj);
                et5Var.b();
                break;
        }
        return woiVar;
    }
}
