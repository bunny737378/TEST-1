package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s5f {
    public final bm2 a;

    public s5f(bm2 bm2Var) {
        this.a = bm2Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, la3 la3Var) {
        q5f q5fVar;
        qo6 qo6Var;
        String str2;
        if (la3Var instanceof q5f) {
            q5fVar = (q5f) la3Var;
            int i = q5fVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                q5fVar.z = i - Integer.MIN_VALUE;
            } else {
                q5fVar = new q5f(this, la3Var);
            }
        } else {
            q5fVar = new q5f(this, la3Var);
        }
        q5f q5fVar2 = q5fVar;
        Object objE = q5fVar2.x;
        int i2 = q5fVar2.z;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            b5f b5fVar = new b5f(str, b);
            bm2 bm2Var = this.a;
            s69 s69Var = new s69(bm2Var, (byte) 19);
            q5fVar2.v = qo6Var2;
            q5fVar2.w = "calendar/v2/{type}.json";
            q5fVar2.z = 1;
            objE = bm2Var.e(qo6Var2, "calendar/v2/{type}.json", b5fVar, s69Var, q5fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            qo6Var = qo6Var2;
            str2 = "calendar/v2/{type}.json";
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = q5fVar2.w;
            qo6Var = q5fVar2.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str2);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(int i, la3 la3Var, String str, String str2) {
        r5f r5fVar;
        qo6 qo6Var;
        String str3;
        if (la3Var instanceof r5f) {
            r5fVar = (r5f) la3Var;
            int i2 = r5fVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r5fVar.z = i2 - Integer.MIN_VALUE;
            } else {
                r5fVar = new r5f(this, la3Var);
            }
        } else {
            r5fVar = new r5f(this, la3Var);
        }
        r5f r5fVar2 = r5fVar;
        Object objE = r5fVar2.x;
        int i3 = r5fVar2.z;
        byte b = 1;
        if (i3 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            vn8 vn8Var = new vn8(i, str, str2, b);
            bm2 bm2Var = this.a;
            s69 s69Var = new s69(bm2Var, (byte) 20);
            r5fVar2.v = qo6Var2;
            r5fVar2.w = "calendar/v2/{year}/{month}/{type}.json";
            r5fVar2.z = 1;
            objE = bm2Var.e(qo6Var2, "calendar/v2/{year}/{month}/{type}.json", vn8Var, s69Var, r5fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            qo6Var = qo6Var2;
            str3 = "calendar/v2/{year}/{month}/{type}.json";
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = r5fVar2.w;
            qo6Var = r5fVar2.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str3);
        return null;
    }
}
