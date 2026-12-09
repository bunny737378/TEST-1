package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class os3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ do7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os3(do7 do7Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = do7Var;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((os3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        do7 do7Var = this.y;
        switch (b) {
            case 0:
                return new os3(do7Var, ja3Var, (byte) 0);
            case 1:
                return new os3(do7Var, ja3Var, (byte) 1);
            case 2:
                return new os3(do7Var, ja3Var, (byte) 2);
            case 3:
                return new os3(do7Var, ja3Var, (byte) 3);
            case 4:
                return new os3(do7Var, ja3Var, (byte) 4);
            case 5:
                return new os3(do7Var, ja3Var, (byte) 5);
            case 6:
                return new os3(do7Var, ja3Var, (byte) 6);
            case 7:
                return new os3(do7Var, ja3Var, (byte) 7);
            case 8:
                return new os3(do7Var, ja3Var, (byte) 8);
            case 9:
                return new os3(do7Var, ja3Var, (byte) 9);
            case 10:
                return new os3(do7Var, ja3Var, (byte) 10);
            default:
                return new os3(do7Var, ja3Var, (byte) 11);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = woi.a;
        do7 do7Var = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        int iH = ((c4b) do7Var.d.b).h() + 1;
                        this.x = true;
                        if (do7Var.f(iH, 0, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (IllegalArgumentException unused) {
                    return obj2;
                }
            case 1:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        int iH2 = ((c4b) do7Var.d.b).h() - 1;
                        this.x = true;
                        if (do7Var.f(iH2, 0, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (IllegalArgumentException unused2) {
                    return obj2;
                }
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    sy syVar = new sy(2, ja3Var, (byte) 5);
                    this.x = true;
                    return do7Var.b(k4a.q, syVar, this) == jc3Var ? jc3Var : obj2;
                }
                if (z3) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z4) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var2 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z5) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var3 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z6) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var4 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z7) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var5 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z8) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var6 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z9) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var7 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z10) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var8 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z11) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var9 = do7.w;
                    return do7Var.f(0, 0, this) == jc3Var ? jc3Var : obj2;
                }
                if (z12) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
