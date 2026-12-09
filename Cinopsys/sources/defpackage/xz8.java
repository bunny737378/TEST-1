package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xz8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ p09 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xz8(p09 p09Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = p09Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 1:
                return ((xz8) v((ja3) obj2, (List) obj)).x(woiVar);
            case 2:
                return ((xz8) v((ja3) obj2, (List) obj)).x(woiVar);
            case 3:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 4:
                return ((xz8) v((ja3) obj2, (List) obj)).x(woiVar);
            case 5:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 6:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 7:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 8:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 9:
                return ((xz8) v((ja3) obj2, (String) obj)).x(woiVar);
            case 10:
                return ((xz8) v((ja3) obj2, (List) obj)).x(woiVar);
            default:
                return ((xz8) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                xz8 xz8Var = new xz8(this.z, ja3Var, (byte) 0);
                xz8Var.y = obj;
                return xz8Var;
            case 1:
                xz8 xz8Var2 = new xz8(this.z, ja3Var, (byte) 1);
                xz8Var2.y = obj;
                return xz8Var2;
            case 2:
                xz8 xz8Var3 = new xz8(this.z, ja3Var, (byte) 2);
                xz8Var3.y = obj;
                return xz8Var3;
            case 3:
                xz8 xz8Var4 = new xz8(this.z, ja3Var, (byte) 3);
                xz8Var4.y = obj;
                return xz8Var4;
            case 4:
                xz8 xz8Var5 = new xz8(this.z, ja3Var, (byte) 4);
                xz8Var5.y = obj;
                return xz8Var5;
            case 5:
                xz8 xz8Var6 = new xz8(this.z, ja3Var, (byte) 5);
                xz8Var6.y = obj;
                return xz8Var6;
            case 6:
                xz8 xz8Var7 = new xz8(this.z, ja3Var, (byte) 6);
                xz8Var7.y = obj;
                return xz8Var7;
            case 7:
                xz8 xz8Var8 = new xz8(this.z, ja3Var, (byte) 7);
                xz8Var8.y = obj;
                return xz8Var8;
            case 8:
                xz8 xz8Var9 = new xz8(this.z, ja3Var, (byte) 8);
                xz8Var9.y = obj;
                return xz8Var9;
            case 9:
                xz8 xz8Var10 = new xz8(this.z, ja3Var, (byte) 9);
                xz8Var10.y = obj;
                return xz8Var10;
            case 10:
                xz8 xz8Var11 = new xz8(this.z, ja3Var, (byte) 10);
                xz8Var11.y = obj;
                return xz8Var11;
            default:
                xz8 xz8Var12 = new xz8(this.z, ja3Var, (byte) 11);
                xz8Var12.y = obj;
                return xz8Var12;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        p09 p09Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str = (String) this.y;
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
                t69 t69Var = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var = t69Var.a;
                Object objE = bm2Var.e(qo6.b, "sync/collection", new bf6(str, (byte) 24), new ar8(bm2Var, (byte) 15), this);
                return objE == jc3Var ? jc3Var : objE;
            case 1:
                List list = (List) this.y;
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
                ok2 ok2Var = p09Var.i;
                wh9 wh9Var = wh9.t;
                this.y = null;
                this.x = true;
                return ok2Var.a(list, wh9Var, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                List list2 = (List) this.y;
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
                ok2 ok2Var2 = p09Var.i;
                wh9 wh9Var2 = wh9.u;
                this.y = null;
                this.x = true;
                return ok2Var2.a(list2, wh9Var2, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                String str2 = (String) this.y;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var2 = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var2 = t69Var2.a;
                Object objE2 = bm2Var2.e(qo6.b, "sync/dropped", new bf6(str2, (byte) 21), new ar8(bm2Var2, (byte) 16), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            case 4:
                List list3 = (List) this.y;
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
                sc6 sc6Var = p09Var.j;
                this.y = null;
                this.x = true;
                return sc6Var.e(list3, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                String str3 = (String) this.y;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var3 = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var3 = t69Var3.a;
                Object objE3 = bm2Var3.e(qo6.b, "sync/seasons/dropped", new bf6(str3, (byte) 25), new ar8(bm2Var3, (byte) 17), this);
                return objE3 == jc3Var ? jc3Var : objE3;
            case 6:
                String str4 = (String) this.y;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var4 = p09Var.a;
                this.y = null;
                this.x = true;
                Object objD = t69.d(t69Var4, str4, this, 6);
                return objD == jc3Var ? jc3Var : objD;
            case 7:
                String str5 = (String) this.y;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var5 = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var4 = t69Var5.a;
                Object objE4 = bm2Var4.e(qo6.b, "sync/ratings", new bf6(str5, (byte) 26), new ar8(bm2Var4, (byte) 25), this);
                return objE4 == jc3Var ? jc3Var : objE4;
            case 8:
                String str6 = (String) this.y;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var6 = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var5 = t69Var6.a;
                Object objE5 = bm2Var5.e(qo6.b, "sync/watched", new bf6(str6, (byte) 27), new ar8(bm2Var5, (byte) 28), this);
                return objE5 == jc3Var ? jc3Var : objE5;
            case 9:
                String str7 = (String) this.y;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t69 t69Var7 = p09Var.a;
                this.y = null;
                this.x = true;
                bm2 bm2Var6 = t69Var7.a;
                Object objE6 = bm2Var6.e(qo6.b, "watchlist/items", new bf6(str7, (byte) 22), new ar8(bm2Var6, (byte) 29), this);
                return objE6 == jc3Var ? jc3Var : objE6;
            case 10:
                List list4 = (List) this.y;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = p09Var.d;
                this.y = null;
                this.x = true;
                return ateVar.z(list4, this) == jc3Var ? jc3Var : woiVar;
            default:
                List list5 = (List) this.y;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var = p09Var.g;
                this.y = null;
                this.x = true;
                return mv9Var.r(list5, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
