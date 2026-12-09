package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class g13 {
    public static final npa a = new npa("provider");
    public static final npa b = new npa("provider");
    public static final npa c = new npa("compositionLocalMap");
    public static final npa d = new npa("providers");
    public static final npa e = new npa("reference");

    public static final void a(String str) {
        throw new l03(lra.p("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void b(String str) {
        throw new l03(lra.p("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v9, types: [mp4] */
    public static final tt9 c(r13 r13Var, ut9 ut9Var, cvf cvfVar, dd0 dd0Var) {
        jy1 jy1Var;
        zuf zufVar;
        ?? arrayList;
        nu5 nu5Var;
        long[] jArr;
        nu5 nu5Var2;
        int i;
        int i2;
        int i3;
        boolean z;
        boolean zG;
        long[] jArr2;
        int i4;
        long j;
        long[] jArr3;
        int i5;
        int i6;
        ut9 ut9Var2 = ut9Var;
        jy1 jy1Var2 = a13.a;
        zuf zufVar2 = new zuf();
        if (cvfVar.e != null) {
            zufVar2.d();
        }
        if (cvfVar.f != null) {
            zufVar2.C = new a3a();
        }
        int i7 = cvfVar.t;
        if (dd0Var != null && cvfVar.F(i7) > 0) {
            int iG = cvfVar.v;
            while (iG > 0 && !cvfVar.y(iG)) {
                iG = cvfVar.G(cvfVar.b, iG);
            }
            if (iG >= 0 && cvfVar.y(iG)) {
                Object objE = cvfVar.E(iG);
                int i8 = iG + 1;
                int iU = cvfVar.u(iG) + iG;
                int iF = 0;
                while (i8 < iU) {
                    int iU2 = cvfVar.u(i8) + i8;
                    if (iU2 > i7) {
                        break;
                    }
                    iF += cvfVar.y(i8) ? 1 : cvfVar.F(i8);
                    i8 = iU2;
                }
                int iF2 = cvfVar.y(i7) ? 1 : cvfVar.F(i7);
                dd0Var.b(objE);
                dd0Var.h(iF, iF2);
                dd0Var.p();
            }
        }
        nu5 nu5Var3 = ut9Var2.e;
        if (nu5Var3.a()) {
            r13Var.getClass();
            if (r13Var.G.e > 0) {
                arrayList = new ArrayList();
                y3a y3aVar = r13Var.G;
                long[] jArr4 = y3aVar.a;
                int length = jArr4.length - 2;
                if (length >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j2 = jArr4[i9];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8;
                            int i11 = 8 - ((~(i9 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j2 & 255) < 128) {
                                    int i13 = i10;
                                    int i14 = (i9 << 3) + i12;
                                    nu5Var2 = nu5Var3;
                                    Object obj = y3aVar.b[i14];
                                    Object obj2 = y3aVar.c[i14];
                                    obj.getClass();
                                    if (obj2 instanceof z3a) {
                                        z3a z3aVar = (z3a) obj2;
                                        Object[] objArr = z3aVar.b;
                                        long[] jArr5 = z3aVar.a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            int i15 = 0;
                                            while (true) {
                                                long j3 = jArr5[i15];
                                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                    int i17 = 0;
                                                    while (i17 < i16) {
                                                        if ((j3 & 255) < 128) {
                                                            i4 = i17;
                                                            int i18 = (i15 << 3) + i4;
                                                            j = j3;
                                                            Object obj3 = objArr[i18];
                                                            f0d f0dVar = (f0d) obj;
                                                            jArr3 = jArr5;
                                                            nu5 nu5Var4 = f0dVar.c;
                                                            if (nu5Var4 != null) {
                                                                nu5 nu5VarJ = v7h.J(nu5Var2);
                                                                i6 = i12;
                                                                nu5 nu5VarJ2 = v7h.J(nu5Var4);
                                                                int iC = cvfVar.c(nu5VarJ);
                                                                i5 = length;
                                                                int i19 = cvfVar.b[(iC * 5) + 3] + iC;
                                                                int i20 = nu5VarJ2.a;
                                                                if (iC <= i20 && i20 < i19) {
                                                                    arrayList.add(new k3b(f0dVar, obj3));
                                                                    z3aVar.m(i18);
                                                                }
                                                            }
                                                            j3 = j >> i13;
                                                            i17 = i4 + 1;
                                                            jArr5 = jArr3;
                                                            length = i5;
                                                            i12 = i6;
                                                        } else {
                                                            i4 = i17;
                                                            j = j3;
                                                            jArr3 = jArr5;
                                                        }
                                                        i5 = length;
                                                        i6 = i12;
                                                        j3 = j >> i13;
                                                        i17 = i4 + 1;
                                                        jArr5 = jArr3;
                                                        length = i5;
                                                        i12 = i6;
                                                    }
                                                    jArr2 = jArr5;
                                                    i = length;
                                                    i2 = i12;
                                                    if (i16 != i13) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr2 = jArr5;
                                                    i = length;
                                                    i2 = i12;
                                                }
                                                if (i15 == length2) {
                                                    break;
                                                }
                                                i15++;
                                                jArr5 = jArr2;
                                                length = i;
                                                i12 = i2;
                                                i13 = 8;
                                            }
                                        } else {
                                            i = length;
                                            i2 = i12;
                                        }
                                        zG = z3aVar.g();
                                    } else {
                                        i = length;
                                        i2 = i12;
                                        obj2.getClass();
                                        f0d f0dVar2 = (f0d) obj;
                                        nu5 nu5Var5 = f0dVar2.c;
                                        if (nu5Var5 != null) {
                                            nu5 nu5VarJ3 = v7h.J(nu5Var2);
                                            nu5 nu5VarJ4 = v7h.J(nu5Var5);
                                            int iC2 = cvfVar.c(nu5VarJ3);
                                            int i21 = cvfVar.b[(iC2 * 5) + 3] + iC2;
                                            int i22 = nu5VarJ4.a;
                                            if (iC2 > i22 || i22 >= i21) {
                                                z = false;
                                            } else {
                                                arrayList.add(new k3b(f0dVar2, obj2));
                                                z = true;
                                            }
                                        } else {
                                            z = false;
                                        }
                                        zG = z;
                                    }
                                    if (zG) {
                                        y3aVar.l(i14);
                                    }
                                    i3 = 8;
                                } else {
                                    nu5Var2 = nu5Var3;
                                    jy1Var2 = jy1Var2;
                                    zufVar2 = zufVar2;
                                    i = length;
                                    j2 = j2;
                                    i2 = i12;
                                    i3 = i10;
                                }
                                j2 >>= i3;
                                i12 = i2 + 1;
                                i10 = i3;
                                nu5Var3 = nu5Var2;
                                jArr4 = jArr4;
                                jy1Var2 = jy1Var2;
                                zufVar2 = zufVar2;
                                length = i;
                            }
                            nu5Var = nu5Var3;
                            jy1Var = jy1Var2;
                            zufVar = zufVar2;
                            jArr = jArr4;
                            int i23 = length;
                            if (i11 != i10) {
                                break;
                            }
                            length = i23;
                        } else {
                            nu5Var = nu5Var3;
                            jy1Var = jy1Var2;
                            zufVar = zufVar2;
                            jArr = jArr4;
                        }
                        if (i9 == length) {
                            break;
                        }
                        i9++;
                        nu5Var3 = nu5Var;
                        jArr4 = jArr;
                        jy1Var2 = jy1Var;
                        zufVar2 = zufVar;
                    }
                } else {
                    jy1Var = jy1Var2;
                    zufVar = zufVar2;
                }
            } else {
                jy1Var = jy1Var2;
                zufVar = zufVar2;
                arrayList = mp4.q;
            }
            ut9Var2 = ut9Var;
            ut9Var2.f = ql2.f1(ut9Var2.f, arrayList);
        } else {
            jy1Var = jy1Var2;
            zufVar = zufVar2;
        }
        cvf cvfVarO = zufVar.o();
        try {
            cvfVarO.d();
            jy1 jy1Var3 = jy1Var;
            cvfVarO.S(126665345, ut9Var2.a, jy1Var3, false);
            cvf.z(cvfVarO);
            cvfVarO.U(ut9Var2.b);
            List listD = cvfVar.D(v7h.J(ut9Var2.e), cvfVarO);
            cvfVarO.N();
            cvfVarO.k();
            cvfVarO.l();
            cvfVarO.f(true);
            zuf zufVar3 = zufVar;
            tt9 tt9Var = new tt9(zufVar3);
            if (!listD.isEmpty()) {
                int size = listD.size();
                for (int i24 = 0; i24 < size; i24++) {
                    nu5 nu5Var6 = (nu5) listD.get(i24);
                    if (zufVar3.p(nu5Var6)) {
                        int iB = zufVar3.b(nu5Var6);
                        int iD = bvf.d(zufVar3.q, iB);
                        int i25 = iB + 1;
                        if (((i25 < zufVar3.t ? zufVar3.q[(i25 * 5) + 4] : zufVar3.u.length) - iD > 0 ? zufVar3.u[iD] : jy1Var3) instanceof f0d) {
                            f13 f13Var = new f13(r13Var, ut9Var2);
                            cvf cvfVarO2 = zufVar3.o();
                            try {
                                dtk.e(cvfVarO2, listD, f13Var);
                                boolean z2 = true;
                                return tt9Var;
                            } finally {
                                cvfVarO2.f(false);
                            }
                        }
                    }
                }
            }
            return tt9Var;
        } catch (Throwable th) {
            cvfVarO.f(false);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0083 A[SYNTHETIC] */
    public static final void d(cvf cvfVar, hta htaVar) {
        int i;
        int i2 = cvfVar.t;
        int iG = cvfVar.G(cvfVar.b, i2);
        int iP = cvfVar.p();
        int iU = cvfVar.u(i2) + i2;
        int i3 = i2;
        z2a z2aVar = null;
        b3a b3aVar = null;
        while (i3 < iU) {
            int i4 = i3 + 1;
            int iG2 = cvfVar.g(i4);
            for (int iG3 = cvfVar.g(i3); iG3 < iG2; iG3++) {
                Object obj = cvfVar.c[cvfVar.i(iG3)];
                boolean z = obj instanceof x2d;
                if (z) {
                    x2d x2dVar = (x2d) obj;
                    yu5 yu5Var = x2dVar instanceof yu5 ? (yu5) x2dVar : null;
                    if (yu5Var == null) {
                        throw tb2.f("Inconsistent composition");
                    }
                    int i5 = yu5Var.b;
                    if (i5 >= 0) {
                        int iE = cvfVar.e(i3, i5);
                        if (b3aVar == null) {
                            int[] iArr = z47.a;
                            b3aVar = new b3a();
                        }
                        if (z2aVar == null) {
                            z2aVar = new z2a();
                        }
                        b3aVar.a(iE);
                        z2aVar.a(iE);
                        z2aVar.a(iG3);
                    } else {
                        if (obj instanceof g03) {
                            htaVar.i((g03) obj);
                        }
                        if (z) {
                            htaVar.f((x2d) obj);
                        }
                        if (obj instanceof f0d) {
                            ((f0d) obj).d();
                        }
                    }
                } else {
                    if (obj instanceof g03) {
                        htaVar.i((g03) obj);
                    }
                    if (z) {
                        htaVar.f((x2d) obj);
                    }
                    if (obj instanceof f0d) {
                        ((f0d) obj).d();
                    }
                }
            }
            int iG4 = i4 < iP ? cvfVar.G(cvfVar.b, i4) : -1;
            if (iG4 != i3) {
                while (true) {
                    if (z2aVar == null || b3aVar == null || !b3aVar.f(i3)) {
                        i = iP;
                    } else {
                        int i6 = z2aVar.b;
                        int i7 = i6 / 2;
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < i7) {
                            int i10 = i8 << 1;
                            int i11 = iP;
                            int iC = z2aVar.c(i10);
                            if (iC == i3) {
                                Object obj2 = cvfVar.c[cvfVar.i(z2aVar.c(i10 + 1))];
                                if (obj2 instanceof g03) {
                                    htaVar.i((g03) obj2);
                                }
                                if (obj2 instanceof x2d) {
                                    htaVar.f((x2d) obj2);
                                }
                                if (obj2 instanceof f0d) {
                                    ((f0d) obj2).d();
                                }
                            } else if (i10 != i9) {
                                int i12 = i9 + 1;
                                z2aVar.g(i9, iC);
                                i9 += 2;
                                z2aVar.g(i12, z2aVar.c(i10 + 1));
                            } else {
                                i9 += 2;
                            }
                            i8++;
                            htaVar = htaVar;
                            iP = i11;
                        }
                        i = iP;
                        if (i9 != i6) {
                            z2aVar.f(i9, i6);
                        }
                    }
                    if (i3 == i2 || iG == iG4) {
                        break;
                    }
                    i3 = iG;
                    iP = i;
                    iG = cvfVar.G(cvfVar.b, iG);
                    htaVar = htaVar;
                }
            } else {
                i = iP;
            }
            iG = iG4;
            i3 = i4;
            iP = i;
        }
        cvfVar.J();
    }
}
