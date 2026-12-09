package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class g3e extends ojg implements ut5 {
    public final /* synthetic */ z3e A;
    public final /* synthetic */ byte w;
    public z3e x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3e(z3e z3eVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = z3eVar;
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
        }
        return ((g3e) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        z3e z3eVar = this.A;
        switch (b) {
            case 0:
                return new g3e(z3eVar, ja3Var, (byte) 0);
            default:
                return new g3e(z3eVar, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        Object obj2 = woi.a;
        z3e z3eVar = this.A;
        jc3 jc3Var = jc3.q;
        byte b2 = 0;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                String str = this.z;
                try {
                    if (str == 0) {
                        d26.N(obj);
                        String str2 = "collection";
                        ixb ixbVar = z3eVar.e;
                        rg5 rg5VarK = qgl.K(di5.b(new ba0(ixbVar.a, (byte) 7), new swb(ja3Var, ixbVar, b2)), xc4.a);
                        f3e f3eVar = new f3e(z3eVar, (byte) 0);
                        this.x = z3eVar;
                        this.y = "collection";
                        this.z = true;
                        str = str2;
                        if (rg5VarK.a(f3eVar, this) == jc3Var) {
                            obj2 = jc3Var;
                            str = str2;
                        }
                    } else {
                        if (str != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str3 = this.y;
                        z3eVar = this.x;
                        d26.N(obj);
                        str = str3;
                    }
                    return obj2;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    ef8 ef8Var = z3eVar.t;
                    leg.g0(ef8Var.a, cg5.n("Failed to load ", str, " for ", z3eVar.v), e2);
                    n5g n5gVar = z3eVar.J;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, gk7.L(e2), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16383)));
                    return obj2;
                }
            default:
                String str4 = this.z;
                try {
                    if (str4 == 0) {
                        d26.N(obj);
                        String str5 = "watchlist";
                        ixb ixbVar2 = z3eVar.e;
                        z6c z6cVar = ixbVar2.b;
                        byte b3 = 4;
                        rg5 rg5VarK2 = qgl.K(bv3.p(di5.b(new ba0(z6cVar.a, (byte) 7), new y6c(ja3Var, z6cVar, b2)), ixbVar2.c(false), ixbVar2.c(true), new aya(b3, ja3Var, b3)), xc4.a);
                        f3e f3eVar2 = new f3e(z3eVar, (byte) 1);
                        this.x = z3eVar;
                        this.y = "watchlist";
                        this.z = true;
                        str4 = str5;
                        if (rg5VarK2.a(f3eVar2, this) == jc3Var) {
                            obj2 = jc3Var;
                            str4 = str5;
                        }
                    } else {
                        if (str4 != 1) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str6 = this.y;
                        z3eVar = this.x;
                        d26.N(obj);
                        str4 = str6;
                    }
                    return obj2;
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    ef8 ef8Var2 = z3eVar.t;
                    leg.g0(ef8Var2.a, cg5.n("Failed to load ", str4, " for ", z3eVar.v), e4);
                    n5g n5gVar2 = z3eVar.J;
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, p2e.a((p2e) value2, false, false, gk7.L(e4), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -12, 16383)));
                    return obj2;
                }
        }
    }
}
