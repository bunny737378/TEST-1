package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gt3 extends s0 {
    public final /* synthetic */ byte a;
    public final zu1 b;

    public /* synthetic */ gt3(zu1 zu1Var, byte b) {
        this.a = b;
        this.b = zu1Var;
    }

    @Override // defpackage.s0
    public final zu1 a() {
        byte b = this.a;
        return this.b;
    }

    @Override // defpackage.s0
    public final sa3 b() {
        switch (this.a) {
            case 0:
                return it3.a;
            default:
                return kgk.a;
        }
    }

    @Override // defpackage.s0
    public final Object d(sa3 sa3Var) {
        switch (this.a) {
            case 0:
                et3 et3Var = (et3) sa3Var;
                et3Var.getClass();
                return new dt3(et3Var);
            default:
                wy6 wy6Var = (wy6) sa3Var;
                wy6Var.getClass();
                Integer num = wy6Var.a;
                kgk.a("year", num);
                int iIntValue = num.intValue();
                Integer num2 = wy6Var.b;
                kgk.a("monthNumber", num2);
                return new dgk(iIntValue, num2.intValue());
        }
    }
}
