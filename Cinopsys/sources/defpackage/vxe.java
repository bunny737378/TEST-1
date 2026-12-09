package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vxe extends ojg implements ut5 {
    public final /* synthetic */ cte A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ bze z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vxe(bze bzeVar, cte cteVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = bzeVar;
        this.A = cteVar;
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
        }
        return ((vxe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cte cteVar = this.A;
        bze bzeVar = this.z;
        switch (b) {
            case 0:
                vxe vxeVar = new vxe(bzeVar, cteVar, ja3Var, (byte) 0);
                vxeVar.y = obj;
                return vxeVar;
            case 1:
                vxe vxeVar2 = new vxe(bzeVar, cteVar, ja3Var, (byte) 1);
                vxeVar2.y = obj;
                return vxeVar2;
            default:
                vxe vxeVar3 = new vxe(bzeVar, cteVar, ja3Var, (byte) 2);
                vxeVar3.y = obj;
                return vxeVar3;
        }
    }

    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [ja3, lc3, yb3] */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ?? r10;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        bze bzeVar = this.z;
        cte cteVar = this.A;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (z) {
                        if (z) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    ll2 ll2Var = bzeVar.j;
                    String str = bzeVar.F;
                    String strW0 = bzeVar.w0(cteVar);
                    Integer num = cteVar.c;
                    ea8 ea8Var = cteVar.k;
                    String string = ea8Var != null ? ea8Var.toString() : null;
                    Integer num2 = cteVar.u;
                    Integer numW = h7e.W(cteVar);
                    String strP = h7e.P(cteVar);
                    Integer num3 = cteVar.j;
                    Double d = cteVar.h;
                    this.y = null;
                    this.x = true;
                    return ll2.d(ll2Var, str, strW0, num, string, num2, numW, strP, num3, d, this, 512) == jc3Var ? jc3Var : woiVar;
                } catch (Throwable unused) {
                    return woiVar;
                }
            case 1:
                boolean z2 = this.x;
                try {
                    if (z2) {
                        if (z2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    k65 k65Var = bzeVar.i;
                    String str2 = bzeVar.F;
                    String strW1 = bzeVar.w0(cteVar);
                    Integer num4 = cteVar.c;
                    ea8 ea8Var2 = cteVar.k;
                    String string2 = ea8Var2 != null ? ea8Var2.toString() : null;
                    Integer num5 = cteVar.u;
                    Integer numW2 = h7e.W(cteVar);
                    String strP2 = h7e.P(cteVar);
                    Integer num6 = cteVar.j;
                    Double d2 = cteVar.h;
                    this.y = null;
                    this.x = true;
                    return k65.f(k65Var, str2, strW1, num4, string2, num5, numW2, strP2, num6, d2, this, 512) == jc3Var ? jc3Var : woiVar;
                } catch (Throwable unused2) {
                    return woiVar;
                }
            default:
                hc3 hc3Var = (hc3) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    ff9 ff9Var = bzeVar.g;
                    String str3 = bzeVar.F;
                    Integer num7 = cteVar.u;
                    Integer numW3 = h7e.W(cteVar);
                    String strP3 = h7e.P(cteVar);
                    Integer numX = h7e.X(cteVar);
                    String str4 = cteVar.l;
                    Boolean bool = bzeVar.G;
                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : cteVar.q);
                    ore oreVar = cteVar.D;
                    String str5 = oreVar != null ? oreVar.c : null;
                    this.y = hc3Var;
                    this.x = true;
                    r10 = 0;
                    if (ff9Var.m(str3, num7, numW3, strP3, numX, str4, boolValueOf, str5, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    r10 = 0;
                }
                i53.A(hc3Var, r10, r10, new yxe(bzeVar, cteVar, r10, b2), 3);
                i53.A(hc3Var, r10, r10, new yxe(bzeVar, cteVar, r10, (byte) 2), 3);
                i53.A(hc3Var, r10, r10, new pxe(bzeVar, r10, (byte) 4), 3);
                i53.A(hc3Var, r10, r10, new pxe(bzeVar, r10, (byte) 5), 3);
                i53.A(hc3Var, r10, r10, new yxe(bzeVar, cteVar, r10, (byte) 3), 3);
                i53.A(hc3Var, r10, r10, new pxe(bzeVar, r10, (byte) 6), 3);
                i53.A(hc3Var, r10, r10, new pxe(bzeVar, r10, (byte) 7), 3);
                return woiVar;
        }
    }
}
