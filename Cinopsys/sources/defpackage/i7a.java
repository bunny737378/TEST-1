package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i7a implements wa9 {
    public final /* synthetic */ et5 a;
    public final /* synthetic */ cz2 b;
    public final /* synthetic */ boolean c;

    public i7a(cz2 cz2Var, et5 et5Var, boolean z) {
        this.a = et5Var;
        this.b = cz2Var;
        this.c = z;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        Object obj;
        lib libVarI;
        final lib libVarI2;
        float fFloatValue = ((Number) this.a.b()).floatValue();
        float f = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        long jA = g63.a(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i = 0;
        while (true) {
            String str = "Collection contains no element matching the predicate.";
            if (i >= size) {
                throw b3.f("Collection contains no element matching the predicate.");
            }
            sa9 sa9Var = (sa9) list.get(i);
            if (e77.i(f81.j(sa9Var), "icon")) {
                final lib libVarI3 = sa9Var.I(jA);
                int iN0 = ab9Var.N0(32.0f) + libVarI3.q;
                int iR = ul8.R(iN0 * f);
                cz2 cz2Var = this.b;
                int iN1 = ab9Var.N0((cz2Var == null ? 16.0f : 4.0f) * 2.0f) + libVarI3.t;
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    int i3 = size2;
                    sa9 sa9Var2 = (sa9) list.get(i2);
                    final float f2 = f;
                    String str2 = str;
                    if (e77.i(f81.j(sa9Var2), "indicatorRipple")) {
                        if (!((iN0 >= 0) & (iN1 >= 0))) {
                            l17.a("width(" + iN0 + ") and height(" + iN1 + ") must be >= 0");
                        }
                        final lib libVarI4 = sa9Var2.I(h63.h(iN0, iN0, iN1, iN1));
                        int size3 = list.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size3) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i4);
                            int i5 = size3;
                            if (e77.i(f81.j((sa9) obj), "indicator")) {
                                break;
                            }
                            i4++;
                            size3 = i5;
                        }
                        sa9 sa9Var3 = (sa9) obj;
                        if (sa9Var3 != null) {
                            if (!((iR >= 0) & (iN1 >= 0))) {
                                l17.a("width(" + iR + ") and height(" + iN1 + ") must be >= 0");
                            }
                            libVarI = sa9Var3.I(h63.h(iR, iR, iN1, iN1));
                        } else {
                            libVarI = null;
                        }
                        if (cz2Var != 0) {
                            int size4 = list.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size4) {
                                    throw b3.f(str2);
                                }
                                sa9 sa9Var4 = (sa9) list.get(i6);
                                if (e77.i(f81.j(sa9Var4), "label")) {
                                    libVarI2 = sa9Var4.I(jA);
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            libVarI2 = null;
                        }
                        np4 np4Var = np4.q;
                        if (cz2Var == null) {
                            int iG = h63.g(Math.max(libVarI3.q, Math.max(libVarI4.q, libVarI != null ? libVarI.q : 0)), j);
                            int iF = h63.f(ab9Var.N0(56.0f), j);
                            return ab9Var.a0(iG, iF, np4Var, new f7a(libVarI, libVarI3, (iG - libVarI3.q) / 2, (iF - libVarI3.t) / 2, libVarI4, (iG - libVarI4.q) / 2, (iF - libVarI4.t) / 2, iG, iF));
                        }
                        libVarI2.getClass();
                        float fY0 = ab9Var.y0(4.0f) + ab9Var.y0(4.0f) + libVarI3.t + libVarI2.t;
                        float fI = (g63.i(j) - fY0) / 2.0f;
                        float fY1 = ab9Var.y0(4.0f);
                        if (fI < fY1) {
                            fI = fY1;
                        }
                        float f3 = (fI * 2.0f) + fY0;
                        final boolean z = this.c;
                        final float f4 = (1.0f - f2) * ((z ? fI : (f3 - libVarI3.t) / 2.0f) - fI);
                        final float fY2 = ab9Var.y0(4.0f) + ab9Var.y0(4.0f) + libVarI3.t + fI;
                        final int iG2 = h63.g(Math.max(libVarI3.q, Math.max(libVarI2.q, libVarI != null ? libVarI.q : 0)), j);
                        final int i7 = (iG2 - libVarI2.q) / 2;
                        final int i8 = (iG2 - libVarI3.q) / 2;
                        final int i9 = (iG2 - libVarI4.q) / 2;
                        final float fY3 = fI - ab9Var.y0(4.0f);
                        final float f5 = fI;
                        final lib libVar = libVarI;
                        return ab9Var.a0(iG2, ul8.R(f3), np4Var, new gt5() { // from class: e7a
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                kib kibVar = (kib) obj2;
                                lib libVar2 = libVar;
                                float f6 = f4;
                                float f7 = f5;
                                if (libVar2 != null) {
                                    kib.m(kibVar, libVar2, (iG2 - libVar2.q) / 2, ul8.R((f7 - (kibVar.b() * 4.0f)) + f6));
                                }
                                if (z || f2 != 0.0f) {
                                    kib.m(kibVar, libVarI2, i7, ul8.R(fY2 + f6));
                                }
                                kib.m(kibVar, libVarI3, i8, ul8.R(f7 + f6));
                                kib.m(kibVar, libVarI4, i9, ul8.R(fY3 + f6));
                                return woi.a;
                            }
                        });
                    }
                    i2++;
                    f = f2;
                    size2 = i3;
                    str = str2;
                }
                throw b3.f(str);
            }
            i++;
        }
    }
}
