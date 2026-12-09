package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class es5 implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public es5(eg egVar, a6a a6aVar, gt5 gt5Var, wt5 wt5Var, gt5 gt5Var2) {
        this.v = egVar;
        this.u = a6aVar;
        this.w = gt5Var;
        this.t = wt5Var;
        this.x = gt5Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        String strValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        yyh yyhVar;
        yyh yyhVar2;
        String strValueOf2;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.t;
        Object obj2 = this.x;
        Integer num = null;
        strConcat = null;
        String strConcat = null;
        num = null;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                eg egVar = (eg) obj4;
                gg ggVar = egVar.c;
                String str2 = egVar.d;
                int iOrdinal = ggVar.ordinal();
                if (iOrdinal == 0) {
                    rh9.a((a6a) obj5, egVar.d, wh9.t, egVar.f, false, egVar.g, egVar.h, egVar.i, null, null, null, null, null, null, null, null, egVar.e, null, null, false, 491400);
                    ((gt5) obj3).j(str2);
                    return woiVar;
                }
                if (iOrdinal == 1) {
                    rh9.a((a6a) obj5, egVar.d, wh9.u, egVar.f, false, egVar.g, egVar.h, egVar.i, null, null, null, null, null, null, null, null, egVar.e, null, null, false, 491400);
                    ((gt5) obj2).j(str2);
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                Integer num2 = egVar.j;
                Integer num3 = egVar.k;
                if (num2 == null || num3 == null) {
                    return woiVar;
                }
                ((wt5) obj).n(str2, num2, num3, egVar.e);
                return woiVar;
            case 1:
                mui muiVar = (mui) obj4;
                boolean zG = muiVar.g();
                ixh ixhVar = muiVar.f;
                hai haiVar = muiVar.g;
                if (zG) {
                    Integer numE = muiVar.e();
                    if (numE != null && (strValueOf2 = String.valueOf(numE.intValue())) != null) {
                        ut5 ut5Var = (ut5) obj3;
                        a6a a6aVar = (a6a) obj5;
                        l1i l1iVar = muiVar.e;
                        if (l1iVar != null) {
                            wh9 wh9Var = wh9.t;
                            String str3 = l1iVar.a;
                            Integer num4 = l1iVar.b;
                            String strC = muiVar.c();
                            String strB = muiVar.b();
                            yyh yyhVar3 = l1iVar.c;
                            rh9.a(a6aVar, strValueOf2, wh9Var, str3, false, num4, strC, strB, null, null, null, null, null, null, null, null, yyhVar3.d, yyhVar3.c, null, false, 425864);
                        }
                        ut5Var.p(strValueOf2, null);
                    }
                } else if (muiVar.f()) {
                    String strValueOf3 = (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a);
                    if (ixhVar != null) {
                        numValueOf = Integer.valueOf(ixhVar.a);
                        numValueOf2 = Integer.valueOf(ixhVar.b);
                    } else {
                        numValueOf = null;
                        numValueOf2 = null;
                    }
                    if (haiVar != null && (yyhVar = haiVar.c) != null) {
                        num = yyhVar.d;
                    }
                    if (strValueOf3 != null && numValueOf != null && numValueOf2 != null) {
                        ((wt5) obj).n(strValueOf3, numValueOf, numValueOf2, num);
                    }
                } else {
                    Integer numE2 = muiVar.e();
                    if (numE2 != null && (strValueOf = String.valueOf(numE2.intValue())) != null) {
                        ut5 ut5Var2 = (ut5) obj2;
                        a6a a6aVar2 = (a6a) obj5;
                        if (haiVar != null) {
                            wh9 wh9Var2 = wh9.u;
                            String str4 = haiVar.a;
                            Integer num5 = haiVar.b;
                            String strC2 = muiVar.c();
                            String strD = muiVar.d();
                            yyh yyhVar4 = haiVar.c;
                            rh9.a(a6aVar2, strValueOf, wh9Var2, str4, false, num5, strC2, strD, null, null, null, null, null, null, null, null, yyhVar4.d, yyhVar4.c, null, false, 425864);
                        }
                        ut5Var2.p(strValueOf, null);
                    }
                }
                return woiVar;
            default:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj4).a(), "", null, null, null, 62));
                sb.append(' ');
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append((blc) obj5);
                sb2.append(' ');
                hqb hqbVar = (hqb) obj3;
                if (hqbVar != null && (str = hqbVar.q) != null) {
                    strConcat = " - offering: ".concat(str);
                }
                sb2.append(strConcat);
                sb2.append(" oldProductId: ");
                sb2.append((String) obj2);
                sb2.append(" replacementMode ");
                sb2.append((rag) obj);
                return tb2.r(new Object[]{sb2.toString()}, 1, "Product change started: %s", sb);
        }
    }

    public es5(qe8 qe8Var, blc blcVar, hqb hqbVar, String str, rag ragVar) {
        this.v = qe8Var;
        this.u = blcVar;
        this.w = hqbVar;
        this.x = str;
        this.t = ragVar;
    }

    public es5(mui muiVar, wt5 wt5Var, ut5 ut5Var, a6a a6aVar, ut5 ut5Var2) {
        this.v = muiVar;
        this.t = wt5Var;
        this.w = ut5Var;
        this.u = a6aVar;
        this.x = ut5Var2;
    }
}
