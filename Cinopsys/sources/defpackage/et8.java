package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class et8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ qpb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ et8(qpb qpbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qpbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((et8) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((et8) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        qpb qpbVar = this.y;
        switch (b) {
            case 0:
                et8 et8Var = new et8(qpbVar, ja3Var, (byte) 0);
                et8Var.x = obj;
                return et8Var;
            default:
                et8 et8Var2 = new et8(qpbVar, ja3Var, (byte) 1);
                et8Var2.x = obj;
                return et8Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        qpb qpbVar = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                Boolean bool = Boolean.TRUE;
                t3aVar.getClass();
                t3aVar.f(qpbVar, bool);
                break;
            default:
                d26.N(obj);
                Integer num = (Integer) t3aVar.c(qpbVar);
                t3aVar.f(qpbVar, new Integer((num != null ? num.intValue() : 0) + 1));
                break;
        }
        return woiVar;
    }
}
