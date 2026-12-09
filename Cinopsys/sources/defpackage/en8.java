package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class en8 extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public xq2 x;
    public boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en8(oej oejVar, yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.x = oejVar;
        this.z = ythVar;
        this.A = str;
        this.B = z;
        this.C = euhVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((en8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.C;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new en8((qn8) obj2, obj, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new en8((qn8) obj2, obj, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new en8((oej) this.x, (yth) obj2, this.A, this.B, (euh) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        qn8 qn8Var;
        Object objE;
        mq8 mq8Var;
        yth ythVarM;
        qn8 qn8Var2;
        Object objE2;
        mq8 mq8Var2;
        yth ythVarM2;
        byte b = this.w;
        byte b2 = 0;
        Object obj2 = this.C;
        boolean z = this.B;
        String str = this.A;
        Object obj3 = this.z;
        jc3 jc3Var = jc3.q;
        wa7 wa7VarC0 = null;
        switch (b) {
            case 0:
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    qn8Var = (qn8) obj3;
                    br8 br8Var = qn8Var.q;
                    cn8 cn8Var = (cn8) obj2;
                    String str2 = cn8Var.a;
                    String str3 = cn8Var.b;
                    tn8 tn8Var = new tn8(str, Boolean.valueOf(z));
                    this.x = qn8Var;
                    this.y = true;
                    bm2 bm2Var = br8Var.a;
                    objE = bm2Var.e(qo6.c, "discussion/{provider}/{type}/{id}", new sm4((Object) str2, (Object) str3, (Object) tn8Var, (byte) 17), new ar8(bm2Var, b2), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qn8 qn8Var3 = (qn8) this.x;
                    d26.N(obj);
                    qn8Var = qn8Var3;
                    objE = obj;
                }
                pbd pbdVar = (pbd) objE;
                qn8Var.getClass();
                if (!pbdVar.a()) {
                    return new mq2(qn8.b(pbdVar, "comment_error_post_failed"));
                }
                Object obj4 = pbdVar.d;
                return (obj4 == null || (mq8Var = ((pq8) obj4).a) == null || (ythVarM = qn8Var.m(mq8Var, 0L)) == null) ? new mq2("comment_error_post_failed") : new nq2(ythVarM);
            case 1:
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    qn8Var2 = (qn8) obj3;
                    br8 br8Var2 = qn8Var2.q;
                    long j = ((yth) obj2).a;
                    tn8 tn8Var2 = new tn8(str, Boolean.valueOf(z));
                    this.x = qn8Var2;
                    this.y = true;
                    bm2 bm2Var2 = br8Var2.a;
                    objE2 = bm2Var2.e(qo6.e, "discussion/comments/{id}", new em7(j, (Object) tn8Var2, (byte) 2), new df7(bm2Var2, (byte) 27), this);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qn8 qn8Var4 = (qn8) this.x;
                    d26.N(obj);
                    qn8Var2 = qn8Var4;
                    objE2 = obj;
                }
                pbd pbdVar2 = (pbd) objE2;
                qn8Var2.getClass();
                if (!pbdVar2.a()) {
                    return new mq2(qn8.b(pbdVar2, "comment_error_update_failed"));
                }
                Object obj5 = pbdVar2.d;
                return (obj5 == null || (mq8Var2 = ((pq8) obj5).a) == null || (ythVarM2 = qn8Var2.m(mq8Var2, 0L)) == null) ? new mq2("comment_error_update_failed") : new nq2(ythVarM2);
            default:
                oej oejVar = (oej) this.x;
                boolean z4 = this.y;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vdj vdjVar = oejVar.q;
                long j2 = ((yth) obj3).a;
                euh euhVar = (euh) obj2;
                if (euhVar != null) {
                    naj najVarM = oej.m(euhVar);
                    ga7 ga7Var = ha7.d;
                    ga7Var.getClass();
                    id7 id7VarSerializer = naj.Companion.serializer();
                    id7VarSerializer.getClass();
                    wa7VarC0 = zsk.c0(ga7Var, najVarM, id7VarSerializer);
                }
                uej uejVar = new uej(str, z, wa7VarC0);
                this.y = true;
                bm2 bm2Var3 = vdjVar.a;
                Object objE3 = bm2Var3.e(qo6.c, bjb.k(j2, "comments/", "/replies"), new udj(uejVar, (byte) 0), new qcj(bm2Var3, (byte) 18), this);
                return objE3 == jc3Var ? jc3Var : objE3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en8(qn8 qn8Var, Object obj, String str, boolean z, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = qn8Var;
        this.C = obj;
        this.A = str;
        this.B = z;
    }
}
