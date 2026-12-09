package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fya extends ojg implements ut5 {
    public final /* synthetic */ bea A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qza z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fya(qza qzaVar, bea beaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = qzaVar;
        this.A = beaVar;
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
        return ((fya) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bea beaVar = this.A;
        qza qzaVar = this.z;
        switch (b) {
            case 0:
                fya fyaVar = new fya(qzaVar, beaVar, ja3Var, (byte) 0);
                fyaVar.y = obj;
                return fyaVar;
            default:
                fya fyaVar2 = new fya(qzaVar, beaVar, ja3Var, (byte) 1);
                fyaVar2.y = obj;
                return fyaVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        Object acdVar2;
        Object value3;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        qza qzaVar = this.z;
        bea beaVar = this.A;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                n5g n5gVar = qzaVar.L;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        this.y = null;
                        this.x = true;
                        if (qzaVar.s(beaVar, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = woiVar;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, pxa.a((pxa) value2, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554239)));
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(qzaVar.I.a, "confirmNoteDelete failed for mediaType=" + beaVar.b, thA);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554239)));
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        this.y = null;
                        this.x = true;
                        if (qzaVar.s(beaVar, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = woiVar;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    n5g n5gVar2 = qzaVar.L;
                    do {
                        value3 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value3, pxa.a((pxa) value3, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -1, 33554415)));
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    leg.g0(qzaVar.I.a, "deleteNote failed for mediaType=" + beaVar.b, thA2);
                }
                return woiVar;
        }
    }
}
