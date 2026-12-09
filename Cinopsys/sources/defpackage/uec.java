package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uec extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ q8e B;
    public final /* synthetic */ yec C;
    public final /* synthetic */ boolean D;
    public Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte w;
    public q8e x;
    public yec y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uec(q8e q8eVar, Object obj, yec yecVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = q8eVar;
        this.F = obj;
        this.C = yecVar;
        this.D = z;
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
        return ((uec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.F;
        switch (b) {
            case 0:
                return new uec(this.B, (ev1) obj2, this.C, this.D, ja3Var, (byte) 0);
            default:
                return new uec(this.B, (l1f) obj2, this.C, this.D, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:9:0x0026, B:24:0x0080, B:28:0x0087), top: B:70:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[Catch: all -> 0x0117, TRY_LEAVE, TryCatch #1 {all -> 0x0117, blocks: (B:43:0x00ad, B:56:0x0101, B:60:0x0108), top: B:72:0x00ad }] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        ev1 ev1Var;
        yec yecVar;
        q8e q8eVar;
        boolean z;
        q8e q8eVar2;
        Object objI;
        ev1 ev1Var2;
        k3b k3bVar;
        String str;
        l1f l1fVar;
        q8e q8eVar3;
        boolean z2;
        q8e q8eVar4;
        Integer num;
        Object objI2;
        k3b k3bVar2;
        String str2;
        byte b = this.w;
        boolean z3 = this.D;
        yec yecVar2 = this.C;
        Object obj2 = this.F;
        q8e q8eVar5 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                byte b2 = this.A;
                try {
                    if (b2 == 0) {
                        d26.N(obj);
                        ev1 ev1Var3 = (ev1) obj2;
                        this.x = q8eVar5;
                        this.E = ev1Var3;
                        this.y = yecVar2;
                        this.z = z3;
                        this.A = (byte) 1;
                        if (q8eVar5.a(this) == jc3Var) {
                            return jc3Var;
                        }
                        ev1Var = ev1Var3;
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yec yecVar3 = this.y;
                            ev1Var2 = (ev1) this.E;
                            q8eVar2 = this.x;
                            try {
                                d26.N(obj);
                                yecVar = yecVar3;
                                objI = obj;
                                str = (String) objI;
                                if (str == null) {
                                    q8eVar = q8eVar2;
                                    k3bVar = null;
                                } else {
                                    yecVar.getClass();
                                    q8eVar = q8eVar2;
                                    k3bVar = new k3b(yec.s(ev1Var2), str);
                                }
                                q8eVar.d();
                                return k3bVar;
                            } catch (Throwable th) {
                                th = th;
                                q8eVar2.d();
                                throw th;
                            }
                        }
                        z3 = this.z;
                        yecVar2 = this.y;
                        ev1 ev1Var4 = (ev1) this.E;
                        q8eVar5 = this.x;
                        d26.N(obj);
                        ev1Var = ev1Var4;
                    }
                    Integer num2 = ev1Var.b;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        cd9 cd9Var = yecVar.d;
                        int i = ev1Var.i;
                        int i2 = ev1Var.j;
                        this.x = q8eVar;
                        this.E = ev1Var;
                        this.y = yecVar;
                        this.A = (byte) 2;
                        objI = cd9Var.i(iIntValue, i, i2, z, this);
                        if (objI == jc3Var) {
                            return jc3Var;
                        }
                        ev1Var2 = ev1Var;
                        q8eVar2 = q8eVar;
                        str = (String) objI;
                        if (str == null) {
                            q8eVar = q8eVar2;
                            k3bVar = null;
                        } else {
                            yecVar.getClass();
                            q8eVar = q8eVar2;
                            k3bVar = new k3b(yec.s(ev1Var2), str);
                        }
                    } else {
                        k3bVar = null;
                    }
                    q8eVar.d();
                    return k3bVar;
                } catch (Throwable th2) {
                    th = th2;
                    q8eVar2 = q8eVar;
                    q8eVar2.d();
                    throw th;
                }
                yecVar = yecVar2;
                q8eVar = q8eVar5;
                z = z3;
            default:
                byte b3 = this.A;
                try {
                    if (b3 == 0) {
                        d26.N(obj);
                        l1f l1fVar2 = (l1f) obj2;
                        this.x = q8eVar5;
                        this.E = l1fVar2;
                        this.y = yecVar2;
                        this.z = z3;
                        this.A = (byte) 1;
                        if (q8eVar5.a(this) == jc3Var) {
                            return jc3Var;
                        }
                        l1fVar = l1fVar2;
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            l1f l1fVar3 = (l1f) this.E;
                            q8eVar4 = this.x;
                            try {
                                d26.N(obj);
                                l1fVar = l1fVar3;
                                objI2 = obj;
                                str2 = (String) objI2;
                                if (str2 == null) {
                                    q8eVar3 = q8eVar4;
                                    k3bVar2 = null;
                                } else {
                                    q8eVar3 = q8eVar4;
                                    k3bVar2 = new k3b(l1fVar.a, str2);
                                }
                                q8eVar3.d();
                                return k3bVar2;
                            } catch (Throwable th3) {
                                th = th3;
                                q8eVar4.d();
                                throw th;
                            }
                        }
                        z3 = this.z;
                        yecVar2 = this.y;
                        l1f l1fVar4 = (l1f) this.E;
                        q8eVar5 = this.x;
                        d26.N(obj);
                        l1fVar = l1fVar4;
                    }
                    oba obaVar = l1fVar.i;
                    if (obaVar == null || (num = l1fVar.b) == null) {
                        k3bVar2 = null;
                    } else {
                        int iIntValue2 = num.intValue();
                        cd9 cd9Var2 = yecVar2.d;
                        int i3 = obaVar.a;
                        int i4 = obaVar.b;
                        this.x = q8eVar3;
                        this.E = l1fVar;
                        this.y = null;
                        this.A = (byte) 2;
                        objI2 = cd9Var2.i(iIntValue2, i3, i4, z2, this);
                        if (objI2 == jc3Var) {
                            return jc3Var;
                        }
                        q8eVar4 = q8eVar3;
                        str2 = (String) objI2;
                        if (str2 == null) {
                            q8eVar3 = q8eVar4;
                            k3bVar2 = null;
                        } else {
                            q8eVar3 = q8eVar4;
                            k3bVar2 = new k3b(l1fVar.a, str2);
                        }
                    }
                    q8eVar3.d();
                    return k3bVar2;
                } catch (Throwable th4) {
                    th = th4;
                    q8eVar4 = q8eVar3;
                    q8eVar4.d();
                    throw th;
                }
                q8eVar3 = q8eVar5;
                z2 = z3;
        }
    }
}
