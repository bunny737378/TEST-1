package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zl1 extends ybd implements ut5 {
    public final /* synthetic */ v2 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ int C;
    public final /* synthetic */ et5 D;
    public o1d u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ sh9 x;
    public final /* synthetic */ gt5 y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl1(sh9 sh9Var, gt5 gt5Var, e4a e4aVar, v2 v2Var, boolean z, int i, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = sh9Var;
        this.y = gt5Var;
        this.z = e4aVar;
        this.A = v2Var;
        this.B = z;
        this.C = i;
        this.D = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zl1) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        zl1 zl1Var = new zl1(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
        zl1Var.w = obj;
        return zl1Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096 A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:8:0x0021, B:26:0x0092, B:28:0x0096, B:22:0x006f), top: B:34:0x0017 }] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        Object objI;
        jmb jmbVar;
        final o1d o1dVar;
        long j;
        gt5 gt5Var;
        o1d o1dVar2;
        Object obj2;
        final ujg ujgVar = (ujg) this.w;
        byte b = this.v;
        yhb yhbVar = yhb.a;
        sh9 sh9Var = this.x;
        woi woiVar = woi.a;
        final e4a e4aVar = this.z;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                this.w = ujgVar;
                this.v = (byte) 1;
                objA = ayg.a(ujgVar, this, 2);
                if (objA != jc3Var) {
                }
                return jc3Var;
            }
            if (b == 1) {
                d26.N(obj);
                objA = obj;
            } else {
                if (b == 2) {
                    d26.N(obj);
                    objI = obj;
                    jmbVar = (jmb) objI;
                    if (jmbVar == null) {
                        return woiVar;
                    }
                    o1dVar = new o1d();
                    o1dVar.q = sh9Var;
                    zhb zhbVar = new zhb(sh9Var);
                    zk4 zk4Var = dm1.a;
                    e4aVar.setValue(zhbVar);
                    j = jmbVar.a;
                    final v2 v2Var = this.A;
                    final boolean z = this.B;
                    final int i = this.C;
                    final et5 et5Var = this.D;
                    gt5Var = new gt5() { // from class: yl1
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            jmb jmbVar2 = (jmb) obj3;
                            ujg ujgVar2 = ujgVar;
                            float f = (int) (ujgVar2.w.Q >> 32);
                            v2 v2Var2 = v2Var;
                            float fB = f / v2Var2.b();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jmbVar2.c >> 32));
                            if (z) {
                                fIntBitsToFloat = ((int) (ujgVar2.w.Q >> 32)) - fIntBitsToFloat;
                            }
                            sh9 sh9Var2 = (sh9) v2Var2.get(zsk.u((int) (fIntBitsToFloat / fB), 0, i - 1));
                            o1d o1dVar3 = o1dVar;
                            if (sh9Var2 != o1dVar3.q) {
                                o1dVar3.q = sh9Var2;
                                zhb zhbVar2 = new zhb(sh9Var2);
                                zk4 zk4Var2 = dm1.a;
                                e4aVar.setValue(zhbVar2);
                                et5Var.b();
                            }
                            jmbVar2.a();
                            return woi.a;
                        }
                    };
                    this.w = null;
                    this.u = o1dVar;
                    this.v = (byte) 3;
                    if (yy1.i0(ujgVar, j, gt5Var, this) != jc3Var) {
                        o1dVar2 = o1dVar;
                    }
                    return jc3Var;
                }
                if (b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o1dVar2 = this.u;
                d26.N(obj);
            }
            obj2 = o1dVar2.q;
            if (obj2 != sh9Var) {
                this.y.j(obj2);
            }
            zk4 zk4Var2 = dm1.a;
            e4aVar.setValue(yhbVar);
            return woiVar;
            long j2 = ((jmb) objA).a;
            nz nzVar = new nz((byte) 15);
            this.w = ujgVar;
            this.v = (byte) 2;
            objI = yy1.I(ujgVar, j2, nzVar, this);
            if (objI != jc3Var) {
                jmbVar = (jmb) objI;
                if (jmbVar == null) {
                    return woiVar;
                }
                o1dVar = new o1d();
                o1dVar.q = sh9Var;
                zhb zhbVar2 = new zhb(sh9Var);
                zk4 zk4Var3 = dm1.a;
                e4aVar.setValue(zhbVar2);
                j = jmbVar.a;
                final v2 v2Var2 = this.A;
                final boolean z2 = this.B;
                final int i2 = this.C;
                final et5 et5Var2 = this.D;
                gt5Var = new gt5() { // from class: yl1
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        jmb jmbVar2 = (jmb) obj3;
                        ujg ujgVar2 = ujgVar;
                        float f = (int) (ujgVar2.w.Q >> 32);
                        v2 v2Var3 = v2Var2;
                        float fB = f / v2Var3.b();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jmbVar2.c >> 32));
                        if (z2) {
                            fIntBitsToFloat = ((int) (ujgVar2.w.Q >> 32)) - fIntBitsToFloat;
                        }
                        sh9 sh9Var2 = (sh9) v2Var3.get(zsk.u((int) (fIntBitsToFloat / fB), 0, i2 - 1));
                        o1d o1dVar3 = o1dVar;
                        if (sh9Var2 != o1dVar3.q) {
                            o1dVar3.q = sh9Var2;
                            zhb zhbVar3 = new zhb(sh9Var2);
                            zk4 zk4Var4 = dm1.a;
                            e4aVar.setValue(zhbVar3);
                            et5Var2.b();
                        }
                        jmbVar2.a();
                        return woi.a;
                    }
                };
                this.w = null;
                this.u = o1dVar;
                this.v = (byte) 3;
                if (yy1.i0(ujgVar, j, gt5Var, this) != jc3Var) {
                    o1dVar2 = o1dVar;
                    obj2 = o1dVar2.q;
                    if (obj2 != sh9Var) {
                        this.y.j(obj2);
                    }
                    zk4 zk4Var4 = dm1.a;
                    e4aVar.setValue(yhbVar);
                    return woiVar;
                }
            }
            return jc3Var;
        } catch (Throwable th) {
            zk4 zk4Var5 = dm1.a;
            e4aVar.setValue(yhbVar);
            throw th;
        }
    }
}
