package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qgb extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ vgb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qgb(vgb vgbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vgbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((qgb) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            default:
                ((qgb) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        vgb vgbVar = this.y;
        switch (b) {
            case 0:
                qgb qgbVar = new qgb(vgbVar, ja3Var, (byte) 0);
                qgbVar.x = obj;
                return qgbVar;
            default:
                qgb qgbVar2 = new qgb(vgbVar, ja3Var, (byte) 1);
                qgbVar2.x = obj;
                return qgbVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        vgb vgbVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                n5g n5gVar = vgbVar.k;
                while (true) {
                    Object value2 = n5gVar.getValue();
                    gw0 gw0Var = vgbVar.h;
                    wh9 wh9Var = wh9.z;
                    wv0 wv0Var2 = wv0Var;
                    if (!n5gVar.i(value2, rgb.a((rgb) value2, null, false, null, false, null, null, false, gw0Var.b(wv0Var, ty1.H, wh9Var), gw0Var.b(wv0Var, ty1.Y, wh9Var), gw0Var.b(wv0Var, ty1.T, wh9Var), false, false, wv0Var2, 3199))) {
                        wv0Var = wv0Var2;
                    }
                    break;
                }
                break;
            default:
                cea ceaVar = (cea) obj2;
                d26.N(obj);
                n5g n5gVar2 = vgbVar.k;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, rgb.a((rgb) value, null, false, ceaVar != null ? ceaVar.g : null, false, null, null, false, false, false, false, false, false, null, 8187)));
                break;
        }
        return woiVar;
    }
}
