package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q0h implements Appendable {
    public h4a A;
    public k3b B;
    public final r0h q;
    public final ni1 t;
    public final l42 u;
    public u5h v;
    public boolean w;
    public j27 x;
    public long y;
    public h5h z;

    public q0h(r0h r0hVar, j27 j27Var, r0h r0hVar2, ni1 ni1Var, int i) {
        h4a h4aVar = null;
        j27Var = (i & 2) != 0 ? null : j27Var;
        r0hVar2 = (i & 4) != 0 ? r0hVar : r0hVar2;
        ni1Var = (i & 8) != 0 ? null : ni1Var;
        this.q = r0hVar2;
        this.t = ni1Var;
        l42 l42Var = new l42();
        l42Var.v = r0hVar;
        l42Var.t = -1;
        l42Var.u = -1;
        this.u = l42Var;
        b4h b4hVar = r0hVar.t;
        List list = r0hVar.q;
        this.v = b4hVar != null ? new u5h(b4hVar.a, 2) : null;
        this.x = j27Var != null ? new j27(j27Var) : null;
        this.y = r0hVar.v;
        this.z = r0hVar.w;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            a40[] a40VarArr = new a40[size];
            for (int i2 = 0; i2 < size; i2++) {
                a40VarArr[i2] = (a40) list.get(i2);
            }
            h4aVar = new h4a(size, a40VarArr);
        }
        this.A = h4aVar;
    }

    public static void d(q0h q0hVar, int i, int i2, CharSequence charSequence, int i3, boolean z, int i4) {
        if ((i4 & 16) != 0) {
            i3 = charSequence.length();
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        l42 l42Var = q0hVar.u;
        if (i > i2) {
            m17.a("Expected start=" + i + " <= end=" + i2);
        }
        if (i3 < 0) {
            m17.a("Expected textStart=0 <= textEnd=" + i3);
        }
        int iU = zsk.u(i, 0, l42Var.length());
        int iU2 = zsk.u(i2, 0, l42Var.length());
        int iU3 = zsk.u(0, 0, charSequence.length());
        int iU4 = zsk.u(i3, 0, charSequence.length());
        q0hVar.b(iU, iU2, iU4 - iU3, z);
        q0hVar.u.a(iU, iU2, charSequence, iU3, iU4);
        q0hVar.f(null);
        q0hVar.B = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public static r0h h(q0h q0hVar, long j, h5h h5hVar, int i) {
        List list;
        if ((i & 1) != 0) {
            j = q0hVar.y;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            h5hVar = q0hVar.z;
        }
        h5h h5hVar2 = h5hVar;
        h4a h4aVar = q0hVar.A;
        if (h4aVar != null) {
            List listH = h4aVar.h();
            if (((g4a) listH).isEmpty()) {
                list = null;
            } else {
                list = listH;
            }
        } else {
            list = null;
        }
        return new r0h(q0hVar.u.toString(), j2, h5hVar2, null, list, null, a7e.U0(q0hVar), 8);
    }

    public final j27 a() {
        j27 j27Var = this.x;
        if (j27Var != null) {
            return j27Var;
        }
        j27 j27Var2 = new j27((j27) null);
        this.x = j27Var2;
        return j27Var2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            l42 l42Var = this.u;
            b(l42Var.length(), l42Var.length(), charSequence.length(), false);
            l42Var.a(l42Var.length(), l42Var.length(), charSequence, 0, charSequence.length());
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:198:0x0366  */
    /* JADX WARN: Code duplicated, block: B:200:0x0369  */
    /* JADX WARN: Code duplicated, block: B:209:0x0388  */
    /* JADX WARN: Code duplicated, block: B:216:0x0396  */
    /* JADX WARN: Code duplicated, block: B:218:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:219:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:242:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:248:0x0419  */
    /* JADX WARN: Code duplicated, block: B:250:0x0423 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:252:0x0430  */
    /* JADX WARN: Code duplicated, block: B:259:0x0446  */
    /* JADX WARN: Code duplicated, block: B:261:0x044a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x0472  */
    /* JADX WARN: Code duplicated, block: B:266:0x0479  */
    /* JADX WARN: Code duplicated, block: B:267:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0483  */
    /* JADX WARN: Code duplicated, block: B:275:0x049b A[LOOP:11: B:274:0x0499->B:275:0x049b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:322:0x03ef A[EDGE_INSN: B:322:0x03ef->B:240:0x03ef BREAK  A[LOOP:8: B:207:0x0385->B:325:0x0385, LOOP_LABEL: LOOP:8: B:207:0x0385->B:325:0x0385], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0386 A[SYNTHETIC] */
    public final void b(int i, int i2, int i3, boolean z) {
        int i4;
        long j;
        int i5;
        int i6;
        z2a z2aVarO;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iC;
        long jN;
        int i13;
        int i14;
        int iM0;
        int iM1;
        int i15;
        int iC2;
        long jF0;
        int iM2;
        int iK;
        char c;
        int i16;
        int iM3;
        j27 j27VarA = a();
        if (i != i2 || i3 != 0) {
            int iMin = Math.min(i, i2);
            int iMax = Math.max(i, i2);
            int i17 = i3 - (iMax - iMin);
            q32 q32Var = null;
            int i18 = 0;
            boolean z2 = false;
            while (true) {
                h4a h4aVar = (h4a) j27VarA.t;
                if (i18 >= h4aVar.u) {
                    break;
                }
                q32 q32Var2 = (q32) h4aVar.q[i18];
                int i19 = q32Var2.a;
                if ((iMin > i19 || i19 > iMax) && ((iMin > (i4 = q32Var2.b) || (i4 > iMax && i19 > iMin)) && (iMax > i4 || i19 > iMax))) {
                    if (i19 > iMax && !z2) {
                        j27VarA.i(q32Var, iMin, iMax, i17, z);
                        z2 = true;
                    }
                    if (z2) {
                        q32Var2.a += i17;
                        q32Var2.b += i17;
                    }
                    ((h4a) j27VarA.u).b(q32Var2);
                } else if (q32Var == null) {
                    q32Var = q32Var2;
                } else {
                    q32Var.b = q32Var2.b;
                    q32Var.d = q32Var2.d;
                    q32Var.e = q32Var.e || q32Var2.e;
                }
                i18++;
            }
            if (!z2) {
                j27VarA.i(q32Var, iMin, iMax, i17, z);
            }
            h4a h4aVar2 = (h4a) j27VarA.t;
            j27VarA.t = (h4a) j27VarA.u;
            j27VarA.u = h4aVar2;
            h4aVar2.i();
        }
        ni1 ni1Var = this.t;
        if (ni1Var != null) {
            ni1Var.e(i, i2, i3);
        }
        this.y = q6e.r(i, i2, i3, this.y);
        u5h u5hVar = this.v;
        if (u5hVar != null) {
            l47 l47Var = u5hVar.a;
            if (!u5hVar.d) {
                m17.c("This buffer is immutable");
            }
            int i20 = l47Var.c;
            e3a e3aVar = l47Var.b;
            if (i20 == 0) {
                return;
            }
            int i21 = i2 - i;
            int i22 = i3 - i21;
            if (i20 == 0 || u5hVar.c() >= i22) {
                j = 2147483647L;
            } else {
                int iC3 = (u5hVar.c() - i22) + 1000;
                int i23 = u5hVar.b;
                z2a z2aVarO2 = l47Var.o();
                int i24 = l47Var.c;
                j = 2147483647L;
                if (i24 != 0 && l47Var.i(i24) >= i23 && l47Var.j(l47Var.c) <= Integer.MAX_VALUE) {
                    int iK2 = l47Var.c;
                    loop0: while (true) {
                        char c2 = 0;
                        while (true) {
                            if (iK2 == 0) {
                                break loop0;
                            }
                            if (c2 == 0) {
                                if (l47Var.h(iK2) != 0 && l47Var.i(l47Var.h(iK2)) >= i23) {
                                    iK2 = l47Var.h(iK2);
                                    break;
                                }
                                c2 = 1;
                            } else if (c2 == 1) {
                                if (l47Var.m(iK2) <= Integer.MAX_VALUE && l47Var.g(iK2) >= i23) {
                                    z2aVarO2.a(iK2);
                                }
                                if (l47Var.l(iK2) != 0 && l47Var.i(l47Var.l(iK2)) >= i23 && l47Var.j(l47Var.l(iK2)) <= Integer.MAX_VALUE) {
                                    iK2 = l47Var.l(iK2);
                                    break;
                                }
                                c2 = 2;
                            } else if (c2 == 2) {
                                if (l47Var.k(iK2) != 0) {
                                    c2 = iK2 == l47Var.h(l47Var.k(iK2)) ? (char) 1 : (char) 2;
                                }
                                iK2 = l47Var.k(iK2);
                            }
                        }
                    }
                }
                int i25 = z2aVarO2.b;
                int i26 = i23;
                int i27 = 0;
                int i28 = 0;
                while (i28 < i25) {
                    int iC4 = z2aVarO2.c(i28);
                    long jN2 = l47Var.n(iC4);
                    int iM4 = gq4.m0(jN2) > u5hVar.b ? gq4.m0(jN2) + iC3 : gq4.m0(jN2);
                    int i29 = i25;
                    int i30 = (int) (jN2 & 2147483647L);
                    if (i30 > u5hVar.b) {
                        i30 += iC3;
                    }
                    int i31 = iC3;
                    long jF1 = gq4.f0(iM4, i30, gq4.k0(jN2), gq4.l0(jN2));
                    int iM = l47Var.m(iC4);
                    e3aVar.g(iC4 + 2, jF1);
                    l47Var.y(iC4);
                    int iM5 = gq4.m0(jF1);
                    if (iM5 >= ((int) (jF1 & 2147483647L))) {
                        l47Var.d(iC4);
                        l47Var.e(iC4);
                    } else if (iM5 < i26 || iM5 > Integer.MAX_VALUE || (iM5 != iM && iM < i23)) {
                        l47Var.d(iC4);
                        z2aVarO2.g(i27, z2aVarO2.c(i28));
                        i27++;
                    } else {
                        i26 = iM5;
                    }
                    i28++;
                    i25 = i29;
                    iC3 = i31;
                }
                int i32 = iC3;
                for (int i33 = 0; i33 < i27; i33++) {
                    int iC5 = z2aVarO2.c(i33);
                    l47Var.s(iC5, 0);
                    l47Var.u(iC5, l47Var.n(iC5));
                    l47Var.t(iC5, 0);
                    l47Var.w(iC5, 0);
                    l47Var.a(iC5);
                }
                z2aVarO2.b = 0;
                l47Var.c();
                u5hVar.c += i32;
            }
            int i34 = u5hVar.b;
            if (i >= i34) {
                i5 = i - i34;
                if (i5 != 0) {
                    int i35 = u5hVar.c;
                    i6 = i35 + i5;
                    z2aVarO = l47Var.o();
                    i7 = l47Var.c;
                    if (i7 != 0 && l47Var.i(i7) >= i35 && l47Var.j(l47Var.c) <= i6) {
                        iK = l47Var.c;
                        loop8: while (true) {
                            c = 0;
                            while (true) {
                                if (iK != 0) {
                                    break loop8;
                                }
                                if (c != 0) {
                                    if (l47Var.h(iK) == 0 && l47Var.i(l47Var.h(iK)) >= i35) {
                                        iK = l47Var.h(iK);
                                        break;
                                    }
                                    c = 1;
                                } else if (c != 1) {
                                    if (l47Var.m(iK) <= i6 && l47Var.g(iK) >= i35) {
                                        z2aVarO.a(iK);
                                    }
                                    if (l47Var.l(iK) == 0 && l47Var.i(l47Var.l(iK)) >= i35 && l47Var.j(l47Var.l(iK)) <= i6) {
                                        iK = l47Var.l(iK);
                                        break;
                                    }
                                    c = 2;
                                } else if (c != 2) {
                                    if (l47Var.k(iK) != 0) {
                                        if (iK == l47Var.h(l47Var.k(iK))) {
                                            c = 1;
                                        } else {
                                            c = 2;
                                        }
                                    }
                                    iK = l47Var.k(iK);
                                }
                            }
                        }
                    }
                    i8 = z2aVarO.b;
                    i9 = i35;
                    i10 = 0;
                    i11 = 0;
                    while (i10 < i8) {
                        iC = z2aVarO.c(i10);
                        jN = l47Var.n(iC);
                        if (gq4.m0(jN) == i6 || !gq4.k0(jN)) {
                            i13 = u5hVar.c;
                            i14 = i5;
                            iM0 = gq4.m0(jN);
                            if (i13 <= iM0 || iM0 >= i6) {
                                iM1 = gq4.m0(jN);
                            } else {
                                iM1 = gq4.m0(jN) - u5hVar.c();
                            }
                        } else {
                            iM1 = gq4.m0(jN) - u5hVar.c();
                            i14 = i5;
                        }
                        i15 = (int) (jN & j);
                        if (i15 == i6 || gq4.l0(jN)) {
                            if (u5hVar.c <= i15 && i15 < i6) {
                                iC2 = u5hVar.c();
                            }
                            jF0 = gq4.f0(iM1, i15, gq4.k0(jN), gq4.l0(jN));
                            int iM6 = l47Var.m(iC);
                            e3aVar.g(iC + 2, jF0);
                            l47Var.y(iC);
                            iM2 = gq4.m0(jF0);
                            if (iM2 >= ((int) (jF0 & j))) {
                                l47Var.d(iC);
                                l47Var.e(iC);
                            } else if (iM2 >= i9 || iM2 > i6 || (iM2 != iM6 && iM6 < i35)) {
                                l47Var.d(iC);
                                z2aVarO.g(i11, z2aVarO.c(i10));
                                i11++;
                            } else {
                                i9 = iM2;
                            }
                            i10++;
                            i5 = i14;
                        } else {
                            iC2 = u5hVar.c();
                        }
                        i15 -= iC2;
                        jF0 = gq4.f0(iM1, i15, gq4.k0(jN), gq4.l0(jN));
                        int iM7 = l47Var.m(iC);
                        e3aVar.g(iC + 2, jF0);
                        l47Var.y(iC);
                        iM2 = gq4.m0(jF0);
                        if (iM2 >= ((int) (jF0 & j))) {
                            l47Var.d(iC);
                            l47Var.e(iC);
                        } else if (iM2 >= i9) {
                            l47Var.d(iC);
                            z2aVarO.g(i11, z2aVarO.c(i10));
                            i11++;
                        } else {
                            l47Var.d(iC);
                            z2aVarO.g(i11, z2aVarO.c(i10));
                            i11++;
                        }
                        i10++;
                        i5 = i14;
                    }
                    int i36 = i5;
                    for (i12 = 0; i12 < i11; i12++) {
                        int iC6 = z2aVarO.c(i12);
                        l47Var.s(iC6, 0);
                        l47Var.u(iC6, l47Var.n(iC6));
                        l47Var.t(iC6, 0);
                        l47Var.w(iC6, 0);
                        l47Var.a(iC6);
                    }
                    z2aVarO.b = 0;
                    l47Var.c();
                    u5hVar.b += i36;
                    u5hVar.c += i36;
                }
                u5hVar.a(i21);
            } else if (i2 <= i34) {
                int i37 = i34 - i2;
                if (i37 != 0) {
                    int i38 = i34 - i37;
                    z2a z2aVarO3 = l47Var.o();
                    int i39 = l47Var.c;
                    if (i39 != 0 && l47Var.i(i39) >= i38 && l47Var.j(l47Var.c) <= i34) {
                        int iK3 = l47Var.c;
                        loop4: while (true) {
                            char c3 = 0;
                            while (true) {
                                if (iK3 == 0) {
                                    break loop4;
                                }
                                if (c3 == 0) {
                                    if (l47Var.h(iK3) != 0 && l47Var.i(l47Var.h(iK3)) >= i38) {
                                        iK3 = l47Var.h(iK3);
                                        break;
                                    }
                                    c3 = 1;
                                } else if (c3 == 1) {
                                    if (l47Var.m(iK3) <= i34 && l47Var.g(iK3) >= i38) {
                                        z2aVarO3.a(iK3);
                                    }
                                    if (l47Var.l(iK3) != 0 && l47Var.i(l47Var.l(iK3)) >= i38 && l47Var.j(l47Var.l(iK3)) <= i34) {
                                        iK3 = l47Var.l(iK3);
                                        break;
                                    }
                                    c3 = 2;
                                } else if (c3 == 2) {
                                    if (l47Var.k(iK3) != 0) {
                                        c3 = iK3 == l47Var.h(l47Var.k(iK3)) ? (char) 1 : (char) 2;
                                    }
                                    iK3 = l47Var.k(iK3);
                                }
                            }
                        }
                    }
                    int i40 = z2aVarO3.b;
                    int i41 = i38;
                    int i42 = 0;
                    int i43 = 0;
                    while (i42 < i40) {
                        int iC7 = z2aVarO3.c(i42);
                        long jN3 = l47Var.n(iC7);
                        if (gq4.m0(jN3) == i38 && gq4.k0(jN3)) {
                            iM3 = gq4.m0(jN3);
                            i16 = i37;
                        } else {
                            int i44 = u5hVar.b;
                            i16 = i37;
                            int iM8 = gq4.m0(jN3);
                            iM3 = (i38 > iM8 || iM8 > i44) ? gq4.m0(jN3) : u5hVar.c() + gq4.m0(jN3);
                        }
                        int iC8 = (int) (jN3 & j);
                        if (iC8 != i38 || gq4.l0(jN3)) {
                            int i45 = u5hVar.b;
                            if (i38 <= iC8 && iC8 <= i45) {
                                iC8 += u5hVar.c();
                            }
                        }
                        long jF2 = gq4.f0(iM3, iC8, gq4.k0(jN3), gq4.l0(jN3));
                        int iM9 = l47Var.m(iC7);
                        e3aVar.g(iC7 + 2, jF2);
                        l47Var.y(iC7);
                        int iM10 = gq4.m0(jF2);
                        if (iM10 >= ((int) (jF2 & j))) {
                            l47Var.d(iC7);
                            l47Var.e(iC7);
                        } else if (iM10 < i41 || iM10 > i34 || (iM10 != iM9 && iM9 < i38)) {
                            l47Var.d(iC7);
                            z2aVarO3.g(i43, z2aVarO3.c(i42));
                            i43++;
                        } else {
                            i41 = iM10;
                        }
                        i42++;
                        i37 = i16;
                    }
                    int i46 = i37;
                    for (int i47 = 0; i47 < i43; i47++) {
                        int iC9 = z2aVarO3.c(i47);
                        l47Var.s(iC9, 0);
                        l47Var.u(iC9, l47Var.n(iC9));
                        l47Var.t(iC9, 0);
                        l47Var.w(iC9, 0);
                        l47Var.a(iC9);
                    }
                    z2aVarO3.b = 0;
                    l47Var.c();
                    u5hVar.b -= i46;
                    u5hVar.c -= i46;
                }
                u5hVar.b(i21);
            } else if (i2 >= i34) {
                u5hVar.b(i34 - i);
                u5hVar.a(i2 - i34);
            } else {
                i5 = i - i34;
                if (i5 != 0) {
                    int i310 = u5hVar.c;
                    i6 = i310 + i5;
                    z2aVarO = l47Var.o();
                    i7 = l47Var.c;
                    if (i7 != 0) {
                        iK = l47Var.c;
                        loop8: while (true) {
                            c = 0;
                            while (true) {
                                if (iK != 0) {
                                    break loop8;
                                    break loop8;
                                }
                                if (c != 0) {
                                    if (l47Var.h(iK) == 0) {
                                    }
                                    c = 1;
                                } else if (c != 1) {
                                    if (l47Var.m(iK) <= i6) {
                                        z2aVarO.a(iK);
                                    }
                                    if (l47Var.l(iK) == 0) {
                                    }
                                    c = 2;
                                } else if (c != 2) {
                                    if (l47Var.k(iK) != 0) {
                                        if (iK == l47Var.h(l47Var.k(iK))) {
                                            c = 1;
                                        } else {
                                            c = 2;
                                        }
                                    }
                                    iK = l47Var.k(iK);
                                }
                            }
                        }
                    }
                    i8 = z2aVarO.b;
                    i9 = i310;
                    i10 = 0;
                    i11 = 0;
                    while (i10 < i8) {
                        iC = z2aVarO.c(i10);
                        jN = l47Var.n(iC);
                        if (gq4.m0(jN) == i6) {
                            i13 = u5hVar.c;
                            i14 = i5;
                            iM0 = gq4.m0(jN);
                            if (i13 <= iM0) {
                                iM1 = gq4.m0(jN);
                            } else {
                                iM1 = gq4.m0(jN);
                            }
                        } else {
                            i13 = u5hVar.c;
                            i14 = i5;
                            iM0 = gq4.m0(jN);
                            if (i13 <= iM0) {
                                iM1 = gq4.m0(jN);
                            } else {
                                iM1 = gq4.m0(jN);
                            }
                        }
                        i15 = (int) (jN & j);
                        if (i15 == i6) {
                            if (u5hVar.c <= i15) {
                                iC2 = u5hVar.c();
                                i15 -= iC2;
                            }
                        } else if (u5hVar.c <= i15) {
                            iC2 = u5hVar.c();
                            i15 -= iC2;
                        }
                        jF0 = gq4.f0(iM1, i15, gq4.k0(jN), gq4.l0(jN));
                        int iM11 = l47Var.m(iC);
                        e3aVar.g(iC + 2, jF0);
                        l47Var.y(iC);
                        iM2 = gq4.m0(jF0);
                        if (iM2 >= ((int) (jF0 & j))) {
                            l47Var.d(iC);
                            l47Var.e(iC);
                        } else if (iM2 >= i9) {
                            l47Var.d(iC);
                            z2aVarO.g(i11, z2aVarO.c(i10));
                            i11++;
                        } else {
                            l47Var.d(iC);
                            z2aVarO.g(i11, z2aVarO.c(i10));
                            i11++;
                        }
                        i10++;
                        i5 = i14;
                    }
                    int i311 = i5;
                    while (i12 < i11) {
                        int iC10 = z2aVarO.c(i12);
                        l47Var.s(iC10, 0);
                        l47Var.u(iC10, l47Var.n(iC10));
                        l47Var.t(iC10, 0);
                        l47Var.w(iC10, 0);
                        l47Var.a(iC10);
                    }
                    z2aVarO.b = 0;
                    l47Var.c();
                    u5hVar.b += i311;
                    u5hVar.c += i311;
                }
                u5hVar.a(i21);
            }
            u5hVar.b += i3;
        }
    }

    public final void c(int i, int i2, CharSequence charSequence) {
        d(this, i, i2, charSequence, charSequence.length(), false, 32);
    }

    public final void e(int i, int i2, List list) {
        l42 l42Var = this.u;
        if (i < 0 || i > l42Var.length()) {
            ds.l(bjb.i(i, l42Var.length(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > l42Var.length()) {
            ds.l(bjb.i(i2, l42Var.length(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i >= i2) {
            ds.i(bjb.i(i, i2, "Do not set reversed or empty range: ", " > "));
            return;
        }
        f(new h5h(ual.c(i, i2)));
        h4a h4aVar = this.A;
        if (h4aVar != null) {
            h4aVar.i();
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.A == null) {
            this.A = new h4a(0, new a40[16]);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            a40 a40Var = (a40) list.get(i3);
            h4a h4aVar2 = this.A;
            if (h4aVar2 != null) {
                h4aVar2.b(a40.a(a40Var, null, a40Var.b + i, a40Var.c + i, 9));
            }
        }
    }

    public final void f(h5h h5hVar) {
        if (h5hVar != null && !h5h.d(h5hVar.a)) {
            this.z = h5hVar;
            return;
        }
        this.z = null;
        h4a h4aVar = this.A;
        if (h4aVar != null) {
            h4aVar.i();
        }
    }

    public final void g(long j) {
        long jC = ual.c(0, this.u.length());
        if (!h5h.a(jC, j)) {
            m17.a("Expected " + h5h.i(j) + " to be in " + h5h.i(jC));
        }
        this.y = j;
        this.B = null;
    }

    public final String toString() {
        return this.u.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        l42 l42Var = this.u;
        b(l42Var.length(), l42Var.length(), 1, false);
        int length = l42Var.length();
        int length2 = l42Var.length();
        String strValueOf = String.valueOf(c);
        l42Var.a(length, length2, strValueOf, 0, strValueOf.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            l42 l42Var = this.u;
            b(l42Var.length(), l42Var.length(), i2 - i, false);
            int length = l42Var.length();
            int length2 = l42Var.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            l42Var.a(length, length2, charSequenceSubSequence, 0, charSequenceSubSequence.length());
        }
        return this;
    }
}
