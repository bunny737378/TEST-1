package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mh implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ mh(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 4;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                return za8Var.b;
            case 1:
                pz7 pz7Var = (pz7) obj;
                pz7Var.getClass();
                return wj7.H(pz7Var);
            case 2:
                mi miVar = (mi) obj;
                miVar.getClass();
                return miVar.a;
            case 3:
                qfe qfeVar = (qfe) obj;
                qfeVar.getClass();
                return Boolean.valueOf(qfeVar.j);
            case 4:
                qfe qfeVar2 = (qfe) obj;
                qfeVar2.getClass();
                return bn1.N(qfeVar2.c);
            case 5:
                qfe qfeVar3 = (qfe) obj;
                qfeVar3.getClass();
                return bn1.N(qfeVar3.c);
            case 6:
                qfe qfeVar4 = (qfe) obj;
                qfeVar4.getClass();
                return Boolean.valueOf(qfeVar4.g);
            case 7:
                qfe qfeVar5 = (qfe) obj;
                qfeVar5.getClass();
                return bn1.N(qfeVar5.c);
            case 8:
                qfe qfeVar6 = (qfe) obj;
                qfeVar6.getClass();
                return Boolean.valueOf(qfeVar6.h);
            case 9:
                qfe qfeVar7 = (qfe) obj;
                qfeVar7.getClass();
                return bn1.N(qfeVar7.c);
            case 10:
                qfe qfeVar8 = (qfe) obj;
                qfeVar8.getClass();
                return Boolean.valueOf(qfeVar8.i);
            case 11:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 12:
                return Boolean.TRUE;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Boolean.valueOf(bki.J((d8e) obj));
            case 14:
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(i8e.z, woiVar);
                return woiVar;
            case 15:
            case 17:
            case 19:
                ((Long) obj).getClass();
                return woiVar;
            case 16:
                hd7[] hd7VarArr2 = j8e.a;
                ((l8e) obj).b(i8e.y, woiVar);
                return woiVar;
            case 18:
            case 22:
                return woiVar;
            case 20:
                kz kzVar = (kz) obj;
                kzVar.getHandler().post(new cf(kzVar.J, b2));
                return woiVar;
            case 21:
                return woiVar;
            case 23:
                return woiVar;
            case 24:
                ish ishVar = (ish) obj;
                ishVar.getClass();
                return ((ishVar instanceof csh) || (ishVar instanceof dsh)) ? r1d.a(csh.class) : r1d.a(ishVar.getClass());
            case 25:
                ((l8e) obj).getClass();
                return woiVar;
            case 26:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(250, 0, null, 6), 0.0f, 2).a(qr4.h(ayc.o0(250, 0, null, 6), 0.97f, 4)), qr4.g(ayc.o0(125, 0, null, 6), 0.0f, 2).a(qr4.i(ayc.o0(125, 0, null, 6), 0.97f, 4)));
            case 27:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 28:
                y7b y7bVar = (y7b) obj;
                y7bVar.getClass();
                int i = d30.a[y7bVar.ordinal()];
                if (i == 1) {
                    return "ease_in";
                }
                if (i == 2) {
                    return "ease_out";
                }
                if (i == 3) {
                    return "ease_in_out";
                }
                if (i == 4) {
                    return "linear";
                }
                qp3.c();
                return null;
            default:
                ((hod) obj).getClass();
                return woiVar;
        }
    }
}
