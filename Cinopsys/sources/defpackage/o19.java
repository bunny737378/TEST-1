package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o19 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ e29 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o19(e29 e29Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = e29Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((o19) v((ja3) obj2, (la9) obj)).x(woiVar);
            case 1:
                return ((o19) v((ja3) obj2, (List) obj)).x(woiVar);
            case 2:
                return ((o19) v((ja3) obj2, (List) obj)).x(woiVar);
            case 3:
                return ((o19) v((ja3) obj2, (List) obj)).x(woiVar);
            default:
                return ((o19) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e29 e29Var = this.z;
        switch (b) {
            case 0:
                o19 o19Var = new o19(e29Var, ja3Var, (byte) 0);
                o19Var.y = obj;
                return o19Var;
            case 1:
                o19 o19Var2 = new o19(e29Var, ja3Var, (byte) 1);
                o19Var2.y = obj;
                return o19Var2;
            case 2:
                o19 o19Var3 = new o19(e29Var, ja3Var, (byte) 2);
                o19Var3.y = obj;
                return o19Var3;
            case 3:
                o19 o19Var4 = new o19(e29Var, ja3Var, (byte) 3);
                o19Var4.y = obj;
                return o19Var4;
            default:
                o19 o19Var5 = new o19(e29Var, ja3Var, (byte) 4);
                o19Var5.y = obj;
                return o19Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ArrayList arrayList;
        byte b = this.w;
        woi woiVar = woi.a;
        e29 e29Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                la9 la9Var = (la9) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var = e29Var.a;
                List<ra9> list = la9Var.b;
                if (list != null) {
                    arrayList = new ArrayList(rl2.t0(list, 10));
                    for (ra9 ra9Var : list) {
                        Boolean bool = Boolean.FALSE;
                        ca9 ca9Var = ra9Var.a;
                        List list2 = ra9Var.b;
                        String str = ra9Var.c;
                        Double d = ra9Var.d;
                        String str2 = ra9Var.e;
                        qa9 qa9Var = ra9.Companion;
                        ca9Var.getClass();
                        arrayList.add(new ra9(ca9Var, list2, str, d, str2, bool));
                    }
                } else {
                    arrayList = null;
                }
                la9 la9Var2 = new la9(la9Var.a, arrayList);
                this.y = null;
                this.x = true;
                bm2 bm2Var = t69Var.a;
                Object objE = bm2Var.e(qo6.c, "sync/dropped", new n69(la9Var2, (byte) 4), new ar8(bm2Var, (byte) 5), this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                List list3 = (List) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return e29Var.b(this, de6.v, list3) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                List list4 = (List) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return e29Var.a(list4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                List list5 = (List) this.y;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return e29Var.b(this, de6.u, list5) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                List list6 = (List) this.y;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                v70 v70Var = e29Var.n;
                this.y = null;
                this.x = true;
                return v70Var.m(list6, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
