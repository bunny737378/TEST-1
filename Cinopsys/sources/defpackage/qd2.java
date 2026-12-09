package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ qd2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strValueOf;
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                m7aVar.f(new tx9(str, null));
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                m7aVar.f(new owe(6, (Boolean) null, str2));
                break;
            case 2:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                m7aVar.f(uc2Var);
                break;
            case 3:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                String str3 = if9Var.a;
                Integer numH0 = edg.H0(str3);
                if (numH0 != null && (strValueOf = String.valueOf(numH0.intValue())) != null) {
                    str3 = strValueOf;
                }
                m7aVar.f(new jfb(str3, (Integer) null, 2));
                break;
            case 4:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 5:
                Integer num = (Integer) obj;
                num.getClass();
                m7aVar.f(new jfb((String) null, num, 1));
                break;
            case 6:
                Integer num2 = (Integer) obj;
                num2.getClass();
                m7aVar.f(new jfb((String) null, num2, 1));
                break;
            case 7:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 8:
                uc2 uc2Var2 = (uc2) obj;
                uc2Var2.getClass();
                m7aVar.f(uc2Var2);
                break;
            case 9:
                Integer num3 = (Integer) obj;
                num3.getClass();
                m7aVar.f(new jfb((String) null, num3, 1));
                break;
            case 10:
                String str4 = (String) obj;
                str4.getClass();
                m7aVar.f(new sz7(str4, (String) null, (String) null, 6));
                break;
            case 11:
                String str5 = (String) obj;
                str5.getClass();
                m7aVar.f(new qvb(str5));
                break;
            case 12:
                String str6 = (String) obj;
                str6.getClass();
                m7aVar.f(new tx9(str6, null));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                String str7 = (String) obj;
                str7.getClass();
                m7aVar.f(new owe(6, (Boolean) null, str7));
                break;
            case 14:
                String str8 = (String) obj;
                str8.getClass();
                m7aVar.f(new qvb(str8));
                break;
            case 15:
                String str9 = (String) obj;
                str9.getClass();
                m7aVar.f(new c0g(str9, i0g.v));
                break;
            case 16:
                vrc vrcVar = (vrc) obj;
                vrcVar.getClass();
                m7aVar.f(new vrc(vrcVar.a, vrcVar.b, vrcVar.c));
                break;
            case 17:
                w55 w55Var = (w55) obj;
                w55Var.getClass();
                m7aVar.f(new w55(w55Var.a));
                break;
            case 18:
                f44 f44Var = (f44) obj;
                f44Var.getClass();
                m7aVar.f(new f44(f44Var.a, f44Var.b, f44Var.c));
                break;
            case 19:
                uc2 uc2Var3 = (uc2) obj;
                uc2Var3.getClass();
                m7aVar.f(uc2Var3);
                break;
            case 20:
                String str10 = (String) obj;
                str10.getClass();
                m7aVar.f(new qvb(str10));
                break;
            case 21:
                String str11 = (String) obj;
                str11.getClass();
                m7aVar.f(new c0g(str11, i0g.t));
                break;
            default:
                String str12 = (String) obj;
                str12.getClass();
                m7aVar.f(new c0g(str12, i0g.u));
                break;
        }
        return woiVar;
    }
}
