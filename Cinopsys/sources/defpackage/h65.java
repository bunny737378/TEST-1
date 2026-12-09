package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h65 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ k65 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h65(k65 k65Var, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = k65Var;
        this.z = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((h65) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.z;
        k65 k65Var = this.y;
        switch (b) {
            case 0:
                return new h65(k65Var, str, ja3Var, (byte) 0);
            default:
                return new h65(k65Var, str, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objK;
        wh9 wh9Var;
        Object objK2;
        wh9 wh9Var2;
        byte b = this.w;
        woi woiVar = woi.a;
        rmg rmgVar = rmg.U;
        jc3 jc3Var = jc3.q;
        String str = this.z;
        switch (b) {
            case 0:
                byte b2 = this.x;
                k65 k65Var = this.y;
                if (b2 == 0) {
                    d26.N(obj);
                    m45 m45Var = k65Var.c;
                    wh9 wh9Var3 = wh9.t;
                    this.x = (byte) 1;
                    if (m45Var.a(str, wh9Var3, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 == 1) {
                    d26.N(obj);
                } else {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objK = obj;
                }
                if (!(((Number) objK).intValue() > 0)) {
                    return woiVar;
                }
                wh9Var = wh9.t;
                this.x = (byte) 3;
                if (k65Var.l(rmg.V, wh9Var, this.z, null, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                utg utgVar = k65Var.h;
                wh9 wh9Var4 = wh9.t;
                this.x = (byte) 2;
                objK = utgVar.k(rmgVar, wh9Var4, str, this);
                if (objK != jc3Var) {
                    if (!(((Number) objK).intValue() > 0)) {
                        return woiVar;
                    }
                    wh9Var = wh9.t;
                    this.x = (byte) 3;
                    if (k65Var.l(rmg.V, wh9Var, this.z, null, this) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            default:
                byte b3 = this.x;
                k65 k65Var2 = this.y;
                if (b3 == 0) {
                    d26.N(obj);
                    m45 m45Var2 = k65Var2.c;
                    wh9 wh9Var5 = wh9.u;
                    this.x = (byte) 1;
                    if (m45Var2.a(str, wh9Var5, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 == 1) {
                    d26.N(obj);
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objK2 = obj;
                }
                if (!(((Number) objK2).intValue() > 0)) {
                    return woiVar;
                }
                wh9Var2 = wh9.u;
                this.x = (byte) 3;
                if (k65Var2.l(rmg.V, wh9Var2, this.z, null, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                utg utgVar2 = k65Var2.h;
                wh9 wh9Var6 = wh9.u;
                this.x = (byte) 2;
                objK2 = utgVar2.k(rmgVar, wh9Var6, str, this);
                if (objK2 != jc3Var) {
                    if (!(((Number) objK2).intValue() > 0)) {
                        return woiVar;
                    }
                    wh9Var2 = wh9.u;
                    this.x = (byte) 3;
                    if (k65Var2.l(rmg.V, wh9Var2, this.z, null, this) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
        }
    }
}
