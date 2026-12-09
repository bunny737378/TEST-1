package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class jk6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rk6 y;
    public final /* synthetic */ Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk6(rk6 rk6Var, Map map, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rk6Var;
        this.z = map;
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
        return ((jk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Map map = this.z;
        rk6 rk6Var = this.y;
        switch (b) {
            case 0:
                return new jk6(rk6Var, map, ja3Var, (byte) 0);
            case 1:
                return new jk6(rk6Var, map, ja3Var, (byte) 1);
            case 2:
                return new jk6(rk6Var, map, ja3Var, (byte) 2);
            default:
                return new jk6(rk6Var, map, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        rk6 rk6Var = this.y;
        Map map = this.z;
        byte b2 = 1;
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
                ba0 ba0VarN = ul8.n(cd9.r(4, rk6Var.o, ql2.y1(map.keySet()), map));
                ik6 ik6Var = new ik6(rk6Var, (byte) 0);
                this.x = true;
                return ba0VarN.a(ik6Var, this) == jc3Var ? jc3Var : woiVar;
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
                ba0 ba0VarN2 = ul8.n(cd9.s(4, rk6Var.o, ql2.y1(map.keySet()), map));
                ik6 ik6Var2 = new ik6(rk6Var, b2);
                this.x = true;
                return ba0VarN2.a(ik6Var2, this) == jc3Var ? jc3Var : woiVar;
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
                ba0 ba0VarN3 = ul8.n(cd9.r(4, rk6Var.o, ql2.y1(map.keySet()), map));
                ik6 ik6Var3 = new ik6(rk6Var, (byte) 2);
                this.x = true;
                return ba0VarN3.a(ik6Var3, this) == jc3Var ? jc3Var : woiVar;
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
                ba0 ba0VarN4 = ul8.n(cd9.s(4, rk6Var.o, ql2.y1(map.keySet()), map));
                ik6 ik6Var4 = new ik6(rk6Var, (byte) 3);
                this.x = true;
                return ba0VarN4.a(ik6Var4, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
