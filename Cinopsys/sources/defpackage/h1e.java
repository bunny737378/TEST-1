package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h1e implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ h1e(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Integer num;
        byte b = this.q;
        int iIntValue = 0;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                return za8Var.b;
            case 1:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                return ka4Var.a;
            case 2:
                za8 za8Var2 = (za8) obj;
                za8Var2.getClass();
                return za8Var2.b;
            case 3:
                ae9 ae9Var = (ae9) obj;
                ae9Var.getClass();
                return lra.p(ae9Var.m ? "show" : "movie", "_", ae9Var.a);
            case 4:
                ((pl2) obj).getClass();
                return woiVar;
            case 5:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(null, 0.0f, 3).a(qr4.b(null, null, 15)), qr4.g(null, 0.0f, 3).a(qr4.j(null, null, 15)));
            case 6:
                ka4 ka4Var2 = (ka4) obj;
                ka4Var2.getClass();
                return ka4Var2.a;
            case 7:
                rvb rvbVar = (rvb) obj;
                rvbVar.getClass();
                return rvbVar.c;
            case 8:
                rvb rvbVar2 = (rvb) obj;
                rvbVar2.getClass();
                return rvbVar2.h;
            case 9:
                String str = (String) obj;
                str.getClass();
                return Long.valueOf(str.length() == 0 ? 0L : 200L);
            case 10:
                mui muiVar = (mui) obj;
                l1i l1iVar = muiVar.e;
                if (l1iVar == null || (num = l1iVar.f) == null) {
                    ixh ixhVar = muiVar.f;
                    Integer num2 = ixhVar != null ? ixhVar.f : null;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            case 11:
                j8e.r((l8e) obj, 3);
                return woiVar;
            case 12:
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(i8e.e, woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                rma rmaVar = (rma) obj;
                long j = rmaVar.a;
                return (9223372034707292159L & j) != 9205357640488583168L ? new g30(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (rmaVar.a & 4294967295L))) : m7e.a;
            case 14:
                g30 g30Var = (g30) obj;
                return new rma((((long) Float.floatToRawIntBits(g30Var.a)) << 32) | (((long) Float.floatToRawIntBits(g30Var.b)) & 4294967295L));
            case 15:
                List list = (List) obj;
                list.getClass();
                return ql2.R0(list, "\n", null, null, null, 62);
            case 16:
                Iterable iterable = (Iterable) obj;
                iterable.getClass();
                return iterable.iterator();
            case 17:
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                return b9eVar.iterator();
            case 18:
                return obj;
            case 19:
                return Boolean.valueOf(obj == null);
            case 20:
                qfe qfeVar = (qfe) obj;
                qfeVar.getClass();
                return bn1.N(qfeVar.c);
            case 21:
                qfe qfeVar2 = (qfe) obj;
                qfeVar2.getClass();
                return Boolean.valueOf(qfeVar2.k);
            case 22:
                dr6 dr6Var = (dr6) obj;
                dr6Var.getClass();
                return dr6Var.a;
            case 23:
                dr6 dr6Var2 = (dr6) obj;
                dr6Var2.getClass();
                return dr6Var2.b;
            case 24:
                ((qfe) obj).getClass();
                return Boolean.valueOf(dtk.m());
            case 25:
                qfe qfeVar3 = (qfe) obj;
                qfeVar3.getClass();
                return Boolean.valueOf(qfeVar3.b);
            case 26:
                mge mgeVar = (mge) obj;
                mgeVar.getClass();
                return Boolean.valueOf(mgeVar.a.s0);
            case 27:
                mge mgeVar2 = (mge) obj;
                mgeVar2.getClass();
                mgeVar2.g.c.b();
                return woiVar;
            case 28:
                qfe qfeVar4 = (qfe) obj;
                qfeVar4.getClass();
                return bn1.N(qfeVar4.c);
            default:
                qfe qfeVar5 = (qfe) obj;
                qfeVar5.getClass();
                return Boolean.valueOf(qfeVar5.h);
        }
    }
}
