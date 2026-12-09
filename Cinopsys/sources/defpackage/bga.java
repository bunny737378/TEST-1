package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bga extends ojg implements ut5 {
    public final /* synthetic */ bea A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ega z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bga(ega egaVar, bea beaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = egaVar;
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
        return ((bga) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bea beaVar = this.A;
        ega egaVar = this.z;
        switch (b) {
            case 0:
                bga bgaVar = new bga(egaVar, beaVar, ja3Var, (byte) 0);
                bgaVar.y = obj;
                return bgaVar;
            default:
                bga bgaVar2 = new bga(egaVar, beaVar, ja3Var, (byte) 1);
                bgaVar2.y = obj;
                return bgaVar2;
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
        ega egaVar = this.z;
        bea beaVar = this.A;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        this.y = null;
                        this.x = true;
                        if (egaVar.f(beaVar, this) == jc3Var) {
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
                    n5g n5gVar = egaVar.g;
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, zfa.a((zfa) value2, null, null, null, false, null, null, 0, null, false, 255)));
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(egaVar.f.a, "confirmDelete failed for mediaType=" + beaVar.b, thA);
                    n5g n5gVar2 = egaVar.g;
                    do {
                        value = n5gVar2.getValue();
                    } while (!n5gVar2.i(value, zfa.a((zfa) value, null, null, null, false, null, null, 0, null, false, 255)));
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        this.y = null;
                        this.x = true;
                        if (egaVar.f(beaVar, this) == jc3Var) {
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
                    n5g n5gVar3 = egaVar.g;
                    do {
                        value3 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value3, zfa.a((zfa) value3, null, null, null, false, null, null, 0, null, false, 959)));
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    leg.g0(egaVar.f.a, "deleteNote failed for mediaType=" + beaVar.b, thA2);
                }
                return woiVar;
        }
    }
}
