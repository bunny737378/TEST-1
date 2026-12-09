package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class eii {
    public static final eii e = new eii(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final hi2 c;
    public Object[] d;

    public eii(int i, int i2, Object[] objArr, hi2 hi2Var) {
        this.a = i;
        this.b = i2;
        this.c = hi2Var;
        this.d = objArr;
    }

    public static eii k(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, hi2 hi2Var) {
        if (i3 > 30) {
            return new eii(0, 0, new Object[]{obj, obj2, obj3, obj4}, hi2Var);
        }
        int iT = dtk.t(i, i3);
        int iT2 = dtk.t(i2, i3);
        if (iT != iT2) {
            return new eii((1 << iT) | (1 << iT2), 0, iT < iT2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, hi2Var);
        }
        return new eii(0, 1 << iT, new Object[]{k(i, obj, obj2, i2, obj3, obj4, i3 + 5, hi2Var)}, hi2Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, hi2 hi2Var) {
        Object obj3 = this.d[i];
        eii eiiVarK = k(obj3 != null ? obj3.hashCode() : 0, obj3, y(i), i3, obj, obj2, i4 + 5, hi2Var);
        int iU = u(i2);
        int i5 = iU + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        ze0.D0(0, i, 6, objArr, objArr2);
        ze0.z0(i, i + 2, i5, objArr, objArr2);
        objArr2[iU - 1] = eiiVarK;
        ze0.z0(iU, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount << 1; i < length; i++) {
            iBitCount += t(i).b();
        }
        return iBitCount;
    }

    public final int c(Object obj) {
        int i = 0;
        int iD = ul8.D(0, this.d.length - 1, 2);
        if (iD >= 0) {
            while (!e77.i(obj, this.d[i])) {
                if (i != iD) {
                    i += 2;
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iT = 1 << dtk.t(i, i2);
        if (i(iT)) {
            return e77.i(obj, this.d[f(iT)]);
        }
        if (!j(iT)) {
            return false;
        }
        eii eiiVarT = t(u(iT));
        if (i2 == 30) {
            return eiiVarT.c(obj) != -1;
        }
        return eiiVarT.d(i, i2 + 5, obj);
    }

    public final boolean e(eii eiiVar) {
        if (this == eiiVar) {
            return true;
        }
        if (this.b == eiiVar.b && this.a == eiiVar.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == eiiVar.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) << 1;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd A[LOOP:2: B:38:0x00ad->B:41:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1 A[EDGE_INSN: B:54:0x00c1->B:43:0x00c1 BREAK  A[LOOP:1: B:31:0x0084->B:36:0x00a8], SYNTHETIC] */
    public final boolean g(eii eiiVar, ut5 ut5Var) {
        int i;
        int length;
        Object objY;
        int iC;
        eiiVar.getClass();
        if (this != eiiVar) {
            int i2 = this.a;
            if (i2 == eiiVar.a && (i = this.b) == eiiVar.b) {
                if (i2 != 0 || i != 0) {
                    int iBitCount = Integer.bitCount(i2) << 1;
                    s47 s47VarY = zsk.Y(zsk.b0(0, iBitCount), 2);
                    int i3 = s47VarY.q;
                    int i4 = s47VarY.t;
                    int i5 = s47VarY.u;
                    if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                        while (e77.i(this.d[i3], eiiVar.d[i3]) && ((Boolean) ut5Var.p(y(i3), eiiVar.y(i3))).booleanValue()) {
                            if (i3 == i4) {
                                length = this.d.length;
                                while (iBitCount < length) {
                                    if (t(iBitCount).g(eiiVar.t(iBitCount), ut5Var)) {
                                        break;
                                        break;
                                    }
                                    iBitCount++;
                                }
                            } else {
                                i3 += i5;
                            }
                        }
                    } else {
                        length = this.d.length;
                        while (iBitCount < length) {
                            if (t(iBitCount).g(eiiVar.t(iBitCount), ut5Var)) {
                                break;
                            }
                            iBitCount++;
                        }
                    }
                } else {
                    Object[] objArr = this.d;
                    if (objArr.length == eiiVar.d.length) {
                        Iterable iterableY = zsk.Y(new u47(0, objArr.length - 1, 1), 2);
                        if (!(iterableY instanceof Collection) || !((Collection) iterableY).isEmpty()) {
                            Iterator it = iterableY.iterator();
                            do {
                                t47 t47Var = (t47) it;
                                if (t47Var.u) {
                                    int iNextInt = t47Var.nextInt();
                                    Object obj = eiiVar.d[iNextInt];
                                    objY = eiiVar.y(iNextInt);
                                    iC = c(obj);
                                }
                            } while (iC != -1 ? ((Boolean) ut5Var.p(y(iC), objY)).booleanValue() : false);
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final Object h(int i, int i2, Object obj) {
        int iT = 1 << dtk.t(i, i2);
        if (i(iT)) {
            int iF = f(iT);
            if (e77.i(obj, this.d[iF])) {
                return y(iF);
            }
            return null;
        }
        if (!j(iT)) {
            return null;
        }
        eii eiiVarT = t(u(iT));
        if (i2 != 30) {
            return eiiVarT.h(i, i2 + 5, obj);
        }
        int iC = eiiVarT.c(obj);
        if (iC != -1) {
            return eiiVarT.y(iC);
        }
        return null;
    }

    public final boolean i(int i) {
        return (this.a & i) != 0;
    }

    public final boolean j(int i) {
        return (this.b & i) != 0;
    }

    public final eii l(Object obj, Object obj2, bdb bdbVar) {
        int iC = c(obj);
        if (iC == -1) {
            bdbVar.h(bdbVar.y + 1);
            return new eii(0, 0, dtk.u(this.d, 0, obj, obj2), bdbVar.t);
        }
        bdbVar.v = y(iC);
        if (y(iC) == obj2) {
            return this;
        }
        if (this.c == bdbVar.t) {
            this.d[iC + 1] = obj2;
            return this;
        }
        bdbVar.w++;
        Object[] objArr = this.d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[iC + 1] = obj2;
        return new eii(0, 0, objArrCopyOf, bdbVar.t);
    }

    public final eii m(int i, bdb bdbVar) {
        bdbVar.h(bdbVar.y - 1);
        bdbVar.v = y(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != bdbVar.t) {
            return new eii(0, 0, dtk.A(i, objArr), bdbVar.t);
        }
        this.d = dtk.A(i, objArr);
        return this;
    }

    public final eii n(int i, Object obj, Object obj2, int i2, bdb bdbVar) {
        int iT = 1 << dtk.t(i, i2);
        boolean zI = i(iT);
        hi2 hi2Var = this.c;
        if (zI) {
            int iF = f(iT);
            if (!e77.i(obj, this.d[iF])) {
                bdbVar.h(bdbVar.y + 1);
                hi2 hi2Var2 = bdbVar.t;
                if (hi2Var != hi2Var2) {
                    return new eii(this.a ^ iT, this.b | iT, a(iF, iT, i, obj, obj2, i2, hi2Var2), hi2Var2);
                }
                this.d = a(iF, iT, i, obj, obj2, i2, hi2Var2);
                this.a ^= iT;
                this.b |= iT;
                return this;
            }
            bdbVar.v = y(iF);
            if (y(iF) != obj2) {
                if (hi2Var == bdbVar.t) {
                    this.d[iF + 1] = obj2;
                    return this;
                }
                bdbVar.w++;
                Object[] objArr = this.d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                objArrCopyOf[iF + 1] = obj2;
                return new eii(this.a, this.b, objArrCopyOf, bdbVar.t);
            }
        } else {
            if (!j(iT)) {
                bdbVar.h(bdbVar.y + 1);
                hi2 hi2Var3 = bdbVar.t;
                int iF2 = f(iT);
                Object[] objArr2 = this.d;
                if (hi2Var != hi2Var3) {
                    return new eii(this.a | iT, this.b, dtk.u(objArr2, iF2, obj, obj2), hi2Var3);
                }
                this.d = dtk.u(objArr2, iF2, obj, obj2);
                this.a |= iT;
                return this;
            }
            int iU = u(iT);
            eii eiiVarT = t(iU);
            eii eiiVarL = i2 == 30 ? eiiVarT.l(obj, obj2, bdbVar) : eiiVarT.n(i, obj, obj2, i2 + 5, bdbVar);
            if (eiiVarT != eiiVarL) {
                return x(iU, iT, eiiVarL, bdbVar.t);
            }
        }
        return this;
    }

    public final eii o(eii eiiVar, int i, u04 u04Var, bdb bdbVar) {
        Object[] objArr;
        int i2;
        eii eiiVarK;
        int i3;
        boolean z;
        int i4;
        eiiVar.getClass();
        if (this == eiiVar) {
            u04Var.b(b());
            return this;
        }
        int i5 = 1;
        if (i > 30) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + eiiVar.d.length);
            int length = this.d.length;
            int iD = ul8.D(0, eiiVar.d.length - 1, 2);
            if (iD >= 0) {
                int i6 = 0;
                i3 = 0;
                z = true;
                while (true) {
                    int iC = c(eiiVar.d[i6]);
                    if (iC == -1) {
                        Object[] objArr3 = eiiVar.d;
                        objArrCopyOf[length] = objArr3[i6];
                        objArrCopyOf[length + 1] = objArr3[i6 + 1];
                        length += 2;
                        i4 = i5;
                    } else {
                        u04Var.c(u04Var.a() + i5);
                        Object obj = objArrCopyOf[iC];
                        Object[] objArr4 = eiiVar.d;
                        i4 = i5;
                        if (obj != objArr4[i6]) {
                            z = false;
                        }
                        int i7 = iC + 1;
                        Object obj2 = objArrCopyOf[i7];
                        Object obj3 = objArr4[i6 + 1];
                        if (obj2 != obj3) {
                            objArrCopyOf[i7] = obj3;
                            i3 = i4;
                        }
                    }
                    if (i6 == iD) {
                        break;
                    }
                    i6 += 2;
                    i5 = i4;
                }
            } else {
                i3 = 0;
                z = true;
            }
            if (i3 != 0) {
                bdbVar.w++;
            }
            if (length != this.d.length || i3 != 0) {
                if (length != eiiVar.d.length || !z) {
                    return length == objArrCopyOf.length ? new eii(0, 0, objArrCopyOf, bdbVar.t) : new eii(0, 0, Arrays.copyOf(objArrCopyOf, length), bdbVar.t);
                }
            }
            return this;
        }
        int i8 = this.b | eiiVar.b;
        int i9 = this.a;
        int i10 = eiiVar.a;
        int i11 = (i9 ^ i10) & (~i8);
        int i12 = i9 & i10;
        int i13 = i11;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            if (e77.i(this.d[f(iLowestOneBit)], eiiVar.d[eiiVar.f(iLowestOneBit)])) {
                i13 |= iLowestOneBit;
            } else {
                i8 |= iLowestOneBit;
            }
            i12 ^= iLowestOneBit;
        }
        if ((i8 & i13) != 0) {
            ds.r("Check failed.");
            return null;
        }
        eii eiiVar2 = (e77.i(this.c, bdbVar.t) && this.a == i13 && this.b == i8) ? this : new eii(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) << 1)], null);
        int i14 = 0;
        for (int i15 = i8; i15 != 0; i15 ^= i2) {
            int iLowestOneBit2 = Integer.lowestOneBit(i15);
            Object[] objArr5 = eiiVar2.d;
            int length2 = (objArr5.length - 1) - i14;
            if (j(iLowestOneBit2)) {
                eiiVarK = t(u(iLowestOneBit2));
                if (eiiVar.j(iLowestOneBit2)) {
                    eiiVarK = eiiVarK.o(eiiVar.t(eiiVar.u(iLowestOneBit2)), i + 5, u04Var, bdbVar);
                    objArr5 = objArr5;
                    i2 = iLowestOneBit2;
                } else if (eiiVar.i(iLowestOneBit2)) {
                    int iF = eiiVar.f(iLowestOneBit2);
                    Object obj4 = eiiVar.d[iF];
                    Object objY = eiiVar.y(iF);
                    int i16 = bdbVar.y;
                    if (i == 30) {
                        eiiVarK = eiiVarK.l(obj4, objY, bdbVar);
                        i2 = iLowestOneBit2;
                    } else {
                        i2 = iLowestOneBit2;
                        eiiVarK = eiiVarK.n(obj4 != null ? obj4.hashCode() : 0, obj4, objY, i + 5, bdbVar);
                    }
                    if (bdbVar.y == i16) {
                        u04Var.c(u04Var.a() + 1);
                    }
                } else {
                    i2 = iLowestOneBit2;
                    objArr5 = objArr5;
                }
            } else {
                i2 = iLowestOneBit2;
                objArr5 = objArr5;
                if (eiiVar.j(i2)) {
                    eii eiiVarT = eiiVar.t(eiiVar.u(i2));
                    if (i(i2)) {
                        int iF2 = f(i2);
                        Object obj5 = this.d[iF2];
                        if (i == 30 ? eiiVarT.c(obj5) != -1 : eiiVarT.d(obj5 != null ? obj5.hashCode() : 0, i + 5, obj5)) {
                            u04Var.c(u04Var.a() + 1);
                            eiiVarK = eiiVarT;
                        } else {
                            Object objY2 = y(iF2);
                            eiiVarK = i == 30 ? eiiVarT.l(obj5, objY2, bdbVar) : eiiVarT.n(obj5 != null ? obj5.hashCode() : 0, obj5, objY2, i + 5, bdbVar);
                        }
                    } else {
                        eiiVarK = eiiVarT;
                    }
                } else {
                    int iF3 = f(i2);
                    Object obj6 = this.d[iF3];
                    Object objY3 = y(iF3);
                    int iF4 = eiiVar.f(i2);
                    Object obj7 = eiiVar.d[iF4];
                    eiiVarK = k(obj6 != null ? obj6.hashCode() : 0, obj6, objY3, obj7 != null ? obj7.hashCode() : 0, obj7, eiiVar.y(iF4), i + 5, bdbVar.t);
                }
            }
            objArr5[length2] = eiiVarK;
            i14++;
        }
        int i17 = 0;
        while (i13 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i13);
            int i18 = i17 << 1;
            if (eiiVar.i(iLowestOneBit3)) {
                int iF5 = eiiVar.f(iLowestOneBit3);
                Object objY4 = eiiVar.y(iF5);
                if (i(iLowestOneBit3)) {
                    int iF6 = f(iLowestOneBit3);
                    u04Var.c(u04Var.a() + 1);
                    if (eiiVar2 != this && y(iF6) != objY4) {
                        bdbVar.w++;
                    }
                    objArr = eiiVar2.d;
                    objArr[i18] = this.d[iF6];
                } else {
                    objArr = eiiVar2.d;
                    objArr[i18] = eiiVar.d[iF5];
                }
                objArr[i18 + 1] = objY4;
            } else {
                int iF7 = f(iLowestOneBit3);
                Object[] objArr6 = eiiVar2.d;
                objArr6[i18] = this.d[iF7];
                objArr6[i18 + 1] = y(iF7);
            }
            i17++;
            i13 ^= iLowestOneBit3;
        }
        if (!e(eiiVar2)) {
            return eiiVar.e(eiiVar2) ? eiiVar : eiiVar2;
        }
        return this;
    }

    public final eii p(int i, Object obj, int i2, bdb bdbVar) {
        eii eiiVarP;
        int iT = 1 << dtk.t(i, i2);
        if (i(iT)) {
            int iF = f(iT);
            if (e77.i(obj, this.d[iF])) {
                return r(iF, iT, bdbVar);
            }
        } else if (j(iT)) {
            int iU = u(iT);
            eii eiiVarT = t(iU);
            if (i2 == 30) {
                int iC = eiiVarT.c(obj);
                eiiVarP = iC != -1 ? eiiVarT.m(iC, bdbVar) : eiiVarT;
            } else {
                eiiVarP = eiiVarT.p(i, obj, i2 + 5, bdbVar);
            }
            return s(eiiVarT, eiiVarP, iU, iT, bdbVar.t);
        }
        return this;
    }

    public final eii q(int i, Object obj, Object obj2, int i2, bdb bdbVar) {
        bdb bdbVar2;
        eii eiiVarQ;
        int iT = 1 << dtk.t(i, i2);
        if (i(iT)) {
            int iF = f(iT);
            return (e77.i(obj, this.d[iF]) && e77.i(obj2, y(iF))) ? r(iF, iT, bdbVar) : this;
        }
        if (!j(iT)) {
            return this;
        }
        int iU = u(iT);
        eii eiiVarT = t(iU);
        if (i2 == 30) {
            int iC = eiiVarT.c(obj);
            eiiVarQ = (iC == -1 || !e77.i(obj2, eiiVarT.y(iC))) ? eiiVarT : eiiVarT.m(iC, bdbVar);
            bdbVar2 = bdbVar;
        } else {
            bdbVar2 = bdbVar;
            eiiVarQ = eiiVarT.q(i, obj, obj2, i2 + 5, bdbVar2);
        }
        return s(eiiVarT, eiiVarQ, iU, iT, bdbVar2.t);
    }

    public final eii r(int i, int i2, bdb bdbVar) {
        bdbVar.h(bdbVar.y - 1);
        bdbVar.v = y(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != bdbVar.t) {
            return new eii(this.a ^ i2, this.b, dtk.A(i, objArr), bdbVar.t);
        }
        this.d = dtk.A(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final eii s(eii eiiVar, eii eiiVar2, int i, int i2, hi2 hi2Var) {
        if (eiiVar2 != null) {
            return (eiiVar2 != eiiVar || (eiiVar2.d.length == 2 && eiiVar2.b == 0)) ? x(i, i2, eiiVar2, hi2Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.c != hi2Var) {
            return new eii(this.a, this.b ^ i2, dtk.B(i, objArr), hi2Var);
        }
        this.d = dtk.B(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final eii t(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (eii) obj;
    }

    public final int u(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
    
        if (r13 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ac, code lost:
    
        if (r13 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
    
        r13.b = x(r11, r4, (defpackage.eii) r13.b, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.b13 v(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eii.v(int, int, java.lang.Object, java.lang.Object):b13");
    }

    public final eii w(int i, int i2, Object obj) {
        eii eiiVarW;
        int iT = 1 << dtk.t(i, i2);
        if (i(iT)) {
            int iF = f(iT);
            if (!e77.i(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length == 2) {
                return null;
            }
            return new eii(this.a ^ iT, this.b, dtk.A(iF, objArr), null);
        }
        if (!j(iT)) {
            return this;
        }
        int iU = u(iT);
        eii eiiVarT = t(iU);
        if (i2 == 30) {
            int iC = eiiVarT.c(obj);
            if (iC != -1) {
                Object[] objArr2 = eiiVarT.d;
                eiiVarW = objArr2.length == 2 ? null : new eii(0, 0, dtk.A(iC, objArr2), null);
            } else {
                eiiVarW = eiiVarT;
            }
        } else {
            eiiVarW = eiiVarT.w(i, i2 + 5, obj);
        }
        if (eiiVarW != null) {
            return eiiVarT != eiiVarW ? x(iU, iT, eiiVarW, null) : this;
        }
        Object[] objArr3 = this.d;
        if (objArr3.length == 1) {
            return null;
        }
        return new eii(this.a, this.b ^ iT, dtk.B(iU, objArr3), null);
    }

    public final eii x(int i, int i2, eii eiiVar, hi2 hi2Var) {
        if (eiiVar.d.length != 2 || eiiVar.b != 0) {
            if (hi2Var != null && this.c == hi2Var) {
                this.d[i] = eiiVar;
                return this;
            }
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[i] = eiiVar;
            return new eii(this.a, this.b, objArrCopyOf, hi2Var);
        }
        if (this.d.length == 1) {
            eiiVar.a = this.b;
            return eiiVar;
        }
        int iF = f(i2);
        Object[] objArr2 = this.d;
        Object[] objArr3 = eiiVar.d;
        Object obj = objArr3[0];
        Object obj2 = objArr3[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length + 1);
        ze0.z0(i + 2, i + 1, objArr2.length, objArrCopyOf2, objArrCopyOf2);
        ze0.z0(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new eii(this.a ^ i2, this.b ^ i2, objArrCopyOf2, hi2Var);
    }

    public final Object y(int i) {
        return this.d[i + 1];
    }
}
