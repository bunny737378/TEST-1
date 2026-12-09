package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dd2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ dd2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strValueOf;
        int i;
        uc2 uc2Var;
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                String str = if9Var.a;
                Integer numH0 = edg.H0(str);
                if (numH0 != null && (strValueOf = String.valueOf(numH0.intValue())) != null) {
                    str = strValueOf;
                }
                m7aVar.f(new jfb(str, (Integer) null, 2));
                break;
            case 1:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 2:
                uc2 uc2Var2 = (uc2) obj;
                uc2Var2.getClass();
                m7aVar.f(uc2Var2);
                break;
            case 3:
                wv0 wv0Var = (wv0) obj;
                wv0Var.getClass();
                m7aVar.f(new q7a(wv0Var.name()));
                break;
            case 4:
                Integer num = (Integer) obj;
                num.getClass();
                m7aVar.f(new jfb((String) null, num, 1));
                break;
            case 5:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                m7aVar.f(new tx9(str2, null));
                break;
            case 7:
                String str3 = (String) obj;
                str3.getClass();
                m7aVar.f(new owe(6, (Boolean) null, str3));
                break;
            case 8:
                uc2 uc2Var3 = (uc2) obj;
                uc2Var3.getClass();
                m7aVar.f(uc2Var3);
                break;
            case 9:
                uc2 uc2Var4 = (uc2) obj;
                uc2Var4.getClass();
                m7aVar.f(uc2Var4);
                break;
            case 10:
                String str4 = (String) obj;
                str4.getClass();
                m7aVar.f(new qvb(str4));
                break;
            case 11:
                String str5 = (String) obj;
                str5.getClass();
                m7aVar.f(new qvb(str5));
                break;
            case 12:
                uc2 uc2Var5 = (uc2) obj;
                uc2Var5.getClass();
                m7aVar.f(uc2Var5);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                String str6 = (String) obj;
                str6.getClass();
                m7aVar.f(new jfb(str6, (Integer) null, 2));
                break;
            case 14:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 15:
                Integer num2 = (Integer) obj;
                num2.getClass();
                m7aVar.f(new jfb((String) null, num2, 1));
                break;
            case 16:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 17:
                String str7 = (String) obj;
                str7.getClass();
                m7aVar.f(new jfb(str7, (Integer) null, 2));
                break;
            case 18:
                lh lhVar = (lh) obj;
                lhVar.getClass();
                m7aVar.f(lhVar);
                break;
            case 19:
                String str8 = (String) obj;
                str8.getClass();
                m7aVar.f(new qvb(str8));
                break;
            case 20:
                exd exdVar = (exd) obj;
                exdVar.getClass();
                m7aVar.f(exdVar);
                break;
            case 21:
                String str9 = (String) obj;
                str9.getClass();
                m7aVar.f(new jfb(str9, (Integer) null, 2));
                break;
            case 22:
                uc2 uc2Var6 = (uc2) obj;
                uc2Var6.getClass();
                m7aVar.f(uc2Var6);
                break;
            case 23:
                String str10 = (String) obj;
                str10.getClass();
                owe oweVar = new owe(6, (Boolean) null, str10);
                kzf kzfVar = m7aVar.e;
                int iG = bn1.G(kzfVar);
                if (iG < 0) {
                    i = iG - 1;
                    if (i >= 0) {
                        m7aVar.f(oweVar);
                    } else {
                        uc2Var = (uc2) kzfVar.get(i);
                        uc2Var.getClass();
                        if (uc2Var instanceof owe) {
                            m7aVar.f(oweVar);
                        } else {
                            m7aVar.f(oweVar);
                        }
                    }
                } else {
                    uc2 uc2Var7 = (uc2) kzfVar.get(iG);
                    uc2Var7.getClass();
                    if (!(uc2Var7 instanceof owe) || !e77.i(((owe) uc2Var7).a, str10)) {
                        i = iG - 1;
                        if (i >= 0) {
                            m7aVar.f(oweVar);
                        } else {
                            uc2Var = (uc2) kzfVar.get(i);
                            uc2Var.getClass();
                            if ((uc2Var instanceof owe) && e77.i(((owe) uc2Var).a, str10)) {
                                w2 w2Var = tl8.q(kzfVar).c;
                                w2Var.getClass();
                                kx6 kx6Var = new kx6(w2Var, 0, iG);
                                kzfVar.clear();
                                kzfVar.addAll(kx6Var);
                            } else {
                                m7aVar.f(oweVar);
                            }
                        }
                    }
                }
                break;
            case 24:
                Integer num3 = (Integer) obj;
                num3.getClass();
                m7aVar.f(new jfb((String) null, num3, 1));
                break;
            case 25:
                m7aVar.f(gk7.I(((Integer) obj).intValue()));
                break;
            case 26:
                String str11 = (String) obj;
                str11.getClass();
                m7aVar.f(new qvb(str11));
                break;
            case 27:
                String str12 = (String) obj;
                str12.getClass();
                m7aVar.f(new qvb(str12));
                break;
            case 28:
                String str13 = (String) obj;
                str13.getClass();
                m7aVar.f(new qvb(str13));
                break;
            default:
                String str14 = (String) obj;
                str14.getClass();
                m7aVar.f(new qvb(str14));
                break;
        }
        return woiVar;
    }
}
