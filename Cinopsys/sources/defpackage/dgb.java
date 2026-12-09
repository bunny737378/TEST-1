package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dgb extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ igb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dgb(igb igbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = igbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((dgb) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            case 1:
                ((dgb) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            default:
                ((dgb) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        igb igbVar = this.y;
        switch (b) {
            case 0:
                dgb dgbVar = new dgb(igbVar, ja3Var, (byte) 0);
                dgbVar.x = obj;
                return dgbVar;
            case 1:
                dgb dgbVar2 = new dgb(igbVar, ja3Var, (byte) 1);
                dgbVar2.x = obj;
                return dgbVar2;
            default:
                dgb dgbVar3 = new dgb(igbVar, ja3Var, (byte) 2);
                dgbVar3.x = obj;
                return dgbVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        igb igbVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                n5g n5gVar = igbVar.m;
                while (true) {
                    Object value3 = n5gVar.getValue();
                    gw0 gw0Var = igbVar.h;
                    wh9 wh9Var = wh9.z;
                    wv0 wv0Var2 = wv0Var;
                    if (!n5gVar.i(value3, bgb.a((bgb) value3, false, null, null, null, null, null, null, null, false, null, false, false, gw0Var.b(wv0Var, ty1.H, wh9Var), gw0Var.b(wv0Var, ty1.Y, wh9Var), gw0Var.b(wv0Var, ty1.T, wh9Var), false, false, wv0Var2, 204799))) {
                        wv0Var = wv0Var2;
                    }
                    break;
                }
                break;
            case 1:
                k3b k3bVar = (k3b) obj2;
                d26.N(obj);
                deb debVar = (deb) k3bVar.q;
                deb debVar2 = (deb) k3bVar.t;
                n5g n5gVar2 = igbVar.m;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, bgb.a((bgb) value, false, null, null, null, null, null, debVar, debVar2, false, null, false, false, false, false, false, false, false, null, 523903)));
                break;
            default:
                cea ceaVar = (cea) obj2;
                d26.N(obj);
                n5g n5gVar3 = igbVar.m;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, bgb.a((bgb) value2, false, null, null, null, null, null, null, null, false, ceaVar != null ? ceaVar.g : null, false, false, false, false, false, false, false, null, 523263)));
                break;
        }
        return woiVar;
    }
}
