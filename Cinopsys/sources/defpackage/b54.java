package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class b54 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o54 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b54(o54 o54Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = o54Var;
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
        return ((b54) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        o54 o54Var = this.y;
        switch (b) {
            case 0:
                return new b54(o54Var, ja3Var, (byte) 0);
            case 1:
                return new b54(o54Var, ja3Var, (byte) 1);
            default:
                return new b54(o54Var, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        x44 x44Var;
        z9h z9hVar;
        tdb tdbVar;
        Object objT;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        o54 o54Var = this.y;
        ja3 ja3Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                n5g n5gVar = o54Var.o;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        w44 w44Var = o54Var.c;
                        this.x = true;
                        objT = i53.T(w44Var.j, new l6(w44Var, ja3Var, (byte) 11), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    k3b k3bVar = (k3b) objT;
                    List list = (List) k3bVar.q;
                    List list2 = (List) k3bVar.t;
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, x44.a((x44) value2, false, null, null, null, ayc.k0(list), ayc.k0(list2), null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108815)));
                    o54Var.e(((x44) n5gVar.getValue()).c, true);
                    return woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    do {
                        value = n5gVar.getValue();
                        x44Var = (x44) value;
                        z9hVar = x44Var.c;
                        tdbVar = x44Var.d;
                    } while (!n5gVar.i(value, x44.a(x44Var, false, null, null, tdbVar.i(z9hVar, ccb.a((ccb) jk8.R(z9hVar, tdbVar), null, null, false, gk7.L(e2), 7)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855)));
                    return woiVar;
                }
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
                rg5 rg5VarA0 = leg.a0(o54Var.f.f);
                j54 j54Var = new j54(o54Var, (byte) 0);
                this.x = true;
                Object objA = rg5VarA0.a(new b83((Serializable) new m1d(), (sg5) j54Var, (byte) 2), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            default:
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
                rg5 rg5VarA1 = leg.a0(o54Var.n.a());
                j54 j54Var2 = new j54(o54Var, b2);
                this.x = true;
                return rg5VarA1.a(j54Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
