package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vu2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ cv2 y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu2(cv2 cv2Var, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cv2Var;
        this.z = j;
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
        return ((vu2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new vu2(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new vu2(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        nu2 nu2Var;
        Object objS;
        Object value2;
        nu2 nu2Var2;
        Object value3;
        nu2 nu2Var3;
        Object objO;
        Object value4;
        nu2 nu2Var4;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        long j = this.z;
        cv2 cv2Var = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        objS = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = cv2Var.n;
                do {
                    value = n5gVar.getValue();
                    nu2Var = (nu2) value;
                } while (!n5gVar.i(value, nu2.a(nu2Var, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, nu2Var.v.d(new Long(j)), null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -2097153, 2047)));
                xq2 xq2VarK = cv2Var.k();
                this.x = true;
                objS = ((w1) xq2VarK).s(j, this);
                if (objS == jc3Var) {
                    return jc3Var;
                }
                oq2 oq2Var = (oq2) objS;
                if (oq2Var instanceof nq2) {
                    n5g n5gVar2 = cv2Var.n;
                    do {
                        value3 = n5gVar2.getValue();
                        nu2Var3 = (nu2) value3;
                    } while (!n5gVar2.i(value3, nu2.a(nu2Var3, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, nu2Var3.u.i(new Long(j), ayc.k0((Iterable) ((nq2) oq2Var).a)), nu2Var3.v.l(new Long(j)), null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -3145729, 2047)));
                    return woiVar;
                }
                if (!(oq2Var instanceof mq2)) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar3 = cv2Var.n;
                do {
                    value2 = n5gVar3.getValue();
                    nu2Var2 = (nu2) value2;
                } while (!n5gVar3.i(value2, nu2.a(nu2Var2, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, nu2Var2.v.l(new Long(j)), null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -2097153, 2047)));
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    xq2 xq2VarK2 = cv2Var.k();
                    this.x = true;
                    objO = ((xq2) ((w1) xq2VarK2).t).o(j, this);
                    if (objO == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objO = obj;
                }
                p7i p7iVar = (p7i) objO;
                if (p7iVar == null) {
                    cv2Var.o.remove(new Long(j));
                    return woiVar;
                }
                n5g n5gVar4 = cv2Var.n;
                do {
                    value4 = n5gVar4.getValue();
                    nu2Var4 = (nu2) value4;
                } while (!n5gVar4.i(value4, nu2.a(nu2Var4, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, nu2Var4.s.i(new Long(j), p7iVar), null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -262145, 2047)));
                return woiVar;
        }
    }
}
