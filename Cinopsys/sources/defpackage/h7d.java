package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h7d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ i7d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7d(i7d i7dVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i7dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((h7d) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            default:
                ((h7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        i7d i7dVar = this.y;
        switch (b) {
            case 0:
                h7d h7dVar = new h7d(i7dVar, ja3Var, (byte) 0);
                h7dVar.x = obj;
                return h7dVar;
            default:
                h7d h7dVar2 = new h7d(i7dVar, ja3Var, (byte) 1);
                h7dVar2.x = obj;
                return h7dVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        i7d i7dVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                k3b k3bVar = (k3b) obj2;
                d26.N(obj);
                mx6 mx6Var = (mx6) k3bVar.q;
                mx6 mx6Var2 = (mx6) k3bVar.t;
                n5g n5gVar = i7dVar.f;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, g7d.b((g7d) value, mx6Var, mx6Var2, null, 4)));
                break;
            default:
                String str = (String) obj2;
                d26.N(obj);
                n5g n5gVar2 = i7dVar.f;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, g7d.b((g7d) value2, null, null, ayc.m0(eyb.a(str)), 3)));
                break;
        }
        return woiVar;
    }
}
