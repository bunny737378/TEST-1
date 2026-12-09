package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j2e implements et5 {
    public final /* synthetic */ ut5 A;
    public final /* synthetic */ wt5 B;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ a6a v;
    public final /* synthetic */ mui w;
    public final /* synthetic */ ne6 x;
    public final /* synthetic */ v30 y;
    public final /* synthetic */ ut5 z;

    public j2e(boolean z, gt5 gt5Var, String str, a6a a6aVar, mui muiVar, ne6 ne6Var, v30 v30Var, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var) {
        this.q = z;
        this.t = gt5Var;
        this.u = str;
        this.v = a6aVar;
        this.w = muiVar;
        this.x = ne6Var;
        this.y = v30Var;
        this.z = ut5Var;
        this.A = ut5Var2;
        this.B = wt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        String strValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        yyh yyhVar;
        yyh yyhVar2;
        String strValueOf2;
        if (this.q) {
            this.t.j(this.u);
        } else {
            jhd jhdVar = o2e.a;
            ne6 ne6Var = this.x;
            ut5 ut5Var = this.z;
            wt5 wt5Var = this.B;
            if (ne6Var != null) {
                String str = ne6Var.d;
                boolean z = ne6Var.t;
                boolean zI = e77.i(str, "movie");
                a6a a6aVar = this.v;
                if (zI) {
                    String str2 = ne6Var.e;
                    wh9 wh9Var = wh9.t;
                    String str3 = ne6Var.g;
                    rh9.a(a6aVar, str2, wh9Var, str3 == null ? "" : str3, ne6Var.t, ne6Var.h, ne6Var.q, ne6Var.r, null, ne6Var.s, ne6Var.o, null, null, null, null, null, ne6Var.f, null, null, true, 228480);
                    ut5Var.p(ne6Var.e, Boolean.valueOf(z));
                } else {
                    boolean zA = ne6Var.a();
                    String str4 = ne6Var.i;
                    if (!zA) {
                        Integer num = ne6Var.m;
                        Integer num2 = ne6Var.n;
                        if (str4 != null && num != null && num2 != null) {
                            wt5Var.n(str4, num, num2, ne6Var.j);
                        }
                    } else if (str4 != null) {
                        wh9 wh9Var2 = wh9.t;
                        String str5 = ne6Var.k;
                        if (str5 == null) {
                            str5 = "";
                        }
                        rh9.a(a6aVar, str4, wh9Var2, q6e.R(this.y, str5, ne6Var.l), ne6Var.t, null, ne6Var.q, ne6Var.r, null, null, ne6Var.o, null, null, null, null, null, ne6Var.j, null, null, true, 228752);
                        ut5Var.p(str4, Boolean.valueOf(z));
                    }
                }
            } else {
                mui muiVar = this.w;
                boolean zG = muiVar.g();
                ixh ixhVar = muiVar.f;
                hai haiVar = muiVar.g;
                Integer num3 = null;
                if (zG) {
                    Integer numE = muiVar.e();
                    if (numE != null && (strValueOf2 = String.valueOf(numE.intValue())) != null) {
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
                    if (strValueOf3 != null && numValueOf != null && numValueOf2 != null) {
                        if (haiVar != null && (yyhVar = haiVar.c) != null) {
                            num3 = yyhVar.d;
                        }
                        wt5Var.n(strValueOf3, numValueOf, numValueOf2, num3);
                    }
                } else {
                    Integer numE2 = muiVar.e();
                    if (numE2 != null && (strValueOf = String.valueOf(numE2.intValue())) != null) {
                        this.A.p(strValueOf, null);
                    }
                }
            }
        }
        return woi.a;
    }
}
