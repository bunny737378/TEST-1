package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ah4 extends ojg implements vt5 {
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah4(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        np4 np4Var = np4.q;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                long j = ((rma) obj2).a;
                new ah4(b2, (ja3) obj3, (byte) 0).x(woiVar);
                return woiVar;
            case 1:
                ((Number) obj2).floatValue();
                new ah4(b2, (ja3) obj3, (byte) 1).x(woiVar);
                return woiVar;
            case 2:
                ((Number) obj2).intValue();
                new ah4(b2, (ja3) obj3, (byte) 2).x(woiVar);
                return np4Var;
            case 3:
                ((Number) obj2).intValue();
                new ah4(b2, (ja3) obj3, b2).x(woiVar);
                return np4Var;
            case 4:
                ((Number) obj2).intValue();
                new ah4(b2, (ja3) obj3, (byte) 4).x(woiVar);
                return np4Var;
            case 5:
                new ah4(b2, (ja3) obj3, (byte) 5).x(woiVar);
                return Boolean.TRUE;
            default:
                long j2 = ((rma) obj2).a;
                new ah4(b2, (ja3) obj3, (byte) 6).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        np4 np4Var = np4.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                d26.N(obj);
                return woiVar;
            case 1:
                d26.N(obj);
                return woiVar;
            case 2:
                d26.N(obj);
                return np4Var;
            case 3:
                d26.N(obj);
                return np4Var;
            case 4:
                d26.N(obj);
                return np4Var;
            case 5:
                d26.N(obj);
                return Boolean.TRUE;
            default:
                d26.N(obj);
                return woiVar;
        }
    }
}
