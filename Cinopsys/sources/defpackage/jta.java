package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jta extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ y0g y;
    public final /* synthetic */ fua z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jta(y0g y0gVar, fua fuaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = y0gVar;
        this.z = fuaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((jta) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            case 1:
                return ((jta) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((jta) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        fua fuaVar = this.z;
        y0g y0gVar = this.y;
        switch (b) {
            case 0:
                return new jta(y0gVar, fuaVar, ja3Var, (byte) 0);
            case 1:
                return new jta(y0gVar, fuaVar, ja3Var, (byte) 1);
            default:
                return new jta(y0gVar, fuaVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objG;
        Object value;
        fta ftaVar;
        String message;
        Object objM;
        Object value2;
        fta ftaVar2;
        String message2;
        byte b = this.w;
        woi woiVar = woi.a;
        y0g y0gVar = this.y;
        jc3 jc3Var = jc3.q;
        fua fuaVar = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVarJ = y0gVar.j();
                ita itaVar = new ita(fuaVar, (byte) 0);
                this.x = true;
                oycVarJ.a(itaVar, this);
                return jc3Var;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    String str = fuaVar.n;
                    this.x = true;
                    objG = y0gVar.g(str, this);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = ((dcd) obj).q;
                }
                if (!(objG instanceof acd)) {
                    fuaVar.i.b(new mp(np.t));
                }
                Throwable thA = dcd.a(objG);
                if (thA == null) {
                    return woiVar;
                }
                n5g n5gVar = fuaVar.q;
                do {
                    value = n5gVar.getValue();
                    ftaVar = (fta) value;
                    message = thA.getMessage();
                    if (message == null) {
                        message = "Failed to follow user";
                    }
                } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, message, -1, 131071)));
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    String str2 = fuaVar.n;
                    this.x = true;
                    objM = y0gVar.m(str2, this);
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objM = ((dcd) obj).q;
                }
                if (!(objM instanceof acd)) {
                    fuaVar.i.b(new mp(np.u));
                }
                Throwable thA2 = dcd.a(objM);
                if (thA2 == null) {
                    return woiVar;
                }
                n5g n5gVar2 = fuaVar.q;
                do {
                    value2 = n5gVar2.getValue();
                    ftaVar2 = (fta) value2;
                    message2 = thA2.getMessage();
                    if (message2 == null) {
                        message2 = "Failed to unfollow user";
                    }
                } while (!n5gVar2.i(value2, fta.a(ftaVar2, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, message2, -1, 131071)));
                return woiVar;
        }
    }
}
