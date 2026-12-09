package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ue2 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ ue2(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                Integer num = (Integer) obj3;
                num.intValue();
                str.getClass();
                ((gt5) obj5).j(new exd(iIntValue, (Integer) obj4, num, str));
                break;
            case 1:
                e4a e4aVar = (e4a) obj5;
                do2 do2Var = (do2) obj;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                do2Var.getClass();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(do2Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    ((wt5) e4aVar.getValue()).n(do2Var, cf4Var, uu5Var, Integer.valueOf(i & 126));
                }
                break;
            case 2:
                dw6 dw6Var = (dw6) obj5;
                ((Integer) obj2).getClass();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    uu5Var2.b0();
                } else {
                    lt4.l(dw6Var, uu5Var2, 0);
                }
                break;
            case 3:
                hoe hoeVar = (hoe) obj5;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((w04) obj).getClass();
                ((String) obj2).getClass();
                if (!uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 129) != 128)) {
                    uu5Var3.b0();
                } else {
                    xh0 xh0Var = (xh0) hoeVar;
                    uh7.o(xh0Var.G, xh0Var.F, ttf.f(pr9.q, 1.0f), uu5Var3, 3456);
                }
                break;
            case 4:
                st9 st9Var = (st9) obj5;
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                int i2 = (iIntValue5 & 6) == 0 ? ((iIntValue5 & 8) == 0 ? uu5Var4.g(obj) : uu5Var4.i(obj) ? 4 : 2) | iIntValue5 : iIntValue5;
                if ((iIntValue5 & 48) == 0) {
                    i2 |= (iIntValue5 & 64) == 0 ? uu5Var4.g(obj2) : uu5Var4.i(obj2) ? 32 : 16;
                }
                if (!uu5Var4.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    uu5Var4.J(st9Var, uu5Var4.m(), new k3b(obj, obj2), false);
                }
                break;
            case 5:
                cte cteVar = (cte) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= uu5Var5.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    uu5Var5.b0();
                } else {
                    c6e.d(cteVar, null, uu5Var5, 0);
                    c6e.E(cteVar, zBooleanValue, null, uu5Var5, iIntValue6 & 112);
                }
                break;
            case 6:
                String str2 = (String) obj;
                Integer num2 = (Integer) obj2;
                num2.intValue();
                String str3 = (String) obj3;
                String str4 = (String) obj4;
                bjb.z(str2, str3, str4);
                ((wt5) obj5).n(str2, num2, str3, str4);
                break;
            case 7:
                t8g t8gVar = (t8g) obj5;
                ((Integer) obj).getClass();
                sr9 sr9Var = (sr9) obj2;
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                sr9Var.getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= uu5Var6.g(sr9Var) ? 32 : 16;
                }
                if (!uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    uu5Var6.b0();
                } else {
                    ayc.k(uu5Var6, v76.w(d26.f(0.6666667f, sr9Var, false), t8gVar.c, new z3g(8.0f, 8.0f, 8.0f, 8.0f)));
                }
                break;
            default:
                k2k k2kVar = (k2k) obj5;
                cng cngVar = (cng) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int iIntValue9 = ((Integer) obj3).intValue();
                String str5 = (String) obj4;
                cngVar.getClass();
                k2kVar.l(new ctg(cngVar, cngVar == cng.B ? klg.t : klg.q, (String) null, iIntValue8, iIntValue9, str5, 68));
                break;
        }
        return woiVar;
    }
}
