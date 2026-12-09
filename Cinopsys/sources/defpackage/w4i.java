package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w4i implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ w4i(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String str;
        String strA;
        String str2;
        String strA2;
        byte b = this.q;
        mp4 mp4Var = mp4.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                yk2 yk2Var = (yk2) obj;
                yk2Var.getClass();
                hai haiVar = yk2Var.c;
                haiVar.getClass();
                yyh yyhVar = haiVar.c;
                String strValueOf = String.valueOf(yyhVar.a);
                String str3 = haiVar.a;
                Integer num = haiVar.b;
                bzh bzhVar = haiVar.u;
                if (bzhVar != null) {
                    String strB = bzhVar.b();
                    strA = bzhVar.a();
                    str = strB;
                } else {
                    str = null;
                    strA = null;
                }
                String str4 = haiVar.e;
                Integer num2 = haiVar.f;
                Double d = haiVar.k;
                Integer num3 = yyhVar.d;
                String str5 = yyhVar.c;
                Integer num4 = haiVar.x;
                String str6 = haiVar.w;
                List list = haiVar.r;
                return new rvb(strValueOf, str3, num, str, strA, str4, num2, d, num3, str5, num4, true, false, false, str6, list == null ? mp4Var : list, 12288);
            case 1:
                sk2 sk2Var = (sk2) obj;
                sk2Var.getClass();
                l1i l1iVar = sk2Var.c;
                l1iVar.getClass();
                yyh yyhVar2 = l1iVar.c;
                String strValueOf2 = String.valueOf(yyhVar2.a);
                String str7 = l1iVar.a;
                Integer num5 = l1iVar.b;
                bzh bzhVar2 = l1iVar.u;
                if (bzhVar2 != null) {
                    String strB2 = bzhVar2.b();
                    strA2 = bzhVar2.a();
                    str2 = strB2;
                } else {
                    str2 = null;
                    strA2 = null;
                }
                String str8 = l1iVar.e;
                Integer num6 = l1iVar.f;
                Double d2 = l1iVar.k;
                Integer num7 = yyhVar2.d;
                String str9 = yyhVar2.c;
                String str10 = l1iVar.w;
                List list2 = l1iVar.r;
                return new rvb(strValueOf2, str7, num5, str2, strA2, str8, num6, d2, num7, str9, null, false, false, false, str10, list2 == null ? mp4Var : list2, 13312);
            case 2:
                return String.valueOf(((qsc) obj).d.c.a);
            case 3:
                return woiVar;
            case 4:
                return String.valueOf(((p7j) obj).f.c.a);
            case 5:
                return String.valueOf(((wsc) obj).d.c.a);
            case 6:
                return String.valueOf(((b8j) obj).f.c.a);
            case 7:
                kad kadVar = (kad) obj;
                kadVar.e(cg5.h(kadVar, 1, "page", false, 100), "limit", false);
                kadVar.e("full,images", "extended", false);
                Boolean bool = Boolean.TRUE;
                kadVar.e(bool, "ignore_collected", false);
                kadVar.e(bool, "ignore_watchlisted", false);
                kadVar.e(bool, "ignore_watched", false);
                return woiVar;
            case 8:
                kad kadVar2 = (kad) obj;
                kadVar2.e(cg5.h(kadVar2, 1, "page", false, 100), "limit", false);
                kadVar2.e("full,images", "extended", false);
                Boolean bool2 = Boolean.TRUE;
                kadVar2.e(bool2, "ignore_collected", false);
                kadVar2.e(bool2, "ignore_watchlisted", false);
                kadVar2.e(bool2, "ignore_watched", false);
                return woiVar;
            case 9:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.c("Cache-Control", "no-cache");
                kadVar3.e("full,vip", "extended", false);
                return woiVar;
            case 10:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.c("Cache-Control", "no-cache");
                kadVar4.e("full,vip", "extended", false);
                return woiVar;
            case 11:
                return bjb.C(((Integer) obj).intValue(), "season/");
            case 12:
                pab pabVar = (pab) obj;
                pabVar.getClass();
                int i = tgi.a[pabVar.ordinal()];
                if (i == 1) {
                    return "fade";
                }
                if (i == 2) {
                    return "fade_and_scale";
                }
                if (i == 3) {
                    return "scale";
                }
                if (i == 4) {
                    return "slide";
                }
                qp3.c();
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                di0 di0Var = (di0) obj;
                di0Var.getClass();
                return di0Var.b.e;
            case 14:
                di0 di0Var2 = (di0) obj;
                di0Var2.getClass();
                return di0Var2.b.d;
            case 15:
                kd7 kd7Var = (kd7) obj;
                kd7Var.getClass();
                ld7 ld7Var = kd7Var.a;
                eki ekiVar = kd7Var.b;
                if (ld7Var == null) {
                    return "*";
                }
                eki ekiVar2 = ekiVar != null ? ekiVar : null;
                String strA3 = ekiVar2 != null ? ekiVar2.a(true) : String.valueOf(ekiVar);
                int iOrdinal = ld7Var.ordinal();
                if (iOrdinal == 0) {
                    return strA3;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strA3);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strA3);
                }
                qp3.c();
                return null;
            case 16:
                ((l8e) obj).getClass();
                return woiVar;
            case 17:
                p1f p1fVar = (p1f) obj;
                p1fVar.getClass();
                String str11 = p1fVar.n;
                return str11 == null ? p1fVar.c : str11;
            case 18:
                rag ragVar = (rag) obj;
                ragVar.getClass();
                String lowerCase = ragVar.q.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case 19:
                n00 n00Var = (n00) obj;
                n00Var.getClass();
                int i2 = ((Number) n00Var.d()).intValue() > ((Number) n00Var.b()).intValue() ? 1 : -1;
                sh3 sh3Var = et9.a;
                return n00Var.a(rn3.e0(qr4.n(ayc.o0(200, 0, sh3Var, 2), new r0f(i2, (byte) 12)).a(qr4.f(ayc.o0(200, 0, sh3Var, 2), 0.0f, 2)), qr4.q(ayc.o0(120, 0, sh3Var, 2), new r0f(i2, (byte) 13)).a(qr4.g(ayc.o0(120, 0, sh3Var, 2), 0.0f, 2))), rn3.l(2));
            case 20:
                qti qtiVar = (qti) obj;
                qtiVar.getClass();
                return Long.valueOf(qtiVar.a);
            case 21:
                mt3 mt3Var = (mt3) obj;
                mt3Var.getClass();
                sy1.B(mt3Var, ':');
                mt3.r(mt3Var);
                return woiVar;
            case 22:
                mt3 mt3Var2 = (mt3) obj;
                mt3Var2.getClass();
                mt3.r(mt3Var2);
                return woiVar;
            case 23:
                mt3 mt3Var3 = (mt3) obj;
                mt3Var3.getClass();
                mt3Var3.a("z");
                return woiVar;
            case 24:
                mt3 mt3Var4 = (mt3) obj;
                mt3Var4.getClass();
                sy1.Z(mt3Var4, "Z", new w4i((byte) 27));
                return woiVar;
            case 25:
                mt3 mt3Var5 = (mt3) obj;
                mt3Var5.getClass();
                mt3Var5.a("z");
                return woiVar;
            case 26:
                mt3 mt3Var6 = (mt3) obj;
                mt3Var6.getClass();
                sy1.Z(mt3Var6, "Z", new w4i((byte) 28));
                return woiVar;
            case 27:
                mt3 mt3Var7 = (mt3) obj;
                mt3Var7.getClass();
                mt3.p(mt3Var7);
                sy1.B(mt3Var7, ':');
                mt3.o(mt3Var7);
                sy1.Z(mt3Var7, "", new w4i((byte) 21));
                return woiVar;
            case 28:
                mt3 mt3Var8 = (mt3) obj;
                mt3Var8.getClass();
                mt3.p(mt3Var8);
                sy1.Z(mt3Var8, "", new w4i((byte) 29));
                return woiVar;
            default:
                mt3 mt3Var9 = (mt3) obj;
                mt3Var9.getClass();
                mt3.o(mt3Var9);
                sy1.Z(mt3Var9, "", new w4i((byte) 22));
                return woiVar;
        }
    }

    public /* synthetic */ w4i(Object obj, byte b) {
        this.q = b;
    }
}
