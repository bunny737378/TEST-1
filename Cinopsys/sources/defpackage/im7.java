package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class im7 {
    public final y3a a;
    public px6 b;
    public int c;
    public final z3a d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public gd4 j;

    public im7() {
        long[] jArr = cod.a;
        this.a = new y3a();
        z3a z3aVar = eod.a;
        this.d = new z3a();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
    }

    public static void c(pm7 pm7Var, int i, gm7 gm7Var, boolean z) {
        int i2 = 0;
        long jG = pm7Var.g(0);
        long jA = z ? r47.a(0, i, 1, jG) : r47.a(i, 0, 2, jG);
        fm7[] fm7VarArr = gm7Var.a;
        int length = fm7VarArr.length;
        int i3 = 0;
        while (i2 < length) {
            fm7 fm7Var = fm7VarArr[i2];
            int i4 = i3 + 1;
            if (fm7Var != null) {
                fm7Var.l = r47.d(jA, r47.c(pm7Var.g(i3), jG));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int h(int[] iArr, pm7 pm7Var, boolean z) {
        int iH = pm7Var.h();
        int iB = pm7Var.b() + iH;
        int iMax = 0;
        while (iH < iB) {
            int iQ = bf3.Q(pm7Var, z) + iArr[iH];
            iArr[iH] = iQ;
            iMax = Math.max(iMax, iQ);
            iH++;
        }
        return iMax;
    }

    public final fm7 a(int i, Object obj) {
        gm7 gm7Var = (gm7) this.a.g(obj);
        if (gm7Var != null) {
            return gm7Var.a[i];
        }
        return null;
    }

    public final long b() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            fm7 fm7Var = (fm7) arrayList.get(i);
            j56 j56Var = fm7Var.o;
            if (j56Var != null) {
                jMax = (((long) Math.max((int) (jMax >> 32), ((int) (fm7Var.l >> 32)) + ((int) (j56Var.u >> 32)))) << 32) | (((long) Math.max((int) (jMax & 4294967295L), ((int) (fm7Var.l & 4294967295L)) + ((int) (j56Var.u & 4294967295L)))) & 4294967295L);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:259:0x00d4 A[EDGE_INSN: B:259:0x00d4->B:47:0x00d4 BREAK  A[LOOP:2: B:33:0x0094->B:45:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd A[LOOP:2: B:33:0x0094->B:45:0x00cd, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [lc3, yb3] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r20v5, types: [ja3] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r6v41, types: [fm7[]] */
    /* JADX WARN: Type inference failed for: r9v38, types: [fm7[]] */
    public final void d(int i, int i2, int i3, ArrayList arrayList, px6 px6Var, znk znkVar, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, hc3 hc3Var, f56 f56Var, boolean z4) {
        boolean z5;
        y3a y3aVar;
        long j;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        px6 px6Var2;
        z3a z3aVar;
        ArrayList arrayList5;
        int[] iArr;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int[] iArr2;
        int i7;
        long[] jArr;
        px6 px6Var3;
        ArrayList arrayList9;
        int i8;
        int i9;
        int[] iArr3;
        ArrayList arrayList10;
        long[] jArr2;
        ArrayList arrayList11;
        px6 px6Var4;
        ArrayList arrayList12;
        int i10;
        ArrayList arrayList13;
        ArrayList arrayList14;
        int i11;
        ?? r13;
        h15 h15Var;
        d35 d35VarC;
        byte b;
        int i12;
        int i13;
        y3a y3aVar2;
        long j2;
        long j3;
        int i14;
        int i15;
        long j4;
        ArrayList arrayList15 = arrayList;
        int i16 = i4;
        px6 px6Var5 = this.b;
        this.b = px6Var;
        int size = arrayList15.size();
        int i17 = 0;
        loop0: while (true) {
            z5 = false;
            y3aVar = this.a;
            if (i17 >= size) {
                if (!y3aVar.i()) {
                    break;
                }
                e();
                return;
            }
            pm7 pm7Var = (pm7) arrayList15.get(i17);
            int size2 = pm7Var.e().size();
            for (int i18 = 0; i18 < size2; i18++) {
                Object objO = ((lib) pm7Var.e().get(i18)).O();
                if ((objO instanceof tl7 ? (tl7) objO : null) != null) {
                    break loop0;
                }
            }
            i17++;
        }
        int i19 = this.c;
        pm7 pm7Var2 = (pm7) ql2.M0(arrayList15);
        this.c = pm7Var2 != null ? pm7Var2.getIndex() : 0;
        long j5 = i;
        long j6 = z ? j5 & 4294967295L : j5 << 32;
        boolean z6 = z2 || !z3;
        Object[] objArr = y3aVar.b;
        long[] jArr3 = y3aVar.a;
        int length = jArr3.length - 2;
        z3a z3aVar2 = this.d;
        if (length >= 0) {
            int i20 = 0;
            while (true) {
                long j7 = jArr3[i20];
                j = j6;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i21 = 8 - ((~(i20 - length)) >>> 31);
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j7 & 255) < 128) {
                            z3aVar2.a(objArr[(i20 << 3) + i22]);
                        }
                        j7 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    }
                    if (i20 != length) {
                        break;
                    }
                    i20++;
                    j6 = j;
                } else if (i20 != length) {
                    break;
                    break;
                } else {
                    i20++;
                    j6 = j;
                }
            }
        } else {
            j = j6;
        }
        int size3 = arrayList15.size();
        int i23 = 0;
        while (true) {
            arrayList2 = this.i;
            arrayList3 = this.f;
            arrayList4 = this.e;
            if (i23 >= size3) {
                break;
            }
            pm7 pm7Var3 = (pm7) arrayList15.get(i23);
            z3aVar2.l(pm7Var3.getKey());
            int size4 = pm7Var3.e().size();
            int i24 = 0;
            while (true) {
                i12 = size3;
                if (i24 >= size4) {
                    i13 = i23;
                    y3aVar2 = y3aVar;
                    j2 = j;
                    f(pm7Var3.getKey());
                    break;
                }
                Object objO2 = ((lib) pm7Var3.e().get(i24)).O();
                i13 = i23;
                if ((objO2 instanceof tl7 ? (tl7) objO2 : null) != null) {
                    gm7 gm7Var = (gm7) y3aVar.g(pm7Var3.getKey());
                    int iD = px6Var5 != null ? px6Var5.d(pm7Var3.getKey()) : -1;
                    boolean z7 = iD == -1 && px6Var5 != null && z4;
                    if (gm7Var != null) {
                        y3aVar2 = y3aVar;
                        j3 = j;
                        if (z6) {
                            ArrayList arrayList16 = arrayList2;
                            gm7.b(gm7Var, pm7Var3, hc3Var, f56Var, i5, i6, z);
                            fm7[] fm7VarArr = gm7Var.a;
                            int length2 = fm7VarArr.length;
                            int i25 = 0;
                            while (i25 < length2) {
                                fm7 fm7Var = fm7VarArr[i25];
                                if (fm7Var != null) {
                                    long j8 = j3;
                                    i15 = length2;
                                    i14 = i25;
                                    if (r47.b(fm7Var.l, 9223372034707292159L)) {
                                        j4 = j8;
                                    } else {
                                        j4 = j8;
                                        fm7Var.l = r47.d(fm7Var.l, j4);
                                    }
                                } else {
                                    i14 = i25;
                                    i15 = length2;
                                    j4 = j3;
                                }
                                long j9 = j4;
                                length2 = i15;
                                j3 = j9;
                                i25 = i14 + 1;
                            }
                            j2 = j3;
                            if (z7) {
                                for (fm7 fm7Var2 : gm7Var.a) {
                                    if (fm7Var2 != null) {
                                        if (fm7Var2.c()) {
                                            arrayList16.remove(fm7Var2);
                                            gd4 gd4Var = this.j;
                                            if (gd4Var != null) {
                                                leg.u0(gd4Var);
                                            }
                                        }
                                        fm7Var2.a();
                                    }
                                }
                            }
                            g(pm7Var3, false);
                            break;
                        }
                    } else {
                        gm7 gm7Var2 = new gm7(this);
                        y3aVar2 = y3aVar;
                        ArrayList arrayList17 = arrayList3;
                        ArrayList arrayList18 = arrayList4;
                        j3 = j;
                        gm7.b(gm7Var2, pm7Var3, hc3Var, f56Var, i5, i6, z);
                        y3aVar2.m(pm7Var3.getKey(), gm7Var2);
                        if (pm7Var3.getIndex() == iD || iD == -1) {
                            long jG = pm7Var3.g(0);
                            c(pm7Var3, (int) (z ? jG & 4294967295L : jG >> 32), gm7Var2, z);
                            if (z7) {
                                for (fm7 fm7Var3 : gm7Var2.a) {
                                    if (fm7Var3 != null) {
                                        fm7Var3.a();
                                    }
                                }
                            }
                        } else if (iD < i19) {
                            arrayList18.add(pm7Var3);
                        } else {
                            arrayList17.add(pm7Var3);
                        }
                    }
                    j2 = j3;
                    break;
                }
                i24++;
                arrayList3 = arrayList3;
                arrayList2 = arrayList2;
                i19 = i19;
                j = j;
                y3aVar = y3aVar;
                arrayList4 = arrayList4;
                size3 = i12;
                i23 = i13;
            }
            i23 = i13 + 1;
            arrayList15 = arrayList;
            y3aVar = y3aVar2;
            i19 = i19;
            size3 = i12;
            j = j2;
        }
        ArrayList arrayList19 = arrayList2;
        y3a y3aVar3 = y3aVar;
        ArrayList arrayList20 = arrayList3;
        ArrayList arrayList21 = arrayList4;
        byte b2 = 2;
        int[] iArr4 = new int[i16];
        if (z6 && px6Var5 != null && z4) {
            if (arrayList21.isEmpty()) {
                b = 0;
            } else {
                if (arrayList21.size() > 1) {
                    ul2.w0(arrayList21, new hm7(px6Var5, b2));
                }
                int size5 = arrayList21.size();
                int i26 = 0;
                while (i26 < size5) {
                    pm7 pm7Var4 = (pm7) arrayList21.get(i26);
                    int iH = i5 - h(iArr4, pm7Var4, z);
                    byte b3 = b2;
                    Object objG = y3aVar3.g(pm7Var4.getKey());
                    objG.getClass();
                    c(pm7Var4, iH, (gm7) objG, z);
                    g(pm7Var4, false);
                    i26++;
                    b2 = b3;
                }
                b = 0;
                ze0.I0(0, 0, 6, iArr4);
            }
            if (!arrayList20.isEmpty()) {
                if (arrayList20.size() > 1) {
                    ul2.w0(arrayList20, new hm7(px6Var5, b));
                }
                int size6 = arrayList20.size();
                for (int i27 = 0; i27 < size6; i27++) {
                    pm7 pm7Var5 = (pm7) arrayList20.get(i27);
                    int iH2 = (h(iArr4, pm7Var5, z) + i6) - bf3.Q(pm7Var5, z);
                    Object objG2 = y3aVar3.g(pm7Var5.getKey());
                    objG2.getClass();
                    c(pm7Var5, iH2, (gm7) objG2, z);
                    g(pm7Var5, false);
                }
                ze0.I0(0, 0, 6, iArr4);
            }
        }
        Object[] objArr2 = z3aVar2.b;
        long[] jArr4 = z3aVar2.a;
        int length3 = jArr4.length - 2;
        ArrayList arrayList22 = this.h;
        ArrayList arrayList23 = this.g;
        if (length3 >= 0) {
            z3aVar = z3aVar2;
            int i28 = 0;
            while (true) {
                long j10 = jArr4[i28];
                arrayList5 = arrayList21;
                Object[] objArr3 = objArr2;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i29 = 8 - ((~(i28 - length3)) >>> 31);
                    long j11 = j10;
                    int i30 = 0;
                    boolean z8 = z5;
                    while (i30 < i29) {
                        if ((j11 & 255) < 128) {
                            Object obj = objArr3[(i28 << 3) + i30];
                            gm7 gm7Var3 = (gm7) y3aVar3.g(obj);
                            i9 = i30;
                            if (gm7Var3 != null) {
                                arrayList10 = arrayList20;
                                int iD2 = px6Var.d(obj);
                                jArr2 = jArr4;
                                int iMin = Math.min(i16, gm7Var3.e);
                                gm7Var3.e = iMin;
                                int i31 = length3;
                                gm7Var3.d = Math.min(i16 - iMin, gm7Var3.d);
                                if (iD2 == -1) {
                                    fm7[] fm7VarArr2 = gm7Var3.a;
                                    int length4 = fm7VarArr2.length;
                                    int i32 = 0;
                                    boolean z9 = false;
                                    int i33 = 0;
                                    ?? r20 = z8;
                                    while (i32 < length4) {
                                        fm7[] fm7VarArr3 = fm7VarArr2;
                                        fm7 fm7Var4 = fm7VarArr3[i32];
                                        int i34 = i33 + 1;
                                        if (fm7Var4 != null) {
                                            i11 = i32;
                                            if (fm7Var4.c()) {
                                                length4 = length4;
                                                arrayList23 = arrayList23;
                                                r13 = r20;
                                            } else {
                                                if (((Boolean) fm7Var4.k.getValue()).booleanValue()) {
                                                    fm7Var4.d();
                                                    gm7Var3.a[i33] = r20;
                                                    arrayList19.remove(fm7Var4);
                                                    gd4 gd4Var2 = this.j;
                                                    if (gd4Var2 != null) {
                                                        leg.u0(gd4Var2);
                                                    }
                                                } else {
                                                    j56 j56Var = fm7Var4.o;
                                                    if (j56Var == null || (h15Var = fm7Var4.e) == null || (d35VarC = h15Var.a.c()) == null || fm7Var4.c()) {
                                                        r13 = r20;
                                                    } else {
                                                        fm7Var4.j.setValue(Boolean.TRUE);
                                                        ?? r14 = r20;
                                                        i53.A(fm7Var4.a, r14, r14, new xg3(fm7Var4, d35VarC, j56Var, r20, (byte) 29), 3);
                                                        r13 = r14;
                                                    }
                                                    if (fm7Var4.c()) {
                                                        arrayList19.add(fm7Var4);
                                                        gd4 gd4Var3 = this.j;
                                                        r13 = r13;
                                                        if (gd4Var3 != null) {
                                                            leg.u0(gd4Var3);
                                                            r13 = r13;
                                                        }
                                                    } else {
                                                        fm7Var4.d();
                                                        gm7Var3.a[i33] = r13;
                                                    }
                                                }
                                                i32 = i11 + 1;
                                                r20 = r13;
                                                arrayList23 = arrayList23;
                                                fm7VarArr2 = fm7VarArr3;
                                                i33 = i34;
                                                length4 = length4;
                                            }
                                            z9 = true;
                                            i32 = i11 + 1;
                                            r20 = r13;
                                            arrayList23 = arrayList23;
                                            fm7VarArr2 = fm7VarArr3;
                                            i33 = i34;
                                            length4 = length4;
                                        } else {
                                            i11 = i32;
                                        }
                                        length4 = length4;
                                        arrayList23 = arrayList23;
                                        r13 = r20;
                                        i32 = i11 + 1;
                                        r20 = r13;
                                        arrayList23 = arrayList23;
                                        fm7VarArr2 = fm7VarArr3;
                                        i33 = i34;
                                        length4 = length4;
                                    }
                                    arrayList14 = arrayList23;
                                    if (!z9) {
                                        f(obj);
                                    }
                                } else {
                                    arrayList14 = arrayList23;
                                    g63 g63Var = gm7Var3.b;
                                    g63Var.getClass();
                                    pm7 pm7VarP = znkVar.p(iD2, gm7Var3.d, gm7Var3.e, g63Var.a);
                                    pm7VarP.j();
                                    fm7[] fm7VarArr4 = gm7Var3.a;
                                    int length5 = fm7VarArr4.length;
                                    int i35 = 0;
                                    while (true) {
                                        pm7 pm7Var6 = pm7VarP;
                                        if (i35 < length5) {
                                            fm7 fm7Var5 = fm7VarArr4[i35];
                                            if (fm7Var5 != null && ((Boolean) fm7Var5.h.getValue()).booleanValue()) {
                                            }
                                            i35++;
                                            pm7VarP = pm7Var6;
                                            fm7VarArr4 = fm7VarArr4;
                                        } else if (px6Var5 != null && iD2 == px6Var5.d(obj)) {
                                            f(obj);
                                        }
                                        px6Var4 = px6Var5;
                                        arrayList13 = arrayList14;
                                        iArr3 = iArr4;
                                        arrayList11 = arrayList22;
                                        arrayList12 = arrayList19;
                                        i10 = i31;
                                        gm7Var3.a(pm7Var6, hc3Var, f56Var, i5, i6, gm7Var3.c);
                                        if (iD2 < this.c) {
                                            arrayList13.add(pm7Var6);
                                        } else {
                                            arrayList11.add(pm7Var6);
                                        }
                                    }
                                }
                                iArr3 = iArr4;
                                arrayList11 = arrayList22;
                                px6Var4 = px6Var5;
                                arrayList13 = arrayList14;
                                arrayList12 = arrayList19;
                                i10 = i31;
                            }
                            j11 >>= 8;
                            i16 = i4;
                            arrayList22 = arrayList11;
                            i30 = i9 + 1;
                            arrayList23 = arrayList13;
                            length3 = i10;
                            arrayList19 = arrayList12;
                            iArr4 = iArr3;
                            px6Var5 = px6Var4;
                            arrayList20 = arrayList10;
                            jArr4 = jArr2;
                            z8 = false;
                        } else {
                            i9 = i30;
                        }
                        iArr3 = iArr4;
                        arrayList10 = arrayList20;
                        jArr2 = jArr4;
                        arrayList11 = arrayList22;
                        px6Var4 = px6Var5;
                        arrayList12 = arrayList19;
                        i10 = length3;
                        arrayList13 = arrayList23;
                        j11 >>= 8;
                        i16 = i4;
                        arrayList22 = arrayList11;
                        i30 = i9 + 1;
                        arrayList23 = arrayList13;
                        length3 = i10;
                        arrayList19 = arrayList12;
                        iArr4 = iArr3;
                        px6Var5 = px6Var4;
                        arrayList20 = arrayList10;
                        jArr4 = jArr2;
                        z8 = false;
                    }
                    px6Var2 = px6Var;
                    iArr = iArr4;
                    arrayList6 = arrayList20;
                    jArr = jArr4;
                    arrayList8 = arrayList22;
                    px6Var3 = px6Var5;
                    arrayList9 = arrayList19;
                    i8 = length3;
                    arrayList7 = arrayList23;
                    if (i29 != 8) {
                        break;
                    }
                } else {
                    px6Var2 = px6Var;
                    iArr = iArr4;
                    arrayList6 = arrayList20;
                    jArr = jArr4;
                    arrayList8 = arrayList22;
                    px6Var3 = px6Var5;
                    arrayList9 = arrayList19;
                    i8 = length3;
                    arrayList7 = arrayList23;
                }
                if (i28 == i8) {
                    break;
                }
                i28++;
                i16 = i4;
                objArr2 = objArr3;
                arrayList22 = arrayList8;
                arrayList23 = arrayList7;
                length3 = i8;
                arrayList19 = arrayList9;
                iArr4 = iArr;
                px6Var5 = px6Var3;
                arrayList21 = arrayList5;
                arrayList20 = arrayList6;
                jArr4 = jArr;
                z5 = false;
            }
        } else {
            px6Var2 = px6Var;
            z3aVar = z3aVar2;
            arrayList5 = arrayList21;
            iArr = iArr4;
            arrayList6 = arrayList20;
            arrayList7 = arrayList23;
            arrayList8 = arrayList22;
        }
        if (arrayList7.isEmpty()) {
            iArr2 = iArr;
        } else {
            if (arrayList7.size() > 1) {
                ul2.w0(arrayList7, new hm7(px6Var2, (byte) 3));
            }
            int size7 = arrayList7.size();
            int i36 = 0;
            while (i36 < size7) {
                pm7 pm7Var7 = (pm7) arrayList7.get(i36);
                Object objG3 = y3aVar3.g(pm7Var7.getKey());
                objG3.getClass();
                gm7 gm7Var4 = (gm7) objG3;
                int[] iArr5 = iArr;
                int iH3 = h(iArr5, pm7Var7, z);
                if (z2) {
                    long jG2 = ((pm7) ql2.K0(arrayList)).g(0);
                    i7 = (int) (z ? jG2 & 4294967295L : jG2 >> 32);
                } else {
                    i7 = gm7Var4.f;
                }
                pm7Var7.k(i7 - iH3, gm7Var4.c, i2, i3);
                if (z6) {
                    g(pm7Var7, true);
                }
                i36++;
                iArr = iArr5;
            }
            iArr2 = iArr;
            ze0.I0(0, 0, 6, iArr2);
        }
        if (!arrayList8.isEmpty()) {
            byte b4 = 1;
            if (arrayList8.size() > 1) {
                ul2.w0(arrayList8, new hm7(px6Var2, b4));
            }
            int size8 = arrayList8.size();
            for (int i37 = 0; i37 < size8; i37++) {
                pm7 pm7Var8 = (pm7) arrayList8.get(i37);
                Object objG4 = y3aVar3.g(pm7Var8.getKey());
                objG4.getClass();
                gm7 gm7Var5 = (gm7) objG4;
                pm7Var8.k((gm7Var5.g - bf3.Q(pm7Var8, z)) + h(iArr2, pm7Var8, z), gm7Var5.c, i2, i3);
                if (z6) {
                    g(pm7Var8, true);
                }
            }
        }
        Collections.reverse(arrayList7);
        arrayList.addAll(0, arrayList7);
        arrayList.addAll(arrayList8);
        arrayList5.clear();
        arrayList6.clear();
        arrayList7.clear();
        arrayList8.clear();
        z3aVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[LOOP:0: B:7:0x0011->B:22:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[EDGE_INSN: B:26:0x0058->B:23:0x0058 BREAK  A[LOOP:0: B:7:0x0011->B:22:0x0055], SYNTHETIC] */
    public final void e() {
        y3a y3aVar = this.a;
        if (y3aVar.e != 0) {
            Object[] objArr = y3aVar.c;
            long[] jArr = y3aVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (fm7 fm7Var : ((gm7) objArr[(i << 3) + i3]).a) {
                                    if (fm7Var != null) {
                                        fm7Var.d();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            y3aVar.a();
        }
    }

    public final void f(Object obj) {
        gm7 gm7Var = (gm7) this.a.k(obj);
        if (gm7Var != null) {
            for (fm7 fm7Var : gm7Var.a) {
                if (fm7Var != null) {
                    fm7Var.d();
                }
            }
        }
    }

    public final void g(pm7 pm7Var, boolean z) {
        Object objG = this.a.g(pm7Var.getKey());
        objG.getClass();
        fm7[] fm7VarArr = ((gm7) objG).a;
        int length = fm7VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            fm7 fm7Var = fm7VarArr[i];
            int i3 = i2 + 1;
            if (fm7Var != null) {
                long jG = pm7Var.g(i2);
                long j = fm7Var.l;
                if (!r47.b(j, 9223372034707292159L) && !r47.b(j, jG)) {
                    long jC = r47.c(jG, j);
                    x3g x3gVar = fm7Var.f;
                    if (x3gVar != null) {
                        long jC2 = r47.c(((r47) fm7Var.r.getValue()).a, jC);
                        fm7Var.e(jC2);
                        fm7Var.h.setValue(Boolean.TRUE);
                        fm7Var.g = z;
                        i53.A(fm7Var.a, null, null, new d0(fm7Var, x3gVar, jC2, (ja3) null), 3);
                    }
                }
                fm7Var.l = jG;
            }
            i++;
            i2 = i3;
        }
    }
}
