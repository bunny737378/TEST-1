package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class oja extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ rja y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oja(rja rjaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rjaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((oja) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
            default:
                ((oja) v((ja3) obj2, (sja) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rja rjaVar = this.y;
        switch (b) {
            case 0:
                oja ojaVar = new oja(rjaVar, ja3Var, (byte) 0);
                ojaVar.x = obj;
                return ojaVar;
            default:
                oja ojaVar2 = new oja(rjaVar, ja3Var, (byte) 1);
                ojaVar2.x = obj;
                return ojaVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        rja rjaVar = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                Set set = (Set) obj2;
                d26.N(obj);
                n5g n5gVar = rjaVar.g;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, mja.a((mja) value, false, null, false, false, false, false, false, false, false, false, set.size(), false, false, false, false, 31743)));
                break;
            default:
                sja sjaVar = (sja) obj2;
                d26.N(obj);
                n5g n5gVar2 = rjaVar.g;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, mja.a((mja) value2, false, sjaVar, false, false, false, false, false, false, false, false, 0, false, false, false, false, 32765)));
                break;
        }
        return woiVar;
    }
}
