package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bzd extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w = 1;
    public int x;
    public byte y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzd(wzd wzdVar, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = wzdVar;
        this.x = i;
        this.z = i2;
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
        return ((bzd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new bzd((wzd) obj2, this.x, i, ja3Var);
            default:
                return new bzd((p8g) obj2, i, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        Object value;
        Object objK;
        int i;
        Object objM0;
        bzd bzdVar = this;
        byte b = bzdVar.w;
        jc3 jc3Var = jc3.q;
        Object obj2 = bzdVar.A;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                wzd wzdVar = (wzd) obj2;
                n5g n5gVar = wzdVar.z;
                byte b2 = bzdVar.y;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                        objV = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -92274689, 536870911)));
                    return woi.a;
                }
                d26.N(obj);
                while (true) {
                    Object value2 = n5gVar.getValue();
                    if (n5gVar.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, true, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -67108865, 536870911))) {
                        l5g l5gVar = wzdVar.k.w;
                        bzdVar.y = (byte) 1;
                        objV = bf3.v(l5gVar, bzdVar);
                        if (objV == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        bzdVar = this;
                    }
                }
                boolean zBooleanValue = ((Boolean) objV).booleanValue();
                kfa kfaVar = wzdVar.m;
                String str = wzdVar.v;
                int i2 = bzdVar.x;
                bzdVar.y = (byte) 2;
                List list = kfa.r;
                if (kfaVar.d(str, i2, bzdVar.z, zBooleanValue, true, bzdVar) == jc3Var) {
                    return jc3Var;
                }
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -92274689, 536870911)));
                return woi.a;
            default:
                p8g p8gVar = (p8g) obj2;
                byte b3 = bzdVar.y;
                int i3 = bzdVar.z;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                        objK = obj;
                    } else {
                        if (b3 != 2 && b3 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i4 = bzdVar.x;
                        d26.N(obj);
                        i = i4;
                        objM0 = obj;
                    }
                    return new k3b(new Integer(i), new Integer(((Number) objM0).intValue()));
                }
                d26.N(obj);
                mv9 mv9Var = p8gVar.a;
                bzdVar.y = (byte) 1;
                objK = mv9Var.k(i3, bzdVar);
                if (objK == jc3Var) {
                    return jc3Var;
                }
                i = 0;
                for (iu9 iu9Var : (Iterable) objK) {
                    Integer num = iu9Var.a;
                    int iIntValue = num != null ? num.intValue() : 0;
                    int i5 = iu9Var.b;
                    if (i5 < 1) {
                        i5 = 1;
                    }
                    i += iIntValue * i5;
                }
                wu4 wu4Var = p8gVar.b;
                bzdVar.x = i;
                if (i3 == 1) {
                    bzdVar.y = (byte) 2;
                    objM0 = leg.M0(bzdVar, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    bzdVar.y = (byte) 3;
                    objM0 = leg.M0(bzdVar, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                }
                return new k3b(new Integer(i), new Integer(((Number) objM0).intValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzd(p8g p8gVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = p8gVar;
        this.z = i;
    }
}
