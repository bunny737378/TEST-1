package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wq6 extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq6(ja3 ja3Var, rg5 rg5Var, yec yecVar, String str) {
        super(3, ja3Var);
        this.A = rg5Var;
        this.B = yecVar;
        this.C = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        switch (b) {
            case 0:
                wq6 wq6Var = new wq6((Long) obj6, (Long) obj5, (Long) obj4, (ja3) obj3);
                wq6Var.y = (t8e) obj;
                wq6Var.z = (ip6) obj2;
                return wq6Var.x(woiVar);
            default:
                wq6 wq6Var2 = new wq6((ja3) obj3, (rg5) obj6, (yec) obj5, (String) obj4);
                wq6Var2.y = (sg5) obj;
                wq6Var2.z = obj2;
                return wq6Var2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x013d  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ja3 ja3Var;
        rg5 c83Var;
        byte b = this.w;
        byte b2 = 2;
        Object obj2 = this.C;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        Object obj4 = this.B;
        ja3 ja3Var2 = null;
        byte b3 = 1;
        switch (b) {
            case 0:
                Long l = (Long) obj2;
                Long l2 = (Long) obj4;
                Long l3 = (Long) obj3;
                t8e t8eVar = (t8e) this.y;
                ip6 ip6Var = (ip6) this.z;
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
                ff8 ff8Var = xq6.a;
                nli nliVar = ip6Var.a;
                j23 j23Var = ip6Var.f;
                pli pliVarD = nliVar.d();
                pliVarD.getClass();
                String str = pliVarD.q;
                boolean z2 = (str.equals("ws") || str.equals("wss")) ? false : true;
                al0 al0Var = un6.a;
                Map map = (Map) j23Var.d(al0Var);
                tq6 tq6Var = tq6.a;
                uq6 uq6Var = (uq6) (map != null ? map.get(tq6Var) : null);
                if (uq6Var == null && ((z2 && l3 != null) || l2 != null || l != null)) {
                    uq6Var = new uq6();
                    ((Map) j23Var.a(al0Var, new rm5((byte) 13))).put(tq6Var, uq6Var);
                }
                if (uq6Var == null) {
                    ja3Var = null;
                } else {
                    Long l4 = uq6Var.b;
                    if (l4 != null) {
                        l2 = l4;
                    }
                    uq6.a(l2);
                    uq6Var.b = l2;
                    Long l5 = uq6Var.c;
                    if (l5 != null) {
                        l = l5;
                    }
                    uq6.a(l);
                    uq6Var.c = l;
                    if (z2) {
                        Long l6 = uq6Var.a;
                        Long l7 = l6 == null ? l3 : l6;
                        uq6.a(l7);
                        uq6Var.a = l7;
                        if (l7 == null || l7.longValue() == Long.MAX_VALUE) {
                            ja3Var = null;
                        } else {
                            ja3Var = null;
                            ip6Var.e.W(new or4(i53.A(t8eVar, new dc3("request-timeout"), null, new xg3(l7, ip6Var, ip6Var.e, ja3Var, (byte) 24), 2), (byte) 16));
                        }
                    } else {
                        ja3Var = null;
                    }
                }
                this.y = ja3Var;
                this.z = ja3Var;
                this.x = true;
                Object objA = t8eVar.q.a(ip6Var, this);
                return objA == jc3Var ? jc3Var : objA;
            default:
                yec yecVar = (yec) obj4;
                sg5 sg5Var = (sg5) this.y;
                Object obj5 = this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    if (((Boolean) obj5).booleanValue()) {
                        c83Var = new c83(di5.b((rg5) obj3, new rdc(b3, ja3Var2, yecVar, (String) obj2)), yecVar.i.d, new o93(3, ja3Var2, b2), (byte) 1);
                    } else {
                        vdb vdbVar = vdb.v;
                        vdbVar.getClass();
                        c83Var = new ba0(vdbVar, (byte) 7);
                    }
                    this.y = null;
                    this.z = null;
                    this.x = true;
                    if (ual.y(sg5Var, c83Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq6(Long l, Long l2, Long l3, ja3 ja3Var) {
        super(3, ja3Var);
        this.A = l;
        this.B = l2;
        this.C = l3;
    }
}
