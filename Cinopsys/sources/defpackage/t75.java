package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class t75 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ x75 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t75(x75 x75Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = x75Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((t75) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            default:
                ((t75) v((ja3) obj2, (tui) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        x75 x75Var = this.y;
        switch (b) {
            case 0:
                t75 t75Var = new t75(x75Var, ja3Var, (byte) 0);
                t75Var.x = obj;
                return t75Var;
            default:
                t75 t75Var2 = new t75(x75Var, ja3Var, (byte) 1);
                t75Var2.x = obj;
                return t75Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        x75 x75Var = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                gw0 gw0Var = x75Var.g;
                Set set = gw0.b;
                boolean zB = gw0Var.b(wv0Var, ty1.V, null);
                boolean z = x75Var.i;
                ty1 ty1Var = ty1.T;
                boolean z2 = z && gw0Var.b(wv0Var, ty1Var, wh9.v);
                boolean z3 = z && gw0Var.b(wv0Var, ty1Var, wh9.w);
                boolean z4 = z && gw0Var.b(wv0Var, ty1Var, wh9.z);
                n5g n5gVar = x75Var.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, x75Var.r(h75.a((h75) value, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, zB, z2, z3, z4, false, false, null, 63176703))));
                break;
            default:
                tui tuiVar = (tui) obj2;
                d26.N(obj);
                n5g n5gVar2 = x75Var.k;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, h75.a((h75) value2, null, null, null, null, null, false, false, null, null, 0, tuiVar.e, false, null, false, null, false, false, false, false, false, false, false, false, null, 67107839)));
                break;
        }
        return woiVar;
    }
}
