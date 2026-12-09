package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vyd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wzd y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vyd(byte b, ja3 ja3Var, wzd wzdVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = wzdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((vyd) v((ja3) obj2, (k3b) obj)).x(woiVar);
                break;
            case 1:
                ((vyd) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 2:
                ((vyd) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 3:
                ((vyd) v((ja3) obj2, (wyd) obj)).x(woiVar);
                break;
            case 4:
                ((vyd) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
            case 5:
                ((vyd) v((ja3) obj2, (cea) obj)).x(woiVar);
                break;
            default:
                ((vyd) v((ja3) obj2, (yyd) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        wzd wzdVar = this.y;
        switch (b) {
            case 0:
                vyd vydVar = new vyd((byte) 0, ja3Var, wzdVar);
                vydVar.x = obj;
                return vydVar;
            case 1:
                vyd vydVar2 = new vyd((byte) 1, ja3Var, wzdVar);
                vydVar2.x = obj;
                return vydVar2;
            case 2:
                vyd vydVar3 = new vyd((byte) 2, ja3Var, wzdVar);
                vydVar3.x = obj;
                return vydVar3;
            case 3:
                vyd vydVar4 = new vyd((byte) 3, ja3Var, wzdVar);
                vydVar4.x = obj;
                return vydVar4;
            case 4:
                vyd vydVar5 = new vyd((byte) 4, ja3Var, wzdVar);
                vydVar5.x = obj;
                return vydVar5;
            case 5:
                vyd vydVar6 = new vyd((byte) 5, ja3Var, wzdVar);
                vydVar6.x = obj;
                return vydVar6;
            default:
                vyd vydVar7 = new vyd((byte) 6, ja3Var, wzdVar);
                vydVar7.x = obj;
                return vydVar7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Double d;
        boolean z;
        h0e h0eVar;
        byte b = this.w;
        woi woiVar = woi.a;
        wzd wzdVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                k3b k3bVar = (k3b) obj2;
                d26.N(obj);
                wv0 wv0Var = (wv0) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                gw0 gw0Var = wzdVar.h;
                n5g n5gVar = wzdVar.z;
                while (true) {
                    Object value7 = n5gVar.getValue();
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB = gw0Var.b(wv0Var, ty1.u, null);
                    List list = kfa.r;
                    int iG0 = v7h.g0(wv0Var);
                    wh9 wh9Var = wh9.w;
                    ty1 ty1Var = ty1.Y;
                    boolean zB2 = gw0Var.b(wv0Var, ty1Var, wh9Var);
                    ty1 ty1Var2 = ty1.B;
                    boolean zB3 = gw0Var.b(wv0Var, ty1Var2, wh9Var);
                    wh9 wh9Var2 = wh9.v;
                    boolean zB4 = gw0Var.b(wv0Var, ty1Var, wh9Var2);
                    ty1 ty1Var3 = ty1.T;
                    boolean zB5 = gw0Var.b(wv0Var, ty1Var3, wh9Var2);
                    boolean zB6 = gw0Var.b(wv0Var, ty1Var3, wh9Var);
                    boolean zB7 = gw0Var.b(wv0Var, ty1Var2, wh9Var2);
                    ty1 ty1Var4 = ty1.l0;
                    boolean zB8 = gw0Var.b(wv0Var, ty1Var4, wh9Var2);
                    boolean zB9 = gw0Var.b(wv0Var, ty1Var4, wh9Var);
                    boolean zB10 = gw0Var.b(wv0Var, ty1.W, wh9Var2);
                    ty1 ty1Var5 = ty1.H;
                    boolean zB11 = gw0Var.b(wv0Var, ty1Var5, wh9Var2);
                    boolean zB12 = gw0Var.b(wv0Var, ty1Var5, wh9Var);
                    gw0 gw0Var2 = gw0Var;
                    wv0 wv0Var2 = wv0Var;
                    if (!n5gVar.i(value7, tyd.a((tyd) value7, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, wv0Var2, zG, zB, iG0, zB2, zB3, zB4, zB5, zB6, false, null, null, zB7, zB8, zB9, zB10, zB11, zB12, false, null, null, false, -1, -1, 503775359))) {
                        wv0Var = wv0Var2;
                        gw0Var = gw0Var2;
                    }
                    break;
                }
                break;
            case 1:
                Map map = (Map) obj2;
                d26.N(obj);
                n5g n5gVar2 = wzdVar.z;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, ayc.l0(map), null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -33554433, -1, 536870911)));
                break;
            case 2:
                Map map2 = (Map) obj2;
                d26.N(obj);
                n5g n5gVar3 = wzdVar.z;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, ayc.l0(map2), false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -4194305, 536870911)));
                break;
            case 3:
                wyd wydVar = (wyd) obj2;
                d26.N(obj);
                n5g n5gVar4 = wzdVar.z;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, ayc.l0(wydVar.a), false, 0, 0, ayc.l0(wydVar.b), ayc.l0(wydVar.c), ayc.l0(wydVar.d), null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -29622273, -1, 536870911)));
                break;
            case 4:
                Set set = (Set) obj2;
                d26.N(obj);
                n5g n5gVar5 = wzdVar.z;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, tyd.a((tyd) value4, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, ayc.m0(set), null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536739839)));
                break;
            case 5:
                cea ceaVar = (cea) obj2;
                d26.N(obj);
                n5g n5gVar6 = wzdVar.z;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, tyd.a((tyd) value5, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, ceaVar != null ? ceaVar.g : null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -262145, 536870911)));
                break;
            default:
                yyd yydVar = (yyd) obj2;
                d26.N(obj);
                n5g n5gVar7 = wzdVar.z;
                do {
                    value6 = n5gVar7.getValue();
                    d = yydVar.a;
                    z = yydVar.b;
                    h0eVar = yydVar.c;
                } while (!n5gVar7.i(value6, tyd.a((tyd) value6, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, d, null, z, h0eVar.b, h0eVar.c, null, null, null, null, yydVar.d, yydVar.e, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -205127681, -1, 536870911)));
                break;
        }
        return woiVar;
    }
}
