package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o08 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fj3 t;
    public final /* synthetic */ hx4 u;

    public /* synthetic */ o08(fj3 fj3Var, hx4 hx4Var, byte b) {
        this.q = b;
        this.t = fj3Var;
        this.u = hx4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        hx4 hx4Var = this.u;
        fj3 fj3Var = this.t;
        switch (b) {
            case 0:
                zwh zwhVar = (zwh) obj;
                zwhVar.getClass();
                String strValueOf = String.valueOf(zwhVar.f.a);
                int i = hx4Var.c;
                int i2 = zwhVar.b;
                String strC = zwhVar.d;
                String str = hx4Var.a;
                String str2 = hx4Var.b;
                Integer num = hx4Var.m;
                String str3 = hx4Var.f;
                String str4 = zwhVar.g;
                Double d = zwhVar.i;
                Integer num2 = hx4Var.n;
                strValueOf.getClass();
                str.getClass();
                str2.getClass();
                if (strC == null) {
                    strC = bjb.C(i2, "Episode ");
                }
                String str5 = strC;
                fj3Var.o(new nj3(r48.v, strValueOf, str5, str2, str3, str4, d, null, null, num, null, null, Integer.valueOf(i), Integer.valueOf(i2), str, num, str2, num2, 3456));
                break;
            default:
                zwh zwhVar2 = (zwh) obj;
                zwhVar2.getClass();
                String strValueOf2 = String.valueOf(zwhVar2.f.a);
                int i3 = hx4Var.c;
                int i4 = zwhVar2.b;
                String strC2 = zwhVar2.d;
                String str6 = hx4Var.a;
                String str7 = hx4Var.b;
                Integer num3 = hx4Var.m;
                String str8 = hx4Var.f;
                String str9 = zwhVar2.g;
                Double d2 = zwhVar2.i;
                Integer num4 = hx4Var.n;
                strValueOf2.getClass();
                str6.getClass();
                str7.getClass();
                if (strC2 == null) {
                    strC2 = bjb.C(i4, "Episode ");
                }
                String str10 = strC2;
                fj3Var.o(new nj3(r48.v, strValueOf2, str10, str7, str8, str9, d2, null, null, num3, null, null, Integer.valueOf(i3), Integer.valueOf(i4), str6, num3, str7, num4, 3456));
                break;
        }
        return woiVar;
    }
}
