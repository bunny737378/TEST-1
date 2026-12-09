package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j62 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ m62 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j62(m62 m62Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = m62Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((j62) v((ja3) obj2, (ze) obj)).x(woiVar);
                break;
            default:
                ((j62) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                j62 j62Var = new j62(this.y, ja3Var, (byte) 0);
                j62Var.x = obj;
                return j62Var;
            default:
                j62 j62Var2 = new j62(this.y, ja3Var, (byte) 1);
                j62Var2.x = obj;
                return j62Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        m62 m62Var = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                ze zeVar = (ze) obj2;
                d26.N(obj);
                n5g n5gVar = m62Var.f;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, v82.a((v82) value, zeVar, null, null, false, false, false, false, null, null, null, null, null, null, 8190)));
                break;
            default:
                String str = (String) obj2;
                d26.N(obj);
                n5g n5gVar2 = m62Var.f;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, v82.a((v82) value2, null, null, null, false, false, false, false, null, str, null, null, null, null, 7935)));
                break;
        }
        return woiVar;
    }
}
