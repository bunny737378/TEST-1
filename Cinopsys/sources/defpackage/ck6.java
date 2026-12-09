package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ck6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rk6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck6(rk6 rk6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rk6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ck6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rk6 rk6Var = this.y;
        switch (b) {
            case 0:
                return new ck6(rk6Var, ja3Var, (byte) 0);
            case 1:
                return new ck6(rk6Var, ja3Var, (byte) 1);
            case 2:
                return new ck6(rk6Var, ja3Var, (byte) 2);
            default:
                return new ck6(rk6Var, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Integer numG0;
        Integer numG1;
        byte b = this.w;
        zs6 zs6Var = zs6.v;
        woi woiVar = woi.a;
        rk6 rk6Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = rk6Var.u;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, uj6.a((uj6) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -1048577, 63)));
                yh6 yh6Var = rk6Var.g;
                this.x = true;
                return yh6Var.b(true, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yh6 yh6Var2 = rk6Var.g;
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                this.x = true;
                return yh6Var2.c(jA, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Set set = rk6.D;
                v2<qh9> v2Var = ((uj6) rk6Var.u.getValue()).a.a;
                ArrayList arrayList = new ArrayList();
                for (qh9 qh9Var : v2Var) {
                    String str = (String) qh9Var.j.get(zs6Var);
                    k3b k3bVar = (str == null || (numG0 = edg.G0(10, str)) == null) ? null : new k3b(qh9Var.a, Integer.valueOf(numG0.intValue()));
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                Map mapB0 = jk8.b0(arrayList);
                this.x = true;
                return rk6Var.G(mapB0, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Set set2 = rk6.D;
                v2<qh9> v2Var2 = ((uj6) rk6Var.u.getValue()).b.a;
                ArrayList arrayList2 = new ArrayList();
                for (qh9 qh9Var2 : v2Var2) {
                    String str2 = (String) qh9Var2.j.get(zs6Var);
                    k3b k3bVar2 = (str2 == null || (numG1 = edg.G0(10, str2)) == null) ? null : new k3b(qh9Var2.a, Integer.valueOf(numG1.intValue()));
                    if (k3bVar2 != null) {
                        arrayList2.add(k3bVar2);
                    }
                }
                Map mapB1 = jk8.b0(arrayList2);
                this.x = true;
                return rk6Var.H(mapB1, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
