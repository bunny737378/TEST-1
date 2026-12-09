package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class va implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ d5g t;

    public /* synthetic */ va(d5g d5gVar, byte b) {
        this.q = b;
        this.t = d5gVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        d5g d5gVar = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.o(((ib) d5gVar.getValue()).d);
                xcdVar.p(((ib) d5gVar.getValue()).d);
                xcdVar.c(((ib) d5gVar.getValue()).c);
                break;
            case 1:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.m(((ib) d5gVar.getValue()).h);
                xcdVar2.c(((ib) d5gVar.getValue()).g);
                break;
            case 2:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.o(((ib) d5gVar.getValue()).f);
                xcdVar3.p(fb.c / fb.b);
                xcdVar3.c(((ib) d5gVar.getValue()).e);
                break;
            case 3:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ib1 ib1Var = (ib1) d5gVar.getValue();
                ph4.H0(ph4Var, wl2.c(0.64f * (ib1Var != null ? ib1Var.d : 0.0f), -72057594037927936L), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 4:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                ib1 ib1Var2 = (ib1) d5gVar.getValue();
                xcdVar4.c(ib1Var2 != null ? ib1Var2.g : 0.0f);
                break;
            case 5:
                xcd xcdVar5 = (xcd) obj;
                xcdVar5.getClass();
                xcdVar5.s(((Number) d5gVar.getValue()).floatValue() >= 1.0f ? qf2.a : n86.g);
                xcdVar5.f(true);
                break;
            case 6:
                xcd xcdVar6 = (xcd) obj;
                xcdVar6.getClass();
                xcdVar6.D(((Number) d5gVar.getValue()).floatValue() * 0.5f);
                break;
            default:
                xcd xcdVar7 = (xcd) obj;
                xcdVar7.getClass();
                xcdVar7.D(((Number) d5gVar.getValue()).floatValue() * 0.5f);
                break;
        }
        return woiVar;
    }
}
