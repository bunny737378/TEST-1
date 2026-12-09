package defpackage;

import android.icu.text.CompactDecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k0g implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ k0g(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        switch (this.q) {
            case 0:
                z0g z0gVar = (z0g) obj;
                z0gVar.getClass();
                return z0g.a(z0gVar, true, false, null, false, null, 46);
            case 1:
                z0g z0gVar2 = (z0g) obj;
                z0gVar2.getClass();
                return z0g.a(z0gVar2, false, false, null, false, null, 47);
            case 2:
                z0g z0gVar3 = (z0g) obj;
                z0gVar3.getClass();
                return z0g.a(z0gVar3, true, false, dvf.t, false, null, 34);
            case 3:
                ((l8e) obj).getClass();
                return woi.a;
            case 4:
                ((l8e) obj).getClass();
                return woi.a;
            case 5:
                ((l8e) obj).getClass();
                return woi.a;
            case 6:
                j3g j3gVar = (j3g) obj;
                j3gVar.getClass();
                return Boolean.valueOf(j3gVar.a.a);
            case 7:
                j3g j3gVar2 = (j3g) obj;
                j3gVar2.getClass();
                return Boolean.valueOf(j3gVar2.a.b);
            case 8:
                j3g j3gVar3 = (j3g) obj;
                j3gVar3.getClass();
                return Boolean.valueOf(j3gVar3.a.c);
            case 9:
                j3g j3gVar4 = (j3g) obj;
                j3gVar4.getClass();
                return Boolean.valueOf(j3gVar4.a.d);
            case 10:
                j3g j3gVar5 = (j3g) obj;
                j3gVar5.getClass();
                return Boolean.valueOf(j3gVar5.a.e);
            case 11:
                ((l8e) obj).getClass();
                return woi.a;
            case 12:
                ((l8e) obj).getClass();
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((l8e) obj).getClass();
                return woi.a;
            case 14:
                ((l8e) obj).getClass();
                return woi.a;
            case 15:
                ((l8e) obj).getClass();
                return woi.a;
            case 16:
                long jLongValue = ((Long) obj).longValue();
                hu huVar = hu.a;
                CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(hu.b, CompactDecimalFormat.CompactStyle.SHORT);
                compactDecimalFormat.setMaximumSignificantDigits(4);
                compactDecimalFormat.setRoundingMode(1);
                String str = compactDecimalFormat.format(jLongValue);
                str.getClass();
                return str;
            case 17:
                long jLongValue2 = ((Long) obj).longValue();
                hu huVar2 = hu.a;
                String str2 = CompactDecimalFormat.getInstance(hu.b, CompactDecimalFormat.CompactStyle.SHORT).format(jLongValue2);
                str2.getClass();
                return str2;
            case 18:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                hd7[] hd7VarArr = j8e.a;
                k8e k8eVar = i8e.q;
                woi woiVar = woi.a;
                l8eVar.b(k8eVar, woiVar);
                return woiVar;
            case 19:
                e9g e9gVar = (e9g) obj;
                e9gVar.getClass();
                return e9gVar.a();
            case 20:
                sa2 sa2Var = (sa2) obj;
                sa2Var.getClass();
                return sa2Var.a.a();
            case 21:
                ((l8e) obj).getClass();
                return woi.a;
            case 22:
                ((l8e) obj).getClass();
                return woi.a;
            case 23:
                lgb lgbVar = (lgb) obj;
                lgbVar.getClass();
                return Integer.valueOf(lgbVar.a);
            case 24:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 25:
                ((l8e) obj).getClass();
                return woi.a;
            case 26:
                ((l8e) obj).getClass();
                return woi.a;
            case 27:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.o(l8eVar2, 0);
                return woi.a;
            case 28:
                ((l8e) obj).getClass();
                return woi.a;
            default:
                e9g e9gVar2 = (e9g) obj;
                e9gVar2.getClass();
                return e9gVar2.a();
        }
    }
}
