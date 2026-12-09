package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ws5 extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ snc C;
    public final /* synthetic */ e4a D;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws5(qnc qncVar, String str, Integer num, Integer num2, snc sncVar, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
        this.z = str;
        this.A = num;
        this.B = num2;
        this.C = sncVar;
        this.D = e4aVar;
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
        return ((ws5) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ws5(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 0);
            default:
                return new ws5(this.y, this.z, this.A, this.B, this.C, this.D, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objG;
        Object objG2;
        byte b = this.w;
        woi woiVar = woi.a;
        Integer num = this.B;
        Integer num2 = this.A;
        qnc qncVar = this.y;
        jc3 jc3Var = jc3.q;
        e4a e4aVar = this.D;
        switch (b) {
            case 0:
                boolean z = this.x;
                snc sncVar = this.C;
                if (!z) {
                    d26.N(obj);
                    int iIntValue = num2.intValue();
                    int iIntValue2 = num.intValue();
                    Integer num3 = sncVar.x;
                    this.x = true;
                    objG = qncVar.p.g(iIntValue, iIntValue2, this, num3, this.z);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = obj;
                }
                zwh zwhVar = (zwh) objG;
                if (zwhVar == null) {
                    return woiVar;
                }
                snc sncVar2 = (snc) e4aVar.getValue();
                if (!e77.i(sncVar2 != null ? sncVar2.a : null, sncVar.a)) {
                    return woiVar;
                }
                String str = zwhVar.g;
                Double d = zwhVar.i;
                if (d == null) {
                    d = sncVar.f;
                }
                e4aVar.setValue(snc.a(sncVar, null, d, zwhVar.h, null, null, str, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -609, -1, 63));
                return woiVar;
            default:
                boolean z2 = this.x;
                snc sncVar3 = this.C;
                if (!z2) {
                    d26.N(obj);
                    int iIntValue3 = num2.intValue();
                    int iIntValue4 = num.intValue();
                    Integer num4 = sncVar3.x;
                    this.x = true;
                    objG2 = qncVar.p.g(iIntValue3, iIntValue4, this, num4, this.z);
                    if (objG2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG2 = obj;
                }
                zwh zwhVar2 = (zwh) objG2;
                if (zwhVar2 == null) {
                    return woiVar;
                }
                snc sncVar4 = (snc) e4aVar.getValue();
                if (!e77.i(sncVar4 != null ? sncVar4.a : null, sncVar3.a)) {
                    return woiVar;
                }
                String str2 = zwhVar2.g;
                Double d2 = zwhVar2.i;
                if (d2 == null) {
                    d2 = sncVar3.f;
                }
                e4aVar.setValue(snc.a(sncVar3, null, d2, zwhVar2.h, null, null, str2, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, -609, -1, 63));
                return woiVar;
        }
    }
}
