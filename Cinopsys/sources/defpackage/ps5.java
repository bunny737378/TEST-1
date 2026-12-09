package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ps5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ qnc w;

    public /* synthetic */ ps5(e4a e4aVar, hc3 hc3Var, e4a e4aVar2, qnc qncVar, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = hc3Var;
        this.v = e4aVar2;
        this.w = qncVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        l1i l1iVar;
        snc sncVarG0;
        snc sncVarG1;
        byte b = this.q;
        woi woiVar = woi.a;
        hc3 hc3Var = this.u;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                eg egVar = (eg) obj;
                egVar.getClass();
                mui muiVar = egVar.p;
                int iOrdinal = egVar.c.ordinal();
                if (iOrdinal == 0) {
                    if (muiVar == null || (l1iVar = muiVar.e) == null) {
                        return woiVar;
                    }
                    e4aVar.setValue(l1iVar);
                    return woiVar;
                }
                if (iOrdinal == 1) {
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                if (muiVar == null || (sncVarG0 = rpe.g0(muiVar)) == null) {
                    return woiVar;
                }
                e4a e4aVar2 = this.v;
                e4aVar2.setValue(sncVarG0);
                String str = sncVarG0.w;
                Integer num = sncVarG0.u;
                Integer num2 = sncVarG0.v;
                if (str == null || num == null || num2 == null) {
                    return woiVar;
                }
                i53.A(hc3Var, null, null, new ws5(this.w, str, num, num2, sncVarG0, e4aVar2, null, (byte) 0), 3);
                return woiVar;
            default:
                eg egVar2 = (eg) obj;
                egVar2.getClass();
                mui muiVar2 = egVar2.p;
                if (muiVar2 != null) {
                    if (muiVar2.g()) {
                        l1i l1iVar2 = muiVar2.e;
                        if (l1iVar2 != null) {
                            e4aVar.setValue(l1iVar2);
                        }
                    } else if (muiVar2.f() && (sncVarG1 = rpe.g0(muiVar2)) != null) {
                        e4a e4aVar3 = this.v;
                        e4aVar3.setValue(sncVarG1);
                        String str2 = sncVarG1.w;
                        Integer num3 = sncVarG1.u;
                        Integer num4 = sncVarG1.v;
                        if (str2 != null && num3 != null && num4 != null) {
                            i53.A(hc3Var, null, null, new ws5(this.w, str2, num3, num4, sncVarG1, e4aVar3, null, (byte) 1), 3);
                        }
                    }
                }
                return woiVar;
        }
    }
}
