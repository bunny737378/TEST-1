package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tqe implements p8a {
    public final /* synthetic */ xqe q;
    public final /* synthetic */ qm1 t;

    public tqe(xqe xqeVar, qm1 qm1Var) {
        this.q = xqeVar;
        this.t = qm1Var;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        if (i != 1 || fIntBitsToFloat == 0.0f) {
            return 0L;
        }
        jr jrVar = this.q.e;
        float fE = jrVar.e(fIntBitsToFloat);
        float f = fE - jrVar.f();
        jrVar.n.a(fE, 0.0f);
        return a(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        rqe rqeVar;
        if (ja3Var instanceof rqe) {
            rqeVar = (rqe) ja3Var;
            int i = rqeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                rqeVar.y = i - Integer.MIN_VALUE;
            } else {
                rqeVar = new rqe(this, (la3) ja3Var);
            }
        } else {
            rqeVar = new rqe(this, (la3) ja3Var);
        }
        Object objA = rqeVar.w;
        int i2 = rqeVar.y;
        if (i2 == 0) {
            d26.N(objA);
            float fE = qxi.e(j2);
            rqeVar.v = j;
            rqeVar.y = 1;
            objA = this.q.a(this.t, fE, rqeVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = rqeVar.v;
            d26.N(objA);
        }
        return new qxi(qsh.a(qxi.d(j), ((Number) objA).floatValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.p8a
    public final Object P0(long j, ja3 ja3Var) {
        sqe sqeVar;
        xqe xqeVar = this.q;
        jr jrVar = xqeVar.e;
        if (ja3Var instanceof sqe) {
            sqeVar = (sqe) ja3Var;
            int i = sqeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sqeVar.y = i - Integer.MIN_VALUE;
            } else {
                sqeVar = new sqe(this, (la3) ja3Var);
            }
        } else {
            sqeVar = new sqe(this, (la3) ja3Var);
        }
        Object obj = sqeVar.w;
        int i2 = sqeVar.y;
        if (i2 == 0) {
            d26.N(obj);
            float fE = qxi.e(j);
            float f = jrVar.f();
            float fE2 = jrVar.c().e();
            if (fE >= 0.0f || f <= fE2) {
                j = 0;
            } else {
                sqeVar.v = j;
                sqeVar.y = 1;
                Object objA = xqeVar.a(this.t, fE, sqeVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = sqeVar.v;
            d26.N(obj);
        }
        return new qxi(j);
    }

    public final long a(float f) {
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        jr jrVar = this.q.e;
        float fE = jrVar.e(fIntBitsToFloat);
        float f = fE - jrVar.f();
        jrVar.n.a(fE, 0.0f);
        return a(f);
    }
}
