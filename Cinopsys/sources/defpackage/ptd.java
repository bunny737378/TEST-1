package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ptd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ xtd y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ptd(xtd xtdVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = xtdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((ptd) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
            default:
                ((ptd) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        xtd xtdVar = this.y;
        switch (b) {
            case 0:
                ptd ptdVar = new ptd(xtdVar, ja3Var, (byte) 0);
                ptdVar.x = obj;
                return ptdVar;
            default:
                ptd ptdVar2 = new ptd(xtdVar, ja3Var, (byte) 1);
                ptdVar2.x = obj;
                return ptdVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        xtd xtdVar = this.y;
        switch (b) {
            case 0:
                n5g n5gVar = xtdVar.k;
                String str = (String) this.x;
                d26.N(obj);
                if (str.length() != 0 && ((str.length() >= 2 || ((jtd) n5gVar.getValue()).s != null) && !str.equals(xtdVar.p))) {
                    xtdVar.p = str;
                    p4g p4gVar = xtdVar.m;
                    ja3 ja3Var = null;
                    if (p4gVar != null) {
                        p4gVar.l(null);
                    }
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, true, null, false, null, 491519)));
                    xtdVar.m = i53.A(e9e.r(xtdVar), null, null, new mtd(xtdVar, str, ja3Var, (byte) 3), 3);
                }
                break;
            default:
                Set set = (Set) this.x;
                d26.N(obj);
                n5g n5gVar2 = xtdVar.k;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, jtd.a((jtd) value2, null, null, null, null, null, false, false, null, null, null, null, null, null, ayc.m0(set), null, false, null, false, null, 516095)));
                break;
        }
        return woiVar;
    }
}
