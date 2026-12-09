package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h54 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h54(rw8 rw8Var, String str, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 1;
        this.z = rw8Var;
        this.A = str;
        this.y = i;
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
            case 2:
                break;
        }
        return ((h54) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new h54((o54) obj2, this.y, (ea8) obj, ja3Var, (byte) 0);
            case 1:
                return new h54((rw8) obj2, (String) obj, this.y, ja3Var);
            case 2:
                return new h54((b2i) obj2, this.y, (String) obj, ja3Var, (byte) 2);
            default:
                return new h54((obi) obj2, this.y, (String) obj, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        int i = this.y;
        Object obj3 = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    Object objB = ((o54) obj3).d.b(i, (ea8) obj2, this);
                    return objB == jc3Var ? jc3Var : objB;
                }
                if (z) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                ao8 ao8Var = ((rw8) obj3).a;
                this.x = true;
                bm2 bm2Var = ao8Var.a;
                obj = bm2Var.e(qo6.b, "tmdb/{mediatype}/{tmdb_id}", new xn8((String) obj2, i, (byte) 0), new df7(bm2Var, (byte) 11), this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) obj;
                if (pbdVar.a()) {
                    pw8 pw8Var = (pw8) pbdVar.d;
                    if (pw8Var != null) {
                        return pw8Var;
                    }
                    ds.r("empty body");
                } else {
                    ds.r(bjb.n("HTTP ", pbdVar.a));
                }
                return null;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                this.x = true;
                obj = ((b2i) obj3).b.d(i, this, (String) obj2, "release_dates,images,watch/providers");
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar2 = (pbd) obj;
                Object obj4 = pbdVar2.d;
                if (!pbdVar2.a()) {
                    obj4 = null;
                }
                vjh vjhVar = (vjh) obj4;
                if (vjhVar != null) {
                    return vjhVar;
                }
                w46.b();
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                this.x = true;
                obj = ((obi) obj3).b.j(i, this, (String) obj2, "content_ratings,images,watch/providers");
                if (obj == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar3 = (pbd) obj;
                Object obj5 = pbdVar3.d;
                if (!pbdVar3.a()) {
                    obj5 = null;
                }
                cnh cnhVar = (cnh) obj5;
                if (cnhVar != null) {
                    return cnhVar;
                }
                w46.b();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h54(Object obj, int i, Object obj2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = i;
        this.A = obj2;
    }
}
