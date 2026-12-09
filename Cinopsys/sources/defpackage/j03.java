package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j03 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j03(j1d j1dVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 0;
        this.x = j1dVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                new j03((j1d) this.x, (ja3) obj3).x(woiVar);
                return woiVar;
            case 1:
                ea8 ea8Var = (ea8) obj2;
                new j03(b2, (ja3) obj3, (byte) 1).x = ea8Var;
                d26.N(woiVar);
                return ea8Var;
            case 2:
                k3b k3bVar = (k3b) obj;
                new j03(b2, (ja3) obj3, (byte) 2).x = k3bVar;
                d26.N(woiVar);
                return k3bVar;
            default:
                Map map = (Map) obj;
                ((Number) obj2).intValue();
                new j03(b2, (ja3) obj3, b2).x = map;
                d26.N(woiVar);
                return map;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                d26.N(obj);
                ((j1d) this.x).q = true;
                return woi.a;
            case 1:
                ea8 ea8Var = (ea8) this.x;
                d26.N(obj);
                return ea8Var;
            case 2:
                k3b k3bVar = (k3b) this.x;
                d26.N(obj);
                return k3bVar;
            default:
                Map map = (Map) this.x;
                d26.N(obj);
                return map;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j03(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
