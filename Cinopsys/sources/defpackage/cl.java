package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cl extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ int x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl(yqd yqdVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yqdVar;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((cl) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
                break;
            case 1:
                ((cl) v((ja3) obj2, (hqd) obj)).x(woiVar);
                break;
            default:
                ((cl) v((ja3) obj2, (hqd) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                cl clVar = new cl((gl) obj2, ja3Var);
                clVar.x = ((Number) obj).intValue();
                return clVar;
            case 1:
                return new cl((do7) obj2, this.x, ja3Var, (byte) 1);
            default:
                return new cl((fp7) obj2, this.x, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                int i = this.x;
                d26.N(obj);
                n5g n5gVar = ((gl) obj2).h;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, zk.a((zk) value, false, i, false, false, false, false, false, false, false, false, false, null, false, null, null, false, 65533)));
                break;
            case 1:
                d26.N(obj);
                ((do7) obj2).l(this.x, 0, true);
                break;
            default:
                d26.N(obj);
                ((fp7) obj2).i(this.x, 0);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl(gl glVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = glVar;
    }
}
