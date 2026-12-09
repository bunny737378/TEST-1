package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class x7d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ b8d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x7d(b8d b8dVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = b8dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 1:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 2:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 3:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 4:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            case 5:
                ((x7d) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            default:
                ((x7d) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        b8d b8dVar = this.y;
        switch (b) {
            case 0:
                x7d x7dVar = new x7d(b8dVar, ja3Var, (byte) 0);
                x7dVar.x = obj;
                return x7dVar;
            case 1:
                x7d x7dVar2 = new x7d(b8dVar, ja3Var, (byte) 1);
                x7dVar2.x = obj;
                return x7dVar2;
            case 2:
                x7d x7dVar3 = new x7d(b8dVar, ja3Var, (byte) 2);
                x7dVar3.x = obj;
                return x7dVar3;
            case 3:
                x7d x7dVar4 = new x7d(b8dVar, ja3Var, (byte) 3);
                x7dVar4.x = obj;
                return x7dVar4;
            case 4:
                x7d x7dVar5 = new x7d(b8dVar, ja3Var, (byte) 4);
                x7dVar5.x = obj;
                return x7dVar5;
            case 5:
                x7d x7dVar6 = new x7d(b8dVar, ja3Var, (byte) 5);
                x7dVar6.x = obj;
                return x7dVar6;
            default:
                x7d x7dVar7 = new x7d(b8dVar, ja3Var, (byte) 6);
                x7dVar7.x = obj;
                return x7dVar7;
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
        Object value7;
        gw0 gw0Var;
        byte b = this.w;
        woi woiVar = woi.a;
        b8d b8dVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                mx6 mx6VarH0 = ayc.h0(ncc.m((String) obj2));
                n5g n5gVar = b8dVar.d;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, w7d.a((w7d) value, null, mx6VarH0, null, null, null, null, null, false, 253)));
                break;
            case 1:
                d26.N(obj);
                mx6 mx6VarH1 = ayc.h0(ncc.o((String) obj2));
                n5g n5gVar2 = b8dVar.d;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, w7d.a((w7d) value2, null, null, mx6VarH1, null, null, null, null, false, 251)));
                break;
            case 2:
                d26.N(obj);
                mx6 mx6VarH2 = ayc.h0(ncc.o((String) obj2));
                n5g n5gVar3 = b8dVar.d;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, w7d.a((w7d) value3, null, null, null, mx6VarH2, null, null, null, false, 247)));
                break;
            case 3:
                d26.N(obj);
                deb debVarM0 = ayc.m0(ncc.l((String) obj2));
                n5g n5gVar4 = b8dVar.d;
                do {
                    value4 = n5gVar4.getValue();
                } while (!n5gVar4.i(value4, w7d.a((w7d) value4, null, null, null, null, debVarM0, null, null, false, 239)));
                break;
            case 4:
                d26.N(obj);
                deb debVarM1 = ayc.m0(ncc.n((String) obj2));
                n5g n5gVar5 = b8dVar.d;
                do {
                    value5 = n5gVar5.getValue();
                } while (!n5gVar5.i(value5, w7d.a((w7d) value5, null, null, null, null, null, debVarM1, null, false, 223)));
                break;
            case 5:
                d26.N(obj);
                deb debVarM2 = ayc.m0(ncc.n((String) obj2));
                n5g n5gVar6 = b8dVar.d;
                do {
                    value6 = n5gVar6.getValue();
                } while (!n5gVar6.i(value6, w7d.a((w7d) value6, null, null, null, null, null, null, debVarM2, false, 191)));
                break;
            default:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                n5g n5gVar7 = b8dVar.d;
                do {
                    value7 = n5gVar7.getValue();
                    gw0Var = b8dVar.c;
                    Set set = gw0.b;
                } while (!n5gVar7.i(value7, w7d.a((w7d) value7, null, null, null, null, null, null, null, gw0Var.b(wv0Var, ty1.u0, null), 127)));
                break;
        }
        return woiVar;
    }
}
