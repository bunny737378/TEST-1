package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gr2 {
    public final wv0 a;
    public final dvh b;
    public final hyh c;
    public final qn8 d;
    public final dfh e;
    public final fih f;
    public final oej g;
    public final z2k h;
    public final doi i;
    public final bq2 j;

    public gr2(wv0 wv0Var, dvh dvhVar, hyh hyhVar, qn8 qn8Var, dfh dfhVar, fih fihVar, oej oejVar, z2k z2kVar, doi doiVar, bq2 bq2Var) {
        wv0Var.getClass();
        dvhVar.getClass();
        hyhVar.getClass();
        qn8Var.getClass();
        dfhVar.getClass();
        fihVar.getClass();
        oejVar.getClass();
        z2kVar.getClass();
        doiVar.getClass();
        bq2Var.getClass();
        this.a = wv0Var;
        this.b = dvhVar;
        this.c = hyhVar;
        this.d = qn8Var;
        this.e = dfhVar;
        this.f = fihVar;
        this.g = oejVar;
        this.h = z2kVar;
        this.i = doiVar;
        this.j = bq2Var;
    }

    public final List a(mr2 mr2Var) {
        mr2Var.getClass();
        int iOrdinal = this.a.ordinal();
        br2 br2Var = br2.u;
        br2 br2Var2 = br2.q;
        if (iOrdinal == 0) {
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(br2Var2);
            if ((mr2Var instanceof ir2) || (mr2Var instanceof kr2)) {
                pw7VarW.add(br2Var);
            }
            return bn1.n(pw7VarW);
        }
        if (iOrdinal == 1) {
            return bn1.N(br2Var2);
        }
        br2 br2Var3 = br2.t;
        if (iOrdinal == 2) {
            pw7 pw7VarW2 = bn1.w();
            pw7VarW2.add(br2Var2);
            if (!(mr2Var instanceof lr2)) {
                pw7VarW2.add(br2Var3);
            }
            if ((mr2Var instanceof ir2) || (mr2Var instanceof kr2)) {
                pw7VarW2.add(br2Var);
            }
            return bn1.n(pw7VarW2);
        }
        if (iOrdinal != 3) {
            qp3.c();
            return null;
        }
        pw7 pw7VarW3 = bn1.w();
        pw7VarW3.add(br2Var2);
        if (!(mr2Var instanceof lr2)) {
            pw7VarW3.add(br2Var3);
        }
        if ((mr2Var instanceof ir2) || (mr2Var instanceof kr2)) {
            pw7VarW3.add(br2Var);
        }
        return bn1.n(pw7VarW3);
    }

    public final w1 b() {
        return new w1(d(), this.a.name(), this.j);
    }

    public final w1 c(br2 br2Var, mr2 mr2Var) {
        int iOrdinal;
        xq2 xq2VarD;
        br2Var.getClass();
        mr2Var.getClass();
        if (!a(mr2Var).contains(br2Var)) {
            return b();
        }
        if (a(mr2Var).contains(br2Var) && (iOrdinal = br2Var.ordinal()) != 0) {
            z2k z2kVar = this.h;
            wv0 wv0Var = this.a;
            if (iOrdinal == 1) {
                wv0 wv0Var2 = wv0.x;
                hyh hyhVar = this.c;
                xq2VarD = wv0Var == wv0Var2 ? new oj8(hyhVar, z2kVar) : hyhVar;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                int iOrdinal2 = wv0Var.ordinal();
                if (iOrdinal2 == 0) {
                    xq2VarD = this.f;
                } else if (iOrdinal2 != 1) {
                    dfh dfhVar = this.e;
                    if (iOrdinal2 == 2) {
                        xq2VarD = dfhVar;
                    } else {
                        if (iOrdinal2 != 3) {
                            qp3.c();
                            return null;
                        }
                        xq2VarD = new oj8(dfhVar, z2kVar);
                    }
                } else {
                    xq2VarD = this.i;
                }
            }
        } else {
            xq2VarD = d();
        }
        return new w1(xq2VarD, e(br2Var), this.j);
    }

    public final xq2 d() {
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return this.b;
        }
        if (iOrdinal == 1) {
            return this.i;
        }
        if (iOrdinal == 2) {
            return this.d;
        }
        if (iOrdinal == 3) {
            return this.g;
        }
        qp3.c();
        return null;
    }

    public final String e(br2 br2Var) {
        br2Var.getClass();
        int iOrdinal = br2Var.ordinal();
        if (iOrdinal == 0) {
            return this.a.name();
        }
        if (iOrdinal == 1) {
            return "TRAKT";
        }
        if (iOrdinal == 2) {
            return "TMDB";
        }
        qp3.c();
        return null;
    }
}
