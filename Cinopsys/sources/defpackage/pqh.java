package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pqh implements wa9 {
    public final lg5 a;
    public final float b;
    public final s1b c;

    public pqh(lg5 lg5Var, float f, s1b s1bVar) {
        this.a = lg5Var;
        this.b = f;
        this.c = s1bVar;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        int size = list.size();
        int iD = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iD += ((sa9) list.get(i2)).D(i);
        }
        return iD;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, final long j) {
        int iH;
        int i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sa9 sa9Var = (sa9) list.get(i2);
            if (e77.i(f81.j(sa9Var), "navigationIcon")) {
                final lib libVarI = sa9Var.I(g63.a(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                int i3 = 0;
                while (i3 < size2) {
                    sa9 sa9Var2 = (sa9) list.get(i3);
                    if (e77.i(f81.j(sa9Var2), "actionIcons")) {
                        final lib libVarI2 = sa9Var2.I(g63.a(j, 0, 0, 0, 0, 14));
                        eh7 layoutDirection = ab9Var.getLayoutDirection();
                        s1b s1bVar = this.c;
                        float fU = leg.U(s1bVar, layoutDirection);
                        float f = s1bVar.d;
                        float f2 = s1bVar.b;
                        float fT = leg.T(s1bVar, ab9Var.getLayoutDirection());
                        int iMax = Math.max(ab9Var.N0(v60.a), libVarI.q);
                        if (g63.h(j) == Integer.MAX_VALUE) {
                            iH = g63.h(j);
                        } else {
                            int iH2 = (((g63.h(j) - iMax) - libVarI2.q) - ab9Var.N0(fU)) - ab9Var.N0(fT);
                            iH = iH2 < 0 ? 0 : iH2;
                        }
                        int i4 = iH;
                        int size3 = list.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            sa9 sa9Var3 = (sa9) list.get(i5);
                            if (e77.i(f81.j(sa9Var3), "title")) {
                                final lib libVarI3 = sa9Var3.I(g63.a(j, 0, i4, 0, 0, 12));
                                yk6 yk6Var = ym.b;
                                final int iF0 = libVarI3.f0(yk6Var) != Integer.MIN_VALUE ? libVarI3.f0(yk6Var) : 0;
                                float fB = this.a.b();
                                int iR = Float.isNaN(fB) ? 0 : ul8.R(fB);
                                final int iMax2 = Math.max(ab9Var.N0(this.b), libVarI3.t) + ab9Var.N0(f2) + ab9Var.N0(f);
                                if (g63.g(j) == Integer.MAX_VALUE) {
                                    i = iMax2;
                                } else {
                                    int i6 = iR + iMax2;
                                    i = i6 >= 0 ? i6 : 0;
                                }
                                int iN0 = ab9Var.N0(f2);
                                int iN1 = ab9Var.N0(f);
                                final int iN2 = ab9Var.N0(leg.U(s1bVar, ab9Var.getLayoutDirection()));
                                final int iN3 = ab9Var.N0(leg.T(s1bVar, ab9Var.getLayoutDirection()));
                                final int i7 = (iN0 + i) - iN1;
                                return ab9Var.a0(g63.h(j), i, np4.q, new gt5(iN2, i7, libVarI3, libVarI2, j, iN3, this, iF0, iMax2) { // from class: oqh
                                    public final /* synthetic */ int t;
                                    public final /* synthetic */ int u;
                                    public final /* synthetic */ lib v;
                                    public final /* synthetic */ lib w;
                                    public final /* synthetic */ long x;
                                    public final /* synthetic */ int y;

                                    @Override // defpackage.gt5
                                    public final Object j(Object obj) {
                                        int iH3;
                                        kib kibVar = (kib) obj;
                                        lib libVar = this.q;
                                        int i8 = libVar.t;
                                        int i9 = this.u;
                                        int i10 = this.t;
                                        kib.m(kibVar, libVar, i10, (i9 - i8) / 2);
                                        int iMax3 = Math.max(kibVar.N0(v60.a), libVar.q);
                                        lib libVar2 = this.w;
                                        int i11 = libVar2.q;
                                        lib libVar3 = this.v;
                                        int i12 = libVar3.q;
                                        long j2 = this.x;
                                        int iD = lra.d(1.0f, -1.0f, (g63.h(j2) - i12) / 2.0f);
                                        if (iD >= iMax3) {
                                            if (libVar3.q + iD > g63.h(j2) - i11) {
                                                iH3 = (g63.h(j2) - i11) - (libVar3.q + iD);
                                            }
                                            kib.m(kibVar, libVar3, iD, (i9 - libVar3.t) / 2);
                                            kib.m(kibVar, libVar2, (g63.h(j2) - libVar2.q) - this.y, (i9 - libVar2.t) / 2);
                                            return woi.a;
                                        }
                                        iH3 = iMax3 - iD;
                                        iD += iH3 + i10;
                                        kib.m(kibVar, libVar3, iD, (i9 - libVar3.t) / 2);
                                        kib.m(kibVar, libVar2, (g63.h(j2) - libVar2.q) - this.y, (i9 - libVar2.t) / 2);
                                        return woi.a;
                                    }
                                });
                            }
                            i5++;
                            this = this;
                        }
                        throw b3.f("Collection contains no element matching the predicate.");
                    }
                    i3++;
                    this = this;
                }
                throw b3.f("Collection contains no element matching the predicate.");
            }
        }
        throw b3.f("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        int size = list.size();
        int iU = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iU += ((sa9) list.get(i2)).u(i);
        }
        return iU;
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        Integer numValueOf;
        int iN0 = w67Var.N0(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).d(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).d(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iN0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        Integer numValueOf;
        int iN0 = w67Var.N0(this.b);
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).e0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).e0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        return Math.max(iN0, numValueOf != null ? numValueOf.intValue() : 0);
    }
}
