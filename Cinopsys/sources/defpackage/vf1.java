package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vf1 extends ybd implements ut5 {
    public final /* synthetic */ hc3 A;
    public final /* synthetic */ lqh B;
    public n5g u;
    public cmb v;
    public long w;
    public int x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(hc3 hc3Var, lqh lqhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = hc3Var;
        this.B = lqhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((vf1) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        vf1 vf1Var = new vf1(this.A, this.B, ja3Var);
        vf1Var.z = obj;
        return vf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #3 {all -> 0x00c7, blocks: (B:8:0x0018, B:33:0x00b7, B:35:0x00bb), top: B:47:0x0018 }] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        n5g n5gVarA;
        long jC;
        cmb cmbVar;
        Object objA;
        int i;
        cmb cmbVar2;
        n5g n5gVar;
        n5g n5gVar2;
        Object objJ;
        jmb jmbVar;
        ujg ujgVar = (ujg) this.z;
        byte b = this.y;
        byte b2 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            n5gVarA = o5g.a(Boolean.FALSE);
            jC = ujgVar.k().c();
            this.z = ujgVar;
            this.u = n5gVarA;
            cmbVar = cmb.q;
            this.v = cmbVar;
            this.w = jC;
            this.y = (byte) 1;
            objA = ayg.a(ujgVar, this, 1);
            if (objA != jc3Var) {
            }
            return jc3Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n5gVar2 = this.u;
                try {
                    d26.N(obj);
                    objJ = obj;
                    jmbVar = (jmb) objJ;
                    if (jmbVar != null) {
                        jmbVar.a();
                    }
                    Boolean bool = Boolean.FALSE;
                    n5gVar2.getClass();
                    n5gVar2.n(null, bool);
                    return woi.a;
                } catch (Throwable th) {
                    th = th;
                    Boolean bool2 = Boolean.FALSE;
                    n5gVar2.getClass();
                    n5gVar2.n(null, bool2);
                    throw th;
                }
            }
            int i2 = this.x;
            jC = this.w;
            cmbVar2 = this.v;
            n5gVar = this.u;
            try {
                d26.N(obj);
                Boolean bool3 = Boolean.FALSE;
                n5gVar.getClass();
                n5gVar.n(null, bool3);
            } catch (dmb unused) {
                i = i2;
                n5gVarA = n5gVar;
                i53.A(this.A, null, lc3.v, new l6((byte) 5, ja3Var, (Object) n5gVarA, (Object) this.B), 1);
                this.z = null;
                this.u = n5gVarA;
                this.v = null;
                this.w = jC;
                this.x = i;
                this.y = (byte) 3;
                objJ = ayg.j(ujgVar, cmbVar2, this);
                if (objJ != jc3Var) {
                    n5gVar2 = n5gVarA;
                    jmbVar = (jmb) objJ;
                    if (jmbVar != null) {
                        jmbVar.a();
                    }
                    Boolean bool4 = Boolean.FALSE;
                    n5gVar2.getClass();
                    n5gVar2.n(null, bool4);
                }
                return jc3Var;
            } catch (Throwable th2) {
                th = th2;
                n5gVar2 = n5gVar;
                Boolean bool5 = Boolean.FALSE;
                n5gVar2.getClass();
                n5gVar2.n(null, bool5);
                throw th;
            }
            return woi.a;
        }
        jC = this.w;
        cmb cmbVar3 = this.v;
        n5g n5gVar3 = this.u;
        d26.N(obj);
        cmbVar = cmbVar3;
        n5gVarA = n5gVar3;
        objA = obj;
        i = ((jmb) objA).i;
        if (i == 1 || i == 3) {
            try {
                try {
                    ba baVar = new ba(cmbVar, ja3Var, b2);
                    this.z = ujgVar;
                    this.u = n5gVarA;
                    this.v = cmbVar;
                    this.w = jC;
                    this.x = i;
                    this.y = (byte) 2;
                    if (ujgVar.m(jC, baVar, this) != jc3Var) {
                        n5gVar = n5gVarA;
                        Boolean bool6 = Boolean.FALSE;
                        n5gVar.getClass();
                        n5gVar.n(null, bool6);
                    }
                } catch (dmb unused2) {
                    cmbVar2 = cmbVar;
                    i53.A(this.A, null, lc3.v, new l6((byte) 5, ja3Var, (Object) n5gVarA, (Object) this.B), 1);
                    this.z = null;
                    this.u = n5gVarA;
                    this.v = null;
                    this.w = jC;
                    this.x = i;
                    this.y = (byte) 3;
                    objJ = ayg.j(ujgVar, cmbVar2, this);
                    if (objJ != jc3Var) {
                        n5gVar2 = n5gVarA;
                        jmbVar = (jmb) objJ;
                        if (jmbVar != null) {
                            jmbVar.a();
                        }
                        Boolean bool7 = Boolean.FALSE;
                        n5gVar2.getClass();
                        n5gVar2.n(null, bool7);
                        return woi.a;
                    }
                }
                return jc3Var;
            } catch (Throwable th3) {
                th = th3;
                n5gVar2 = n5gVarA;
                Boolean bool8 = Boolean.FALSE;
                n5gVar2.getClass();
                n5gVar2.n(null, bool8);
                throw th;
            }
        }
        return woi.a;
    }
}
