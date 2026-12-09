package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cvf {
    public final zuf a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public a3a f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final b57 p;
    public final b57 q;
    public final b57 r;
    public a3a s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public z2a x;

    public cvf(zuf zufVar) {
        this.a = zufVar;
        int[] iArr = zufVar.q;
        this.b = iArr;
        Object[] objArr = zufVar.u;
        this.c = objArr;
        this.d = zufVar.A;
        this.e = zufVar.B;
        this.f = zufVar.C;
        int i = zufVar.t;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = zufVar.v;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new b57();
        this.q = new b57();
        this.r = new b57();
        this.u = i;
        this.v = -1;
    }

    public static int j(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void z(cvf cvfVar) {
        int i = cvfVar.v;
        int iR = cvfVar.r(i);
        int[] iArr = cvfVar.b;
        int i2 = (iR * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) == 0) {
            int i4 = (i3 & (-134217729)) | 134217728;
            iArr[i2] = i4;
            if ((i4 & 67108864) != 0) {
                return;
            }
            cvfVar.W(cvfVar.G(iArr, i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(zuf zufVar, int i) {
        if (this.n <= 0) {
            g13.a("Check failed");
        }
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i == 0 && this.t == 0 && this.a.t == 0) {
            int[] iArr = zufVar.q;
            int i2 = iArr[(i * 5) + 3];
            int i3 = zufVar.t;
            if (i2 == i3) {
                int[] iArr2 = this.b;
                Object[] objArr3 = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                a3a a3aVar = this.f;
                Object[] objArr4 = zufVar.u;
                int i4 = zufVar.v;
                HashMap map2 = zufVar.B;
                a3a a3aVar2 = zufVar.C;
                this.b = iArr;
                this.c = objArr4;
                this.d = zufVar.A;
                this.g = i3;
                this.h = (iArr.length / 5) - i3;
                this.k = i4;
                this.l = objArr4.length - i4;
                this.m = i3;
                this.e = map2;
                this.f = a3aVar2;
                zufVar.q = iArr2;
                zufVar.t = objArr2 == true ? 1 : 0;
                zufVar.u = objArr3;
                zufVar.v = objArr == true ? 1 : 0;
                zufVar.A = arrayList;
                zufVar.B = map;
                zufVar.C = a3aVar;
                return;
            }
        }
        cvf cvfVarO = zufVar.o();
        try {
            i53.E(cvfVarO, i, this, true, true, false);
            boolean z2 = true;
        } finally {
            cvfVarO.f(z);
        }
    }

    public final void B(int i) {
        nu5 nu5Var;
        int i2;
        nu5 nu5Var2;
        int i3;
        int i4;
        int i5 = this.h;
        int i6 = this.g;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iO = o() - this.h;
                ArrayList arrayList = this.d;
                if (i6 < i) {
                    for (int iB = bvf.b(arrayList, i6, iO); iB < this.d.size() && (i3 = (nu5Var2 = (nu5) this.d.get(iB)).a) < 0 && (i4 = i3 + iO) < i; iB++) {
                        nu5Var2.a = i4;
                    }
                } else {
                    for (int iB2 = bvf.b(arrayList, i, iO); iB2 < this.d.size() && (i2 = (nu5Var = (nu5) this.d.get(iB2)).a) >= 0; iB2++) {
                        nu5Var.a = -(iO - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    ze0.y0(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    ze0.y0(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iO2 = o();
            if (i6 >= iO2) {
                g13.a("Check failed");
            }
            while (i6 < iO2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.b[i10];
                int iP = i11 > -2 ? i11 : (p() + i11) - (-2);
                if (iP >= i) {
                    iP = -((p() - iP) - (-2));
                }
                if (iP != i11) {
                    this.b[i10] = iP;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.g = i;
    }

    public final void C(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int iMin = Math.min(i2 + 1, p());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iR = r(iMin);
                int iR2 = r(i5);
                int i7 = this.g;
                while (iR < iR2) {
                    int i8 = (iR * 5) + 4;
                    int i9 = this.b[i8];
                    if (i9 < 0) {
                        g13.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.b[i8] = -((length - i9) + 1);
                    iR++;
                    if (iR == i7) {
                        iR += this.h;
                    }
                }
            } else {
                int iR3 = r(i5);
                int iR4 = r(iMin);
                while (iR3 < iR4) {
                    int i10 = (iR3 * 5) + 4;
                    int i11 = this.b[i10];
                    if (i11 >= 0) {
                        g13.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.b[i10] = i11 + length + 1;
                    iR3++;
                    if (iR3 == this.g) {
                        iR3 += this.h;
                    }
                }
            }
            this.m = iMin;
        }
        this.k = i;
    }

    public final List D(nu5 nu5Var, cvf cvfVar) {
        if (cvfVar.n <= 0) {
            g13.a("Check failed");
        }
        if (this.n != 0) {
            g13.a("Check failed");
        }
        if (!nu5Var.a()) {
            g13.a("Check failed");
        }
        int iC = c(nu5Var) + 1;
        int i = this.t;
        if (i > iC || iC >= this.u) {
            g13.a("Check failed");
        }
        int iG = G(this.b, iC);
        int iU = u(iC);
        int iF = y(iC) ? 1 : F(iC);
        List listE = i53.E(this, iC, cvfVar, false, false, true);
        W(iG);
        boolean z = iF > 0;
        while (iG >= i) {
            int iR = r(iG);
            int[] iArr = this.b;
            int i2 = iR * 5;
            int i3 = i2 + 3;
            iArr[i3] = iArr[i3] - iU;
            if (z) {
                int i4 = iArr[i2 + 1];
                if ((1073741824 & i4) != 0) {
                    z = false;
                } else {
                    bvf.f(iR, (i4 & 67108863) - iF, iArr);
                }
            }
            iG = G(this.b, iG);
        }
        if (z) {
            if (this.o < iF) {
                g13.a("Check failed");
            }
            this.o -= iF;
        }
        return listE;
    }

    public final Object E(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        if ((iArr[(iR * 5) + 1] & 1073741824) != 0) {
            return this.c[i(h(iArr, iR))];
        }
        return null;
    }

    public final int F(int i) {
        return this.b[(r(i) * 5) + 1] & 67108863;
    }

    public final int G(int[] iArr, int i) {
        int i2 = iArr[(r(i) * 5) + 2];
        return i2 > -2 ? i2 : (p() + i2) - (-2);
    }

    public final Object H(Object obj) {
        if (this.n > 0) {
            x(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[i(i)];
        if (this.i > this.j) {
            g13.a("Writing to an invalid slot");
        }
        this.c[i(this.i - 1)] = obj;
        return obj2;
    }

    public final void I() {
        int i;
        z2a z2aVar = this.x;
        if (z2aVar != null) {
            while (z2aVar.b != 0) {
                int iC0 = v76.c0(z2aVar);
                int iR = r(iC0);
                int iU = iC0 + 1;
                int iU2 = u(iC0) + iC0;
                while (true) {
                    if (iU >= iU2) {
                        i = 0;
                        break;
                    } else {
                        if ((this.b[(r(iU) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        iU += u(iU);
                    }
                }
                int[] iArr = this.b;
                int i2 = (iR * 5) + 1;
                int i3 = iArr[i2];
                if (((67108864 & i3) != 0 ? 1 : 0) != i) {
                    iArr[i2] = (i3 & (-67108865)) | (i << 26);
                    int iG = G(iArr, iC0);
                    if (iG >= 0) {
                        v76.n(z2aVar, iG);
                    }
                }
            }
        }
    }

    public final boolean J() {
        if (this.n != 0) {
            g13.a("Cannot remove group while inserting");
        }
        int i = this.t;
        int i2 = this.i;
        int iH = h(this.b, r(i));
        int iN = N();
        Q(this.v);
        z2a z2aVar = this.x;
        if (z2aVar != null) {
            while (true) {
                int i3 = z2aVar.b;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    p7b.q0("IntList is empty.");
                    throw null;
                }
                if (z2aVar.a[0] < i) {
                    break;
                }
                v76.c0(z2aVar);
            }
        }
        boolean zK = K(i, this.t - i);
        L(iH, this.i - iH, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= iN;
        return zK;
    }

    public final boolean K(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            B(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iB = bvf.b(this.d, i3, o() - this.h);
                if (iB >= this.d.size()) {
                    iB--;
                }
                int i4 = iB + 1;
                int i5 = 0;
                while (iB >= 0) {
                    nu5 nu5Var = (nu5) this.d.get(iB);
                    int iC = c(nu5Var);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        nu5Var.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iB + 1;
                        }
                        i4 = iB;
                    }
                    iB--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0 && (this.b[(r(i8) * 5) + 1] & 67108864) != 0) {
                W(i8);
            }
        }
        return z;
    }

    public final void L(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            C(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final Object M(int i, int i2, Object obj) {
        int iP = P(this.b, r(i));
        int iH = h(this.b, r(i + 1));
        int i3 = iP + i2;
        if (i3 < iP || i3 >= iH) {
            g13.a("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int i4 = i(i3);
        Object[] objArr = this.c;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    public final int N() {
        int iR = r(this.t);
        int i = this.t;
        int[] iArr = this.b;
        int i2 = iR * 5;
        int i3 = iArr[i2 + 3] + i;
        this.t = i3;
        this.i = h(iArr, r(i3));
        int i4 = this.b[i2 + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    public final void O() {
        int i = this.u;
        this.t = i;
        this.i = h(this.b, r(i));
    }

    public final int P(int[] iArr, int i) {
        if (i >= o()) {
            return this.c.length - this.l;
        }
        int iD = bvf.d(iArr, i);
        return iD < 0 ? (this.c.length - this.l) + iD + 1 : iD;
    }

    public final wu5 Q(int i) {
        nu5 nu5VarT;
        HashMap map = this.e;
        if (map == null || (nu5VarT = T(i)) == null) {
            return null;
        }
        return (wu5) map.get(nu5VarT);
    }

    public final void R() {
        if (this.n != 0) {
            g13.a("Key must be supplied when inserting");
        }
        jy1 jy1Var = a13.a;
        S(0, jy1Var, jy1Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(int i, Object obj, Object obj2, boolean z) {
        int i2;
        int i3 = this.v;
        Object[] objArr = this.n > 0;
        this.r.c(this.o);
        jy1 jy1Var = a13.a;
        if (objArr == true) {
            int i4 = this.t;
            int iH = h(this.b, r(i4));
            w(1);
            this.i = iH;
            this.j = iH;
            int iR = r(i4);
            int i5 = obj != jy1Var ? 1 : 0;
            int i6 = (z || obj2 == jy1Var) ? 0 : 1;
            int iJ = j(iH, this.k, this.l, this.c.length);
            if (iJ >= 0 && this.m < i4) {
                iJ = -(((this.c.length - this.l) - iJ) + 1);
            }
            int[] iArr = this.b;
            int i7 = this.v;
            int i8 = iR * 5;
            iArr[i8] = i;
            iArr[i8 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i8 + 2] = i7;
            iArr[i8 + 3] = 0;
            iArr[i8 + 4] = iJ;
            int i9 = (z ? 1 : 0) + i5 + i6;
            if (i9 > 0) {
                x(i9, i4);
                Object[] objArr2 = this.c;
                int i10 = this.i;
                if (z) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr2[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                this.i = i10;
            }
            this.o = 0;
            i2 = i4 + 1;
            this.v = i4;
            this.t = i2;
            if (i3 >= 0) {
                Q(i3);
            }
        } else {
            this.p.c(i3);
            this.q.c((o() - this.h) - this.u);
            int i11 = this.t;
            int iR2 = r(i11);
            if (!e77.i(obj2, jy1Var)) {
                if (z) {
                    X(this.t, obj2);
                } else {
                    V(obj2);
                }
            }
            this.i = P(this.b, iR2);
            this.j = h(this.b, r(this.t + 1));
            int[] iArr2 = this.b;
            int i12 = iR2 * 5;
            this.o = iArr2[i12 + 1] & 67108863;
            this.v = i11;
            this.t = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.u = i2;
    }

    public final nu5 T(int i) {
        ArrayList arrayList;
        int iC;
        if (i < 0 || i >= p() || (iC = bvf.c((arrayList = this.d), i, p())) < 0) {
            return null;
        }
        return (nu5) arrayList.get(iC);
    }

    public final void U(Object obj) {
        if (this.n <= 0 || this.i == this.k) {
            H(obj);
            return;
        }
        a3a a3aVar = this.s;
        if (a3aVar == null) {
            a3aVar = new a3a();
        }
        this.s = a3aVar;
        int i = this.v;
        Object objB = a3aVar.b(i);
        if (objB == null) {
            objB = new p3a();
            a3aVar.j(i, objB);
        }
        ((p3a) objB).b(obj);
    }

    public final void V(Object obj) {
        int iR = r(this.t);
        int i = (iR * 5) + 1;
        if ((this.b[i] & 268435456) == 0) {
            g13.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[i(Integer.bitCount(iArr[i] >> 29) + h(iArr, iR))] = obj;
    }

    public final void W(int i) {
        if (i >= 0) {
            z2a z2aVar = this.x;
            if (z2aVar == null) {
                z2aVar = new z2a();
                this.x = z2aVar;
            }
            v76.n(z2aVar, i);
        }
    }

    public final void X(int i, Object obj) {
        int iR = r(i);
        int[] iArr = this.b;
        if (iR >= iArr.length || (iArr[(iR * 5) + 1] & 1073741824) == 0) {
            g13.a("Updating the node of a group at " + i + " that was not created with as a node group");
        }
        this.c[i(h(this.b, iR))] = obj;
    }

    public final void a(int i) {
        if (i < 0) {
            g13.a("Cannot seek backwards");
        }
        if (this.n > 0) {
            gpb.b("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        int i3 = this.v;
        if (i2 < i3 || i2 > this.u) {
            g13.a("Cannot seek outside the current group (" + i3 + "-" + this.u + ")");
        }
        this.t = i2;
        int iH = h(this.b, r(i2));
        this.i = iH;
        this.j = iH;
    }

    public final nu5 b(int i) {
        ArrayList arrayList = this.d;
        int iC = bvf.c(arrayList, i, p());
        if (iC >= 0) {
            return (nu5) arrayList.get(iC);
        }
        if (i > this.g) {
            i = -(p() - i);
        }
        nu5 nu5Var = new nu5(i);
        arrayList.add(-(iC + 1), nu5Var);
        return nu5Var;
    }

    public final int c(nu5 nu5Var) {
        int i = nu5Var.a;
        return i < 0 ? p() + i : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.c((o() - this.h) - this.u);
        }
    }

    public final int e(int i, int i2) {
        int iU = u(i) + i;
        int i3 = i + 1;
        int i4 = 0;
        while (i3 < iU && i4 < i2) {
            int iR = r(i3);
            int[] iArr = this.b;
            int i5 = iR * 5;
            i3 += iArr[i5 + 3];
            if (i3 < iU && (iArr[i5 + 1] & 536870912) == 0) {
                i4++;
            }
        }
        return i3;
    }

    public final void f(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            B(p());
            C(this.c.length - this.l, this.g);
            int i = this.k;
            Arrays.fill(this.c, i, this.l + i, (Object) null);
            I();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        a3a a3aVar = this.f;
        zuf zufVar = this.a;
        if (!zufVar.y) {
            gpb.a("Unexpected writer close()");
        }
        zufVar.y = false;
        zufVar.q = iArr;
        zufVar.t = i2;
        zufVar.u = objArr;
        zufVar.v = i3;
        zufVar.A = arrayList;
        zufVar.B = map;
        zufVar.C = a3aVar;
    }

    public final int g(int i) {
        return h(this.b, r(i));
    }

    public final int h(int[] iArr, int i) {
        if (i >= o()) {
            return this.c.length - this.l;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.c.length - this.l) + i2 + 1 : i2;
    }

    public final int i(int i) {
        return (this.l * (i < this.k ? 0 : 1)) + i;
    }

    public final void k() {
        p3a p3aVar;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int iR = r(i3);
        int i4 = this.o;
        int i5 = i - i3;
        int i6 = iR * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.b[i7] & 1073741824) != 0;
        b57 b57Var = this.r;
        if (z) {
            a3a a3aVar = this.s;
            if (a3aVar != null && (p3aVar = (p3a) a3aVar.b(i3)) != null) {
                Object[] objArr = p3aVar.a;
                int i8 = p3aVar.b;
                for (int i9 = 0; i9 < i8; i9++) {
                    H(objArr[i9]);
                }
            }
            int[] iArr = this.b;
            iArr[i6 + 3] = i5;
            bvf.f(iR, i4, iArr);
            int iB = b57Var.b();
            if (z2) {
                i4 = 1;
            }
            this.o = iB + i4;
            int iG = G(this.b, i3);
            this.v = iG;
            int iP = iG < 0 ? p() : r(iG + 1);
            int iH = iP >= 0 ? h(this.b, iP) : 0;
            this.i = iH;
            this.j = iH;
            return;
        }
        if (i != i2) {
            g13.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.b;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        bvf.f(iR, i4, iArr2);
        int iB2 = this.p.b();
        this.u = (o() - this.h) - this.q.b();
        this.v = iB2;
        int iG2 = G(this.b, i3);
        int iB3 = b57Var.b();
        this.o = iB3;
        if (iG2 == iB2) {
            this.o = iB3 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (iG2 != 0 && iG2 != iB2 && (i14 != 0 || i13 != 0)) {
                int iR2 = r(iG2);
                if (i13 != 0) {
                    int[] iArr3 = this.b;
                    int i15 = (iR2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.b;
                    bvf.f(iR2, (iArr4[(iR2 * 5) + 1] & 67108863) + i14, iArr4);
                }
                int[] iArr5 = this.b;
                if ((iArr5[(iR2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                iG2 = G(iArr5, iG2);
            }
        }
        this.o += i14;
    }

    public final void l() {
        if (this.n <= 0) {
            gpb.b("Unbalanced begin/end insert");
        }
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            if (this.r.b != this.p.b) {
                g13.a("startGroup/endGroup mismatch while inserting");
            }
            this.u = (o() - this.h) - this.q.b();
        }
    }

    public final void m(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            g13.a("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                g13.a("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            R();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void n(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((p() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(r(i3) * 5) + 2] = i;
            int i4 = this.b[(r(i3) * 5) + 3] + i3;
            n(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public final int o() {
        return this.b.length / 5;
    }

    public final int p() {
        return o() - this.h;
    }

    public final Object q(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        int i2 = (iR * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return a13.a;
        }
        return this.c[Integer.bitCount(iArr[i2] >> 29) + h(iArr, iR)];
    }

    public final int r(int i) {
        return (this.h * (i < this.g ? 0 : 1)) + i;
    }

    public final int s(int i) {
        return this.b[r(i) * 5];
    }

    public final Object t(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        int i2 = iR * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.c[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final String toString() {
        int i = this.t;
        int i2 = this.u;
        int iP = p();
        int i3 = this.g;
        int i4 = this.h + i3;
        StringBuilder sbS = cg5.s(i, i2, "SlotWriter(current = ", " end=", " size = ");
        lra.B(sbS, iP, " gap=", i3, "-");
        return bjb.r(sbS, i4, ")");
    }

    public final int u(int i) {
        return this.b[(r(i) * 5) + 3];
    }

    public final boolean v(int i, int i2) {
        int iO;
        int iU;
        if (i2 == this.v) {
            iO = this.u;
        } else {
            b57 b57Var = this.p;
            if (i2 > b57Var.a(0)) {
                iU = u(i2);
            } else {
                int[] iArr = b57Var.a;
                int iMin = Math.min(iArr.length, b57Var.b);
                int i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    iU = u(i2);
                } else {
                    iO = (o() - this.h) - this.q.a[i3];
                }
            }
            iO = iU + i2;
        }
        return i > i2 && i < iO;
    }

    public final void w(int i) {
        if (i > 0) {
            int i2 = this.t;
            B(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                ze0.y0(0, 0, i3 * 5, iArr, iArr2);
                ze0.y0((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int iJ = j(i5 > 0 ? g(i2 + i) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = iJ;
            }
            int i10 = this.m;
            if (i10 >= i3) {
                this.m = i10 + i;
            }
        }
    }

    public final void x(int i, int i2) {
        if (i > 0) {
            C(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length << 1, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.c = objArr2;
                i4 = i7;
            }
            int i9 = this.j;
            if (i9 >= i3) {
                this.j = i9 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final boolean y(int i) {
        return (this.b[(r(i) * 5) + 1] & 1073741824) != 0;
    }
}
