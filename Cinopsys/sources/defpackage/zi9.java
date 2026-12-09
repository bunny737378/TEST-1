package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zi9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ zi9(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    @Override // defpackage.et5
    public final Object b() throws Throwable {
        dp9 dp9Var;
        String str;
        Integer numP;
        Integer num;
        String strA;
        String str2;
        byte b = this.q;
        s4c s4cVar = s4c.q;
        byte b2 = 4;
        boolean z = true;
        byte b3 = 0;
        ?? r6 = 0;
        woi woiVar = woi.a;
        Object obj = this.v;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                xg7.D0((ne6) obj3, (a6a) obj2, (li9) obj);
                return woiVar;
            case 1:
                hn9 hn9Var = (hn9) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                p6b p6bVarF = hn9Var.f(str3);
                mb5 mb5Var = hn9Var.b;
                if (hn9Var.b(p6bVarF)) {
                    try {
                        dp9Var = (dp9) hn9.e.b(dp9.Companion.serializer(), hn9Var.e(p6bVarF));
                    } catch (IllegalArgumentException unused) {
                        dp9Var = null;
                    }
                    break;
                } else {
                    dp9Var = null;
                }
                r6 = dp9Var != null ? dp9Var.b : 0;
                if (r6 == 0 || r6.equals(str4)) {
                    mb5Var.l(hn9Var.f(str3));
                    mb5Var.l(hn9Var.c(str3));
                }
                return woiVar;
            case 2:
                hn9 hn9Var2 = (hn9) obj3;
                String str5 = (String) obj2;
                tn9 tn9Var = (tn9) obj;
                if (hn9Var2.b(hn9Var2.f(str5))) {
                    hn9Var2.h(hn9Var2.c(str5), hn9.e.c(tn9.Companion.serializer(), tn9Var));
                }
                return woiVar;
            case 3:
                ((gt5) obj3).j((sja) obj2);
                ((e4a) obj).setValue(Boolean.FALSE);
                return woiVar;
            case 4:
                nu5 nu5Var = (nu5) obj3;
                cvf cvfVar = (cvf) obj2;
                kra kraVar = (kra) obj;
                if (nu5Var != null) {
                    cvfVar.a(cvfVar.c(nu5Var) - cvfVar.t);
                }
                List listY = sy1.y(cvfVar, null, cvfVar.t, null);
                t03 t03Var = (t03) ql2.T0(listY);
                Integer num2 = t03Var != null ? t03Var.c : null;
                List listD = kraVar.D(num2);
                if (num2 != null && !listD.isEmpty()) {
                    t03 t03Var2 = (t03) ql2.K0(listD);
                    List listG0 = ql2.G0(listD, 1);
                    int i = t03Var2.a;
                    zn7 zn7Var = t03Var2.b;
                    t03Var2.getClass();
                    listD = ql2.f1(bn1.N(new t03(i, zn7Var, num2)), listG0);
                }
                return new r03(ql2.f1(listY, listD), kraVar.S());
            case 5:
                gt5 gt5Var = (gt5) obj3;
                String str6 = (String) obj2;
                sui suiVar = ((fta) obj).j;
                gt5Var.j(new tt7(str6, suiVar != null ? suiVar.b : null));
                return woiVar;
            case 6:
                ((eu0) obj3).e(false);
                ((e4a) obj).setValue(Boolean.TRUE);
                ((qza) obj2).q();
                return woiVar;
            case 7:
                StringBuilder sb = new StringBuilder("Attempting to assign conflicting values '");
                sb.append(obj3);
                sb.append("' and '");
                sb.append(obj2);
                sb.append("' to field '");
                return tb2.p(sb, ((j5a) ((vjk) obj).q).c, '\'');
            case 8:
                ((l76) obj3).a(0);
                ((gt5) obj2).j((gc5) obj);
                return woiVar;
            case 9:
                ((e4a) obj).setValue(Boolean.FALSE);
                ((gt5) obj3).j((qhb) obj2);
                return woiVar;
            case 10:
                Context context = (Context) obj3;
                snc sncVar = (snc) obj2;
                teb tebVar = (teb) obj;
                bgd bgdVar = bgd.B;
                String str7 = sncVar.c;
                if (tebVar != null) {
                    String strM = dbb.M(tebVar);
                    numP = dbb.P(tebVar);
                    str = strM;
                } else {
                    str = null;
                    numP = null;
                }
                bgdVar.S(context, str7, str, numP, sncVar.q);
                return woiVar;
            case 11:
                Integer num3 = (Integer) obj3;
                Integer num4 = (Integer) obj2;
                l8a l8aVar = (l8a) obj;
                if (num3 != null && num4 != null) {
                    int iIntValue = num3.intValue();
                    int iIntValue2 = num4.intValue();
                    wib wibVar = ((c8a) l8aVar.h.getValue()).f;
                    if (wibVar != null && (num = wibVar.e) != null) {
                        int iIntValue3 = num.intValue();
                        if (iIntValue >= 1 && iIntValue2 >= 1) {
                            l8aVar.u(iIntValue3, bn1.N(new dyg(iIntValue, iIntValue2, null, null)));
                        }
                    }
                }
                return woiVar;
            case 12:
                ut5 ut5Var = (ut5) obj3;
                wag wagVar = (wag) obj2;
                ujc ujcVar = (ujc) obj;
                if (ut5Var != null) {
                    ut5Var.p(wagVar, ujcVar);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ut5 ut5Var2 = (ut5) obj3;
                e4a e4aVar = (e4a) obj2;
                String str8 = (String) obj;
                nui nuiVar = ((pxa) e4aVar.getValue()).o;
                if (nuiVar != null) {
                    String str9 = bne.a;
                    wv0 wv0Var = ((pxa) e4aVar.getValue()).u0;
                    String str10 = nuiVar.b;
                    if (str10 != null) {
                        str8 = str10;
                    }
                    String str11 = nuiVar.a;
                    if (str11 == null && (str11 = nuiVar.d) == null) {
                        str11 = "me";
                    }
                    strA = bne.a(wv0Var, str8, str11);
                } else {
                    strA = null;
                }
                ut5Var2.p(null, strA);
                return woiVar;
            case 14:
                fua fuaVar = (fua) obj3;
                Context context2 = (Context) obj2;
                e4a e4aVar2 = (e4a) obj;
                sui suiVar2 = ((fta) e4aVar2.getValue()).j;
                if (suiVar2 == null || (str2 = suiVar2.b) == null) {
                    str2 = fuaVar.n;
                }
                wv0 wv0Var2 = ((fta) e4aVar2.getValue()).P;
                String str12 = fuaVar.n;
                context2.getClass();
                wv0Var2.getClass();
                str2.getClass();
                str12.getClass();
                String strA2 = bne.a(wv0Var2, str2, str12);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strA2);
                context2.startActivity(Intent.createChooser(intent, null));
                return woiVar;
            case 15:
                ut5 ut5Var3 = (ut5) obj3;
                String str13 = ((fua) obj2).n;
                sui suiVar3 = ((fta) ((e4a) obj).getValue()).j;
                ut5Var3.p(str13, suiVar3 != null ? suiVar3.b : null);
                return woiVar;
            case 16:
                ((gt5) obj3).j((kv1) obj2);
                ((et5) obj).b();
                return woiVar;
            case 17:
                ((l76) obj3).a(0);
                ((gt5) obj2).j((ev1) obj);
                return woiVar;
            case 18:
                yec yecVar = (yec) obj;
                th9 th9Var = (th9) ql2.N0(((c4b) ((qx3) obj2).e.u).h(), (List) obj3);
                if (th9Var != null) {
                    yecVar.B(new f0c(th9Var));
                }
                return woiVar;
            case 19:
                ml7 ml7Var = (ml7) obj2;
                do7 do7Var = (do7) obj;
                if (((s4c) obj3) != s4cVar) {
                    if ((ml7Var != null ? ((c4b) ml7Var.c.b).h() : 0) <= 0) {
                        if ((ml7Var != null ? ((c4b) ml7Var.c.c).h() : 0) <= 50) {
                            z = false;
                        }
                    }
                } else if ((do7Var != null ? ((c4b) do7Var.d.b).h() : 0) <= 0) {
                    if ((do7Var != null ? ((c4b) do7Var.d.c).h() : 0) <= 50) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 20:
                ((gt5) obj3).j(((kt7) obj2).a);
                ((w48) obj).b.setValue(null);
                return woiVar;
            case 21:
                ((gt5) obj3).j(((iwf) obj2).a);
                ((w48) obj).e.setValue(null);
                return woiVar;
            case 22:
                ((gt5) obj3).j(((i38) obj2).a);
                ((w48) obj).c.setValue(null);
                return woiVar;
            case 23:
                return Integer.valueOf(((ncc.c((lcc) ((e4a) obj).getValue()) != s4cVar ? ((c4b) ((ml7) obj3).c.b).h() : ((c4b) ((do7) obj2).d.b).h()) / 3) * 3);
            case 24:
                gt5 gt5Var2 = (gt5) obj3;
                q7b.G(gt5Var2, th9.q, (t3c) obj2, ((a1a) obj) == a1a.q ? new t9c(gt5Var2, (byte) 13) : null);
                return woiVar;
            case 25:
                vkc vkcVar = (vkc) obj3;
                String str14 = (String) obj2;
                xzc xzcVar = (xzc) obj;
                vkcVar.u.n(new qxb(vkcVar, xzcVar, str14, b2), new hkc(vkcVar, xzcVar, b3), str14);
                return woiVar;
            case 26:
                ((vic) obj3).b((wag) obj2, (pl3) obj);
                return woiVar;
            case 27:
                et5 et5Var = (et5) obj2;
                e4a e4aVar3 = (e4a) obj;
                if (((rnc) obj3).b) {
                    e4aVar3.setValue(Boolean.TRUE);
                } else {
                    et5Var.b();
                }
                return woiVar;
            case 28:
                qmc qmcVar = (qmc) obj2;
                et5 et5Var2 = (et5) obj;
                if (((snc) obj3).E()) {
                    et5 et5Var3 = qmcVar.p;
                    if (et5Var3 != null) {
                        et5Var3.b();
                    }
                } else {
                    et5Var2.b();
                }
                return woiVar;
            default:
                jld jldVar = (jld) obj3;
                ((e4a) obj2).setValue(Boolean.FALSE);
                c4c c4cVar = new c4c((et5) obj, b2);
                jldVar.getClass();
                i53.A(e9e.r(jldVar), null, null, new lbc((byte) 17, (ja3) r6, (Object) jldVar, (Object) c4cVar), 3);
                return woiVar;
        }
    }
}
