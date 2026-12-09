package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q0g extends ojg implements ut5 {
    public final /* synthetic */ t0g A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ y0g y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0g(y0g y0gVar, String str, t0g t0gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = y0gVar;
        this.z = str;
        this.A = t0gVar;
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
        }
        return ((q0g) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new q0g(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new q0g(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new q0g(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objG;
        Object value;
        j0g j0gVar;
        String message;
        Object objA;
        Object value2;
        j0g j0gVar2;
        String message2;
        Object objM;
        Object value3;
        j0g j0gVar3;
        String message3;
        byte b = this.w;
        woi woiVar = woi.a;
        t0g t0gVar = this.A;
        String str = this.z;
        y0g y0gVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    objG = y0gVar.g(str, this);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = ((dcd) obj).q;
                }
                Throwable thA = dcd.a(objG);
                if (thA == null) {
                    return woiVar;
                }
                n5g n5gVar = t0gVar.j;
                do {
                    value = n5gVar.getValue();
                    j0gVar = (j0g) value;
                    message = thA.getMessage();
                    if (message == null) {
                        message = "Failed to follow user";
                    }
                } while (!n5gVar.i(value, j0g.a(j0gVar, null, null, null, null, message, null, false, null, false, 495)));
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    objA = y0gVar.a(str, this);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA = ((dcd) obj).q;
                }
                Throwable thA2 = dcd.a(objA);
                if (thA2 == null) {
                    return woiVar;
                }
                n5g n5gVar2 = t0gVar.j;
                do {
                    value2 = n5gVar2.getValue();
                    j0gVar2 = (j0g) value2;
                    message2 = thA2.getMessage();
                    if (message2 == null) {
                        message2 = "Failed to remove follower";
                    }
                } while (!n5gVar2.i(value2, j0g.a(j0gVar2, null, null, null, null, message2, null, false, null, false, 495)));
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    objM = y0gVar.m(str, this);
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
                Throwable thA3 = dcd.a(objM);
                if (thA3 == null) {
                    return woiVar;
                }
                n5g n5gVar3 = t0gVar.j;
                do {
                    value3 = n5gVar3.getValue();
                    j0gVar3 = (j0g) value3;
                    message3 = thA3.getMessage();
                    if (message3 == null) {
                        message3 = "Failed to unfollow user";
                    }
                } while (!n5gVar3.i(value3, j0g.a(j0gVar3, null, null, null, null, message3, null, false, null, false, 495)));
                return woiVar;
        }
    }
}
