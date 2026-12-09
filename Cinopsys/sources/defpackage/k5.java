package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k5 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ k5(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
                return woiVar;
            case 2:
                zsi zsiVar = (zsi) obj;
                zsiVar.getClass();
                return zsiVar.a;
            case 3:
                return x7g.d(((Integer) obj).intValue());
            case 4:
                is4 is4Var = (is4) obj;
                is4Var.getClass();
                return is4Var.c;
            case 5:
                is4 is4Var2 = (is4) obj;
                is4Var2.getClass();
                return is4Var2.b;
            case 6:
                return ((bte) obj).b;
            case 7:
                return ((bte) obj).c;
            case 8:
                qb1 qb1Var = (qb1) obj;
                qb1Var.getClass();
                return Boolean.valueOf(qb1Var.a.q.size() == 1);
            case 9:
                qb1 qb1Var2 = (qb1) obj;
                qb1Var2.getClass();
                return Integer.valueOf(-qb1Var2.b);
            case 10:
                qb1 qb1Var3 = (qb1) obj;
                qb1Var3.getClass();
                return Integer.valueOf(qb1Var3.a.u);
            case 11:
                qb1 qb1Var4 = (qb1) obj;
                qb1Var4.getClass();
                s6 s6Var = qb1Var4.a;
                if (s6Var.q.size() == 1) {
                    return 2;
                }
                return qb1Var4.b >= s6Var.q.size() ? 1 : 0;
            case 12:
                qb1 qb1Var5 = (qb1) obj;
                qb1Var5.getClass();
                s6 s6Var2 = qb1Var5.a;
                if (s6Var2.q.size() == 1 || qb1Var5.b >= s6Var2.q.size()) {
                    return Double.valueOf(0.0d);
                }
                Integer num = qb1Var5.d;
                double d = -(num != null ? num.intValue() : 0);
                Integer num2 = qb1Var5.e;
                return Double.valueOf(d / ((double) (num2 != null ? num2.intValue() : 1)));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qb1 qb1Var6 = (qb1) obj;
                qb1Var6.getClass();
                return Integer.valueOf(qb1Var6.a.u);
            case 14:
                qb1 qb1Var7 = (qb1) obj;
                qb1Var7.getClass();
                return Boolean.valueOf(qb1Var7.c == z8h.u);
            case 15:
                qb1 qb1Var8 = (qb1) obj;
                qb1Var8.getClass();
                return Integer.valueOf(qb1Var8.a.u);
            case 16:
                ((l8e) obj).getClass();
                return woiVar;
            case 17:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.g(1);
                return woiVar;
            case 18:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
            case 19:
                qb1 qb1Var9 = (qb1) obj;
                qb1Var9.getClass();
                return qb1Var9.a.name();
            case 20:
                qb1 qb1Var10 = (qb1) obj;
                qb1Var10.getClass();
                return qb1Var10.a.name();
            case 21:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.d(l8eVar2);
                return woiVar;
            case 22:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 23:
                ((l8e) obj).getClass();
                return woiVar;
            case 24:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 25:
                return ((uc) obj).q;
            case 26:
                return ((uc) obj).q;
            case 27:
                l8e l8eVar3 = (l8e) obj;
                l8eVar3.getClass();
                j8e.d(l8eVar3);
                return woiVar;
            case 28:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                String lowerCase = za8Var.e.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            default:
                za8 za8Var2 = (za8) obj;
                za8Var2.getClass();
                return za8Var2.n;
        }
    }
}
