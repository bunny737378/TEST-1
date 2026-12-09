package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class fii {
    public static final fii e = new fii(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final xw2 c;
    public Object[] d;

    public fii(int i, int i2, Object[] objArr, xw2 xw2Var) {
        this.a = i;
        this.b = i2;
        this.c = xw2Var;
        this.d = objArr;
    }

    public static fii j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, xw2 xw2Var) {
        if (i3 > 30) {
            return new fii(0, 0, new Object[]{obj, obj2, obj3, obj4}, xw2Var);
        }
        int iV = nal.v(i, i3);
        int iV2 = nal.v(i2, i3);
        if (iV != iV2) {
            return new fii((1 << iV) | (1 << iV2), 0, iV < iV2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, xw2Var);
        }
        return new fii(0, 1 << iV, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, xw2Var)}, xw2Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, xw2 xw2Var) {
        Object obj3 = this.d[i];
        fii fiiVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, xw2Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        ze0.D0(0, i, 6, objArr, objArr2);
        ze0.z0(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = fiiVarJ;
        ze0.z0(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount << 1; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        s47 s47VarY = zsk.Y(zsk.b0(0, this.d.length), 2);
        int i = s47VarY.q;
        int i2 = s47VarY.t;
        int i3 = s47VarY.u;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!e77.i(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iV = 1 << nal.v(i, i2);
        if (h(iV)) {
            return e77.i(obj, this.d[f(iV)]);
        }
        if (!i(iV)) {
            return false;
        }
        fii fiiVarS = s(t(iV));
        return i2 == 30 ? fiiVarS.c(obj) : fiiVarS.d(i, i2 + 5, obj);
    }

    public final boolean e(fii fiiVar) {
        if (this == fiiVar) {
            return true;
        }
        if (this.b == fiiVar.b && this.a == fiiVar.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == fiiVar.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) << 1;
    }

    public final Object g(int i, int i2, Object obj) {
        int iV = 1 << nal.v(i, i2);
        if (h(iV)) {
            int iF = f(iV);
            if (e77.i(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iV)) {
            return null;
        }
        fii fiiVarS = s(t(iV));
        if (i2 != 30) {
            return fiiVarS.g(i, i2 + 5, obj);
        }
        s47 s47VarY = zsk.Y(zsk.b0(0, fiiVarS.d.length), 2);
        int i3 = s47VarY.q;
        int i4 = s47VarY.t;
        int i5 = s47VarY.u;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!e77.i(obj, fiiVarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return fiiVarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final fii k(int i, cdb cdbVar) {
        cdbVar.h(cdbVar.x - 1);
        cdbVar.v = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != cdbVar.t) {
            return new fii(0, 0, nal.G(i, objArr), cdbVar.t);
        }
        this.d = nal.G(i, objArr);
        return this;
    }

    public final fii l(int i, Object obj, Object obj2, int i2, cdb cdbVar) {
        cdb cdbVar2;
        fii fiiVarL;
        int iV = 1 << nal.v(i, i2);
        boolean zH = h(iV);
        xw2 xw2Var = this.c;
        if (zH) {
            int iF = f(iV);
            if (!e77.i(obj, this.d[iF])) {
                cdbVar.h(cdbVar.x + 1);
                xw2 xw2Var2 = cdbVar.t;
                if (xw2Var != xw2Var2) {
                    return new fii(this.a ^ iV, this.b | iV, a(iF, iV, i, obj, obj2, i2, xw2Var2), xw2Var2);
                }
                this.d = a(iF, iV, i, obj, obj2, i2, xw2Var2);
                this.a ^= iV;
                this.b |= iV;
                return this;
            }
            cdbVar.v = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (xw2Var == cdbVar.t) {
                this.d[iF + 1] = obj2;
                return this;
            }
            cdbVar.w++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new fii(this.a, this.b, objArrCopyOf, cdbVar.t);
        }
        if (!i(iV)) {
            cdbVar.h(cdbVar.x + 1);
            xw2 xw2Var3 = cdbVar.t;
            int iF2 = f(iV);
            Object[] objArr2 = this.d;
            if (xw2Var != xw2Var3) {
                return new fii(this.a | iV, this.b, nal.w(objArr2, iF2, obj, obj2), xw2Var3);
            }
            this.d = nal.w(objArr2, iF2, obj, obj2);
            this.a |= iV;
            return this;
        }
        int iT = t(iV);
        fii fiiVarS = s(iT);
        if (i2 == 30) {
            s47 s47VarY = zsk.Y(zsk.b0(0, fiiVarS.d.length), 2);
            int i3 = s47VarY.q;
            int i4 = s47VarY.t;
            int i5 = s47VarY.u;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!e77.i(obj, fiiVarS.d[i3])) {
                        if (i3 == i4) {
                            cdbVar.h(cdbVar.x + 1);
                            fiiVarL = new fii(0, 0, nal.w(fiiVarS.d, 0, obj, obj2), cdbVar.t);
                            break;
                        }
                        i3 += i5;
                    } else {
                        cdbVar.v = fiiVarS.x(i3);
                        if (fiiVarS.c != cdbVar.t) {
                            cdbVar.w++;
                            Object[] objArr3 = fiiVarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            fiiVarL = new fii(0, 0, objArrCopyOf2, cdbVar.t);
                            break;
                        }
                        fiiVarS.d[i3 + 1] = obj2;
                        fiiVarL = fiiVarS;
                        break;
                    }
                }
            } else {
                cdbVar.h(cdbVar.x + 1);
                fiiVarL = new fii(0, 0, nal.w(fiiVarS.d, 0, obj, obj2), cdbVar.t);
                break;
            }
            cdbVar2 = cdbVar;
        } else {
            cdbVar2 = cdbVar;
            fiiVarL = fiiVarS.l(i, obj, obj2, i2 + 5, cdbVar2);
        }
        return fiiVarS == fiiVarL ? this : r(iT, fiiVarL, cdbVar2.t);
    }

    public final fii m(fii fiiVar, int i, v04 v04Var, cdb cdbVar) {
        fii fiiVar2;
        Object[] objArr;
        fii fiiVarJ;
        if (this == fiiVar) {
            v04Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            xw2 xw2Var = cdbVar.t;
            int i3 = fiiVar.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + fiiVar.d.length);
            int length = this.d.length;
            s47 s47VarY = zsk.Y(zsk.b0(0, fiiVar.d.length), 2);
            int i4 = s47VarY.q;
            int i5 = s47VarY.t;
            int i6 = s47VarY.u;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(fiiVar.d[i4])) {
                        v04Var.a++;
                    } else {
                        Object[] objArr3 = fiiVar.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                if (length == fiiVar.d.length) {
                    return fiiVar;
                }
                return length == objArrCopyOf.length ? new fii(0, 0, objArrCopyOf, xw2Var) : new fii(0, 0, Arrays.copyOf(objArrCopyOf, length), xw2Var);
            }
        } else {
            int i7 = this.b | fiiVar.b;
            int i8 = this.a;
            int i9 = fiiVar.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (e77.i(this.d[f(iLowestOneBit)], fiiVar.d[fiiVar.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                gpb.b("Check failed.");
            }
            if (e77.i(this.c, cdbVar.t) && this.a == i12 && this.b == i7) {
                fiiVar2 = this;
            } else {
                fiiVar2 = new fii(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) << 1)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = fiiVar2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    fiiVarJ = s(t(iLowestOneBit2));
                    if (fiiVar.i(iLowestOneBit2)) {
                        fiiVarJ = fiiVarJ.m(fiiVar.s(fiiVar.t(iLowestOneBit2)), i + 5, v04Var, cdbVar);
                    } else if (fiiVar.h(iLowestOneBit2)) {
                        int iF = fiiVar.f(iLowestOneBit2);
                        Object obj = fiiVar.d[iF];
                        Object objX = fiiVar.x(iF);
                        int i15 = cdbVar.x;
                        objArr = objArr4;
                        fiiVarJ = fiiVarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, cdbVar);
                        if (cdbVar.x == i15) {
                            v04Var.a++;
                        }
                    }
                    objArr = objArr4;
                } else {
                    objArr = objArr4;
                    if (fiiVar.i(iLowestOneBit2)) {
                        fii fiiVarS = fiiVar.s(fiiVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (fiiVarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                v04Var.a++;
                                fiiVarJ = fiiVarS;
                            } else {
                                fiiVarJ = fiiVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, cdbVar);
                            }
                        } else {
                            fiiVarJ = fiiVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = fiiVar.f(iLowestOneBit2);
                        Object obj4 = fiiVar.d[iF4];
                        fiiVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, fiiVar.x(iF4), i + 5, cdbVar.t);
                    }
                }
                objArr[length2] = fiiVarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 << 1;
                boolean zH = fiiVar.h(iLowestOneBit3);
                Object[] objArr5 = fiiVar2.d;
                if (zH) {
                    int iF5 = fiiVar.f(iLowestOneBit3);
                    objArr5[i18] = fiiVar.d[iF5];
                    objArr5[i18 + 1] = fiiVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        v04Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    objArr5[i18] = this.d[iF6];
                    objArr5[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(fiiVar2)) {
                return fiiVar.e(fiiVar2) ? fiiVar : fiiVar2;
            }
        }
        return this;
    }

    public final fii n(int i, Object obj, int i2, cdb cdbVar) {
        fii fiiVarN;
        int iV = 1 << nal.v(i, i2);
        if (h(iV)) {
            int iF = f(iV);
            if (e77.i(obj, this.d[iF])) {
                return p(iF, iV, cdbVar);
            }
        } else if (i(iV)) {
            int iT = t(iV);
            fii fiiVarS = s(iT);
            if (i2 == 30) {
                s47 s47VarY = zsk.Y(zsk.b0(0, fiiVarS.d.length), 2);
                int i3 = s47VarY.q;
                int i4 = s47VarY.t;
                int i5 = s47VarY.u;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!e77.i(obj, fiiVarS.d[i3])) {
                            if (i3 == i4) {
                                fiiVarN = fiiVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            fiiVarN = fiiVarS.k(i3, cdbVar);
                            break;
                        }
                    }
                } else {
                    fiiVarN = fiiVarS;
                    break;
                }
            } else {
                fiiVarN = fiiVarS.n(i, obj, i2 + 5, cdbVar);
            }
            return q(fiiVarS, fiiVarN, iT, iV, cdbVar.t);
        }
        return this;
    }

    public final fii o(int i, Object obj, Object obj2, int i2, cdb cdbVar) {
        cdb cdbVar2;
        fii fiiVarO;
        int iV = 1 << nal.v(i, i2);
        if (h(iV)) {
            int iF = f(iV);
            return (e77.i(obj, this.d[iF]) && e77.i(obj2, x(iF))) ? p(iF, iV, cdbVar) : this;
        }
        if (!i(iV)) {
            return this;
        }
        int iT = t(iV);
        fii fiiVarS = s(iT);
        if (i2 == 30) {
            s47 s47VarY = zsk.Y(zsk.b0(0, fiiVarS.d.length), 2);
            int i3 = s47VarY.q;
            int i4 = s47VarY.t;
            int i5 = s47VarY.u;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!e77.i(obj, fiiVarS.d[i3]) || !e77.i(obj2, fiiVarS.x(i3))) {
                        if (i3 == i4) {
                            fiiVarO = fiiVarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        fiiVarO = fiiVarS.k(i3, cdbVar);
                        break;
                    }
                }
            } else {
                fiiVarO = fiiVarS;
                break;
            }
            cdbVar2 = cdbVar;
        } else {
            cdbVar2 = cdbVar;
            fiiVarO = fiiVarS.o(i, obj, obj2, i2 + 5, cdbVar2);
        }
        return q(fiiVarS, fiiVarO, iT, iV, cdbVar2.t);
    }

    public final fii p(int i, int i2, cdb cdbVar) {
        cdbVar.h(cdbVar.x - 1);
        cdbVar.v = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != cdbVar.t) {
            return new fii(this.a ^ i2, this.b, nal.G(i, objArr), cdbVar.t);
        }
        this.d = nal.G(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final fii q(fii fiiVar, fii fiiVar2, int i, int i2, xw2 xw2Var) {
        xw2 xw2Var2 = this.c;
        if (fiiVar2 != null) {
            return (xw2Var2 == xw2Var || fiiVar != fiiVar2) ? r(i, fiiVar2, xw2Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (xw2Var2 != xw2Var) {
            return new fii(this.a, this.b ^ i2, nal.H(i, objArr), xw2Var);
        }
        this.d = nal.H(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final fii r(int i, fii fiiVar, xw2 xw2Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && fiiVar.d.length == 2 && fiiVar.b == 0) {
            fiiVar.a = this.b;
            return fiiVar;
        }
        if (this.c == xw2Var) {
            objArr[i] = fiiVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = fiiVar;
        return new fii(this.a, this.b, objArrCopyOf, xw2Var);
    }

    public final fii s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (fii) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cd, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        r13.b = w(r11, r4, (defpackage.fii) r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.b13 u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fii.u(int, int, java.lang.Object, java.lang.Object):b13");
    }

    public final fii v(int i, int i2, Object obj) {
        fii fiiVarV;
        int iV = 1 << nal.v(i, i2);
        if (h(iV)) {
            int iF = f(iV);
            if (!e77.i(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new fii(this.a ^ iV, this.b, nal.G(iF, objArr), null);
            }
        } else {
            if (!i(iV)) {
                return this;
            }
            int iT = t(iV);
            fii fiiVarS = s(iT);
            if (i2 == 30) {
                s47 s47VarY = zsk.Y(zsk.b0(0, fiiVarS.d.length), 2);
                int i3 = s47VarY.q;
                int i4 = s47VarY.t;
                int i5 = s47VarY.u;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!e77.i(obj, fiiVarS.d[i3])) {
                            if (i3 == i4) {
                                fiiVarV = fiiVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = fiiVarS.d;
                            if (objArr2.length != 2) {
                                fiiVarV = new fii(0, 0, nal.G(i3, objArr2), null);
                                break;
                            }
                            fiiVarV = null;
                            break;
                        }
                    }
                } else {
                    fiiVarV = fiiVarS;
                    break;
                }
            } else {
                fiiVarV = fiiVarS.v(i, i2 + 5, obj);
            }
            if (fiiVarV != null) {
                return fiiVarS != fiiVarV ? w(iT, iV, fiiVarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new fii(this.a, this.b ^ iV, nal.H(iT, objArr3), null);
            }
        }
        return null;
    }

    public final fii w(int i, int i2, fii fiiVar) {
        Object[] objArr = fiiVar.d;
        if (objArr.length != 2 || fiiVar.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = fiiVar;
            return new fii(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            fiiVar.a = this.b;
            return fiiVar;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        ze0.z0(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        ze0.z0(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new fii(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
