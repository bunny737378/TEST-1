package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r7f extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ w7f y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r7f(w7f w7fVar, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = w7fVar;
        this.z = str;
        this.A = str2;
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
        }
        return ((r7f) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new r7f(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new r7f(this.y, this.z, this.A, ja3Var, (byte) 1);
            case 2:
                return new r7f(this.y, this.z, this.A, ja3Var, (byte) 2);
            default:
                return new r7f(this.y, this.z, this.A, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.A;
        String str2 = this.z;
        w7f w7fVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                m6f m6fVar = w7fVar.a;
                this.x = true;
                Object objA = m6fVar.a(str2, str, this);
                return objA == jc3Var ? jc3Var : objA;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                m6f m6fVar2 = w7fVar.a;
                this.x = true;
                bm2 bm2Var = m6fVar2.a;
                Object objE = bm2Var.e(qo6.b, "tv/{id}", new sq3(str2, str, (byte) 17), new s69(bm2Var, (byte) 27), this);
                return objE == jc3Var ? jc3Var : objE;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                m6f m6fVar3 = w7fVar.a;
                this.x = true;
                bm2 bm2Var2 = m6fVar3.a;
                Object objE2 = bm2Var2.e(qo6.b, "anime/episodes/{id}", new sq3(str2, str, (byte) 13), new s69(bm2Var2, (byte) 23), this);
                return objE2 == jc3Var ? jc3Var : objE2;
            default:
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
                m6f m6fVar4 = w7fVar.a;
                this.x = true;
                bm2 bm2Var3 = m6fVar4.a;
                Object objE3 = bm2Var3.e(qo6.b, "tv/episodes/{id}", new sq3(str2, str, (byte) 15), new s69(bm2Var3, (byte) 28), this);
                return objE3 == jc3Var ? jc3Var : objE3;
        }
    }
}
