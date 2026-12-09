package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class l6d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ n6d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6d(n6d n6dVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = n6dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l6d) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            case 1:
                ((l6d) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            default:
                ((l6d) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        n6d n6dVar = this.y;
        switch (b) {
            case 0:
                l6d l6dVar = new l6d(n6dVar, ja3Var, (byte) 0);
                l6dVar.x = obj;
                return l6dVar;
            case 1:
                l6d l6dVar2 = new l6d(n6dVar, ja3Var, (byte) 1);
                l6dVar2.x = obj;
                return l6dVar2;
            default:
                l6d l6dVar3 = new l6d(n6dVar, ja3Var, (byte) 2);
                l6dVar3.x = obj;
                return l6dVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.w;
        woi woiVar = woi.a;
        n6d n6dVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                d26.N(obj);
                ybe ybeVar = new ybe();
                gw0 gw0Var = n6dVar.c;
                Set set = gw0.b;
                if (!gw0Var.b(wv0Var, ty1.E, null)) {
                    ybeVar.add(uc.x);
                }
                if (!gw0Var.b(wv0Var, ty1.z, null)) {
                    ybeVar.add(uc.y);
                }
                if (!gw0Var.b(wv0Var, ty1.T, null)) {
                    ybeVar.add(uc.z);
                }
                if (!gw0Var.b(wv0Var, ty1.Y, null)) {
                    ybeVar.add(uc.B);
                }
                deb debVarM0 = ayc.m0(ual.f(ybeVar));
                n5g n5gVar = n6dVar.d;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, k6d.a((k6d) value, null, null, debVarM0, wv0Var, 3)));
                break;
            case 1:
                List list = (List) obj2;
                d26.N(obj);
                n5g n5gVar2 = n6dVar.d;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, k6d.a((k6d) value2, ayc.h0(list), null, null, null, 14)));
                break;
            default:
                Set set2 = (Set) obj2;
                d26.N(obj);
                n5g n5gVar3 = n6dVar.d;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, k6d.a((k6d) value3, null, ayc.m0(set2), null, null, 13)));
                break;
        }
        return woiVar;
    }
}
