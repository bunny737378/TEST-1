package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class uu5 {
    public int A;
    public boolean B;
    public int C;
    public boolean D;
    public final tu5 E;
    public final ArrayList F;
    public boolean G;
    public yuf H;
    public zuf I;
    public cvf J;
    public boolean K;
    public scb L;
    public o32 M;
    public final c13 N;
    public nu5 O;
    public rf5 P;
    public nre Q;
    public final o13 R;
    public final yb3 S;
    public boolean T;
    public long U;
    public vu5 V;
    public final t a;
    public final l13 b;
    public final zuf c;
    public final b4a d;
    public final o32 e;
    public final o32 f;
    public final hi2 g;
    public final r13 h;
    public xu5 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public y2a p;
    public boolean q;
    public boolean r;
    public a3a v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final b57 n = new b57();
    public final ArrayList s = new ArrayList();
    public final b57 t = new b57();
    public scb u = scb.v;
    public final b57 x = new b57();
    public int z = -1;

    public uu5(t tVar, l13 l13Var, zuf zufVar, b4a b4aVar, o32 o32Var, o32 o32Var2, hi2 hi2Var, r13 r13Var) {
        this.a = tVar;
        this.b = l13Var;
        this.c = zufVar;
        this.d = b4aVar;
        this.e = o32Var;
        this.f = o32Var2;
        this.g = hi2Var;
        this.h = r13Var;
        this.D = l13Var.g() || l13Var.e();
        this.E = new tu5(this);
        this.F = new ArrayList();
        yuf yufVarM = zufVar.m();
        yufVarM.c();
        this.H = yufVarM;
        zuf zufVar2 = new zuf();
        if (l13Var.g()) {
            zufVar2.d();
        }
        if (l13Var.e()) {
            zufVar2.C = new a3a();
        }
        this.I = zufVar2;
        cvf cvfVarO = zufVar2.o();
        cvfVarO.f(true);
        this.J = cvfVarO;
        this.N = new c13(this, o32Var);
        yuf yufVarM2 = this.I.m();
        try {
            nu5 nu5VarA = yufVarM2.a(0);
            yufVarM2.c();
            this.O = nu5VarA;
            this.P = new rf5();
            this.R = new o13(this);
            yb3 yb3VarK = l13Var.k();
            yb3 yb3VarE = E();
            this.S = yb3VarK.O(yb3VarE == null ? ip4.q : yb3VarE);
        } catch (Throwable th) {
            yufVarM2.c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public static final ut9 V(int i, uu5 uu5Var) {
        ArrayList arrayList;
        int i2 = uu5Var.H.i(i);
        yuf yufVar = uu5Var.H;
        Object objP = yufVar.p(yufVar.b, i);
        if (i2 != 126665345 || !(objP instanceof st9)) {
            return null;
        }
        if (uu5Var.H.d(i)) {
            ArrayList arrayList2 = new ArrayList();
            W(i, uu5Var, arrayList2);
            if (arrayList2.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = arrayList2;
            }
        } else {
            arrayList = null;
        }
        yuf yufVar2 = uu5Var.H;
        Object objP2 = yufVar2.p(yufVar2.b, i);
        objP2.getClass();
        st9 st9Var = (st9) objP2;
        Object objH = uu5Var.H.h(i, 0);
        nu5 nu5VarA = uu5Var.H.a(i);
        int i3 = uu5Var.H.b[(i * 5) + 3] + i;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = uu5Var.s;
        int iV = v7h.V(i, arrayList4);
        if (iV < 0) {
            iV = -(iV + 1);
        }
        while (iV < arrayList4.size()) {
            t87 t87Var = (t87) arrayList4.get(iV);
            if (t87Var.b >= i3) {
                break;
            }
            arrayList3.add(new k3b(t87Var.a, t87Var.c));
            iV++;
        }
        return new ut9(st9Var, objH, uu5Var.h, uu5Var.c, nu5VarA, arrayList3, uu5Var.n(i), arrayList);
    }

    public static final void W(int i, uu5 uu5Var, ArrayList arrayList) {
        int i2 = uu5Var.H.b[(i * 5) + 3] + i;
        int i3 = i + 1;
        while (i3 < i2) {
            if (uu5Var.H.j(i3)) {
                ut9 ut9VarV = V(i3, uu5Var);
                if (ut9VarV != null) {
                    arrayList.add(ut9VarV);
                }
            } else if (uu5Var.H.d(i3)) {
                W(i3, uu5Var, arrayList);
            }
            i3 += uu5Var.H.b[(i3 * 5) + 3];
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:134:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x013b  */
    public static final int X(int i, int i2, int i3, uu5 uu5Var, boolean z) {
        int i4;
        boolean z2;
        int i5;
        long[] jArr;
        Object[] objArr;
        int i6;
        int i7;
        yuf yufVar = uu5Var.H;
        l13 l13Var = uu5Var.b;
        c13 c13Var = uu5Var.N;
        boolean zJ = yufVar.j(i2);
        int[] iArr = yufVar.b;
        int i8 = 0;
        if (zJ) {
            int i9 = yufVar.i(i2);
            Object objP = yufVar.p(iArr, i2);
            if (i9 == 126665345 && (objP instanceof st9)) {
                ut9 ut9VarV = V(i2, uu5Var);
                if (ut9VarV != null) {
                    l13Var.c(ut9VarV);
                    c13Var.e();
                    r13 r13Var = uu5Var.h;
                    l13 l13Var2 = uu5Var.b;
                    mra mraVar = c13Var.b.g;
                    mraVar.n0(tqa.c);
                    bv3.O(mraVar, r13Var, l13Var2, ut9VarV);
                }
                if (!z || i2 == i) {
                    return yufVar.o(i2);
                }
                c13Var.c();
                c13Var.b();
                uu5 uu5Var2 = c13Var.a;
                int iO = uu5Var2.H.l(i2) ? 1 : uu5Var2.H.o(i2);
                if (iO > 0) {
                    c13Var.f(i3, iO);
                }
                return 0;
            }
            if (i9 == 206 && e77.i(objP, g13.e)) {
                Object objH = yufVar.h(i2, 0);
                x2d x2dVar = objH instanceof x2d ? (x2d) objH : null;
                w2d w2dVarA = x2dVar != null ? x2dVar.a() : null;
                ru5 ru5Var = w2dVarA instanceof ru5 ? (ru5) w2dVarA : null;
                if (ru5Var != null) {
                    z3a z3aVar = ru5Var.q.e;
                    Object[] objArr2 = z3aVar.b;
                    long[] jArr2 = z3aVar.a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j = jArr2[i10];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8;
                                int i12 = 8 - ((~(i10 - length)) >>> 31);
                                int i13 = i8;
                                while (i13 < i12) {
                                    if ((255 & j) < 128) {
                                        uu5 uu5Var3 = (uu5) objArr2[(i10 << 3) + i13];
                                        c13 c13Var2 = uu5Var3.N;
                                        r13 r13Var2 = uu5Var3.h;
                                        zuf zufVar = uu5Var3.c;
                                        if (zufVar.t <= 0 || (zufVar.q[1] & 67108864) == 0) {
                                            i7 = 0;
                                        } else {
                                            synchronized (r13Var2.v) {
                                                r13Var2.s();
                                                y3a y3aVar = r13Var2.G;
                                                r13Var2.G = d26.n();
                                                try {
                                                    r13Var2.O.p0(y3aVar);
                                                } catch (Throwable th) {
                                                    r13Var2.G = y3aVar;
                                                    throw th;
                                                }
                                            }
                                            o32 o32Var = new o32();
                                            uu5Var3.M = o32Var;
                                            yuf yufVarM = zufVar.m();
                                            try {
                                                uu5Var3.H = yufVarM;
                                                o32 o32Var2 = c13Var2.b;
                                                try {
                                                    c13Var2.b = o32Var;
                                                    uu5Var3.U(0);
                                                    c13Var2.b();
                                                    if (c13Var2.c) {
                                                        c13Var2.b.g.n0(ara.c);
                                                        if (c13Var2.c) {
                                                            i7 = 0;
                                                            c13Var2.d(false);
                                                            c13Var2.d(false);
                                                            c13Var2.b.g.n0(jqa.c);
                                                            c13Var2.c = false;
                                                        } else {
                                                            i7 = 0;
                                                        }
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    c13Var2.b = o32Var2;
                                                    yufVarM.c();
                                                } catch (Throwable th2) {
                                                    c13Var2.b = o32Var2;
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                yufVarM.c();
                                                throw th3;
                                            }
                                        }
                                        l13Var.u(r13Var2);
                                    } else {
                                        jArr2 = jArr2;
                                        objArr2 = objArr2;
                                        i7 = i8;
                                    }
                                    j >>= i11;
                                    i13++;
                                    jArr2 = jArr2;
                                    i8 = i7;
                                    objArr2 = objArr2;
                                    i11 = i11;
                                }
                                jArr = jArr2;
                                objArr = objArr2;
                                int i14 = i11;
                                i6 = i8;
                                if (i12 != i14) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                objArr = objArr2;
                                i6 = i8;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                            jArr2 = jArr;
                            i8 = i6;
                            objArr2 = objArr;
                        }
                    }
                }
                return yufVar.o(i2);
            }
            i4 = 1;
            if (!yufVar.l(i2)) {
                return yufVar.o(i2);
            }
        } else {
            i4 = 1;
            if (yufVar.d(i2)) {
                int i15 = iArr[(i2 * 5) + 3] + i2;
                int iX = 0;
                for (int i16 = i2 + 1; i16 < i15; i16 += iArr[(i16 * 5) + 3]) {
                    boolean zL = yufVar.l(i16);
                    if (zL) {
                        c13Var.c();
                        Object objN = yufVar.n(i16);
                        c13Var.c();
                        c13Var.h.add(objN);
                    } else {
                        if (!z) {
                            z2 = false;
                        }
                        if (zL) {
                            i5 = 0;
                        } else {
                            i5 = i3 + iX;
                        }
                        iX += X(i, i16, i5, uu5Var, z2);
                        if (zL) {
                            c13Var.c();
                            c13Var.a();
                        }
                    }
                    z2 = true;
                    if (zL) {
                        i5 = 0;
                    } else {
                        i5 = i3 + iX;
                    }
                    iX += X(i, i16, i5, uu5Var, z2);
                    if (zL) {
                        c13Var.c();
                        c13Var.a();
                    }
                }
                if (!yufVar.l(i2)) {
                    return iX;
                }
            } else if (!yufVar.l(i2)) {
                return yufVar.o(i2);
            }
        }
        return i4;
    }

    public final n13 A() {
        vu5 vu5Var = this.V;
        if (vu5Var != null) {
            return vu5Var;
        }
        vu5 vu5Var2 = new vu5(this.h);
        this.V = vu5Var2;
        return vu5Var2;
    }

    public final u13 B() {
        return m();
    }

    public final f0d C() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.F;
        if (bki.M(arrayList)) {
            return (f0d) lra.m(1, arrayList);
        }
        return null;
    }

    public final boolean D() {
        if (!G() || this.w) {
            return true;
        }
        f0d f0dVarC = C();
        return (f0dVarC == null || (f0dVarC.b & 4) == 0) ? false : true;
    }

    public final o13 E() {
        if (this.b.l()) {
            return this.R;
        }
        return null;
    }

    public final boolean F() {
        return this.T;
    }

    public final boolean G() {
        f0d f0dVarC;
        return (this.T || this.y || this.w || (f0dVarC = C()) == null || (f0dVarC.b & 8) != 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012b A[Catch: all -> 0x0273, TryCatch #7 {all -> 0x0273, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:9:0x0057, B:11:0x005d, B:12:0x0062, B:13:0x0065, B:19:0x009e, B:80:0x0207, B:24:0x00ad, B:25:0x00b0, B:26:0x00b1, B:28:0x00b7, B:30:0x00bd, B:33:0x00c7, B:36:0x00d1, B:38:0x00d5, B:39:0x00da, B:41:0x00de, B:42:0x00e3, B:44:0x00f2, B:50:0x010e, B:52:0x0122, B:54:0x012b, B:56:0x0136, B:58:0x0147, B:60:0x014b, B:62:0x015e, B:79:0x0204, B:108:0x0258, B:109:0x025b, B:111:0x025d, B:112:0x0260, B:49:0x010c, B:45:0x00fe, B:113:0x0261, B:51:0x011b), top: B:133:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0136 A[Catch: all -> 0x0273, TryCatch #7 {all -> 0x0273, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:9:0x0057, B:11:0x005d, B:12:0x0062, B:13:0x0065, B:19:0x009e, B:80:0x0207, B:24:0x00ad, B:25:0x00b0, B:26:0x00b1, B:28:0x00b7, B:30:0x00bd, B:33:0x00c7, B:36:0x00d1, B:38:0x00d5, B:39:0x00da, B:41:0x00de, B:42:0x00e3, B:44:0x00f2, B:50:0x010e, B:52:0x0122, B:54:0x012b, B:56:0x0136, B:58:0x0147, B:60:0x014b, B:62:0x015e, B:79:0x0204, B:108:0x0258, B:109:0x025b, B:111:0x025d, B:112:0x0260, B:49:0x010c, B:45:0x00fe, B:113:0x0261, B:51:0x011b), top: B:133:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0145  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b A[Catch: all -> 0x0273, TryCatch #7 {all -> 0x0273, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0053, B:9:0x0057, B:11:0x005d, B:12:0x0062, B:13:0x0065, B:19:0x009e, B:80:0x0207, B:24:0x00ad, B:25:0x00b0, B:26:0x00b1, B:28:0x00b7, B:30:0x00bd, B:33:0x00c7, B:36:0x00d1, B:38:0x00d5, B:39:0x00da, B:41:0x00de, B:42:0x00e3, B:44:0x00f2, B:50:0x010e, B:52:0x0122, B:54:0x012b, B:56:0x0136, B:58:0x0147, B:60:0x014b, B:62:0x015e, B:79:0x0204, B:108:0x0258, B:109:0x025b, B:111:0x025d, B:112:0x0260, B:49:0x010c, B:45:0x00fe, B:113:0x0261, B:51:0x011b), top: B:133:0x000a, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2 A[Catch: all -> 0x0245, TRY_LEAVE, TryCatch #0 {all -> 0x0245, blocks: (B:75:0x01e5, B:77:0x01f2, B:96:0x0242, B:97:0x0244), top: B:119:0x01e5 }] */
    public final void H(ArrayList arrayList) {
        tt9 tt9Var;
        l13 l13Var;
        nu5 nu5Var;
        nu5 nu5VarJ;
        ArrayList arrayList2;
        yuf yufVarM;
        yuf yufVarM2;
        yuf yufVar;
        yuf yufVar2;
        int[] iArr;
        a3a a3aVar;
        a3a a3aVar2;
        int[] iArr2;
        o32 o32Var;
        o32 o32Var2;
        o32 o32Var3;
        boolean z;
        boolean z2;
        o32 o32Var4;
        zuf zufVar;
        zuf zufVarA;
        yuf yufVar3;
        uu5 uu5Var = this;
        l13 l13Var2 = uu5Var.b;
        o32 o32Var5 = uu5Var.f;
        c13 c13Var = uu5Var.N;
        o32 o32Var6 = c13Var.b;
        try {
            c13Var.b = o32Var5;
            o32Var5.g.n0(yqa.c);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                k3b k3bVar = (k3b) arrayList.get(i2);
                ut9 ut9Var = (ut9) k3bVar.q;
                ut9 ut9Var2 = (ut9) k3bVar.t;
                nu5 nu5VarJ2 = v7h.J(ut9Var.e);
                zuf zufVarA2 = bvf.a(ut9Var.d);
                int iB = zufVarA2.b(nu5VarJ2);
                x47 x47Var = new x47();
                c13Var.b();
                mra mraVar = c13Var.b.g;
                mraVar.n0(gqa.c);
                bv3.N(mraVar, i, x47Var, 1, nu5VarJ2);
                if (ut9Var2 == null) {
                    if (zufVarA2 == uu5Var.I) {
                        if (!uu5Var.J.w) {
                            g13.a("Check failed");
                        }
                        uu5Var.z();
                    }
                    yuf yufVarM3 = zufVarA2.m();
                    try {
                        yufVarM3.r(iB);
                        c13Var.f = iB;
                        o32 o32Var7 = new o32();
                        pu5 pu5Var = new pu5(uu5Var, o32Var7, yufVarM3, ut9Var, (byte) 0);
                        yufVar3 = yufVarM3;
                        try {
                            uu5Var = this;
                            uu5Var.O(null, null, null, mp4.q, pu5Var);
                            o32 o32Var8 = c13Var.b;
                            o32Var8.getClass();
                            if (!o32Var7.g.m0()) {
                                mra mraVar2 = o32Var8.g;
                                mraVar2.n0(cqa.c);
                                bv3.N(mraVar2, i, o32Var7, 1, x47Var);
                            }
                            yufVar3.c();
                            l13Var = l13Var2;
                        } catch (Throwable th) {
                            th = th;
                            yufVar3.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        yufVar3 = yufVarM3;
                    }
                } else {
                    tt9 tt9VarP = l13Var2.p(ut9Var2);
                    zuf zufVarA3 = (tt9VarP == null || (zufVarA = tt9VarP.a()) == null) ? null : bvf.a(zufVarA);
                    zuf zufVarA4 = zufVarA3 == null ? bvf.a(ut9Var2.d) : zufVarA3;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (zufVarA3 != null) {
                                                                    if (zufVarA3.y) {
                                                                        g13.a("use active SlotWriter to create an anchor location instead");
                                                                    }
                                                                    if (zufVarA3.t <= 0) {
                                                                        gpb.a("Parameter index is out of range");
                                                                    }
                                                                    ArrayList arrayList3 = zufVarA3.A;
                                                                    tt9Var = tt9VarP;
                                                                    int iC = bvf.c(arrayList3, 0, zufVarA3.t);
                                                                    l13Var = l13Var2;
                                                                    if (iC < 0) {
                                                                        nu5Var = new nu5(0);
                                                                        arrayList3.add(-(iC + 1), nu5Var);
                                                                    } else {
                                                                        nu5Var = (nu5) arrayList3.get(iC);
                                                                    }
                                                                    if (nu5Var != null) {
                                                                    }
                                                                    nu5VarJ = v7h.J(nu5Var);
                                                                    arrayList2 = new ArrayList();
                                                                    yufVarM = zufVarA4.m();
                                                                    v7h.N(yufVarM, arrayList2, zufVarA4.b(nu5VarJ));
                                                                    yufVarM.c();
                                                                    if (arrayList2.isEmpty()) {
                                                                        nu5VarJ = nu5VarJ;
                                                                    } else {
                                                                        o32Var4 = c13Var.b;
                                                                        o32Var4.getClass();
                                                                        if (!arrayList2.isEmpty()) {
                                                                            mra mraVar3 = o32Var4.g;
                                                                            mraVar3.n0(dqa.c);
                                                                            bv3.N(mraVar3, 1, arrayList2, 0, x47Var);
                                                                        }
                                                                        zufVar = uu5Var.c;
                                                                        if (zufVarA2 == zufVar) {
                                                                            int iB2 = zufVar.b(nu5VarJ2);
                                                                            uu5Var.q0(iB2, uu5Var.v0(iB2) + arrayList2.size());
                                                                        }
                                                                    }
                                                                    mra mraVar4 = c13Var.b.g;
                                                                    mraVar4.n0(eqa.c);
                                                                    int i3 = mraVar4.w - mraVar4.r[mraVar4.s - 1].b;
                                                                    Object[] objArr = mraVar4.v;
                                                                    objArr[i3] = tt9Var;
                                                                    objArr[i3 + 1] = l13Var;
                                                                    objArr[i3 + 3] = ut9Var;
                                                                    objArr[i3 + 2] = ut9Var2;
                                                                    yufVarM2 = zufVarA4.m();
                                                                    yufVar2 = uu5Var.H;
                                                                    iArr = uu5Var.o;
                                                                    a3aVar = uu5Var.v;
                                                                    uu5Var.o = null;
                                                                    uu5Var.v = null;
                                                                    uu5Var.H = yufVarM2;
                                                                    int iB3 = zufVarA4.b(v7h.J(nu5VarJ));
                                                                    yufVarM2.r(iB3);
                                                                    c13Var.f = iB3;
                                                                    o32Var = new o32();
                                                                    o32Var2 = c13Var.b;
                                                                    c13Var.b = o32Var;
                                                                    z = c13Var.e;
                                                                    c13Var.e = false;
                                                                    r13 r13Var = ut9Var2.c;
                                                                    r13 r13Var2 = ut9Var.c;
                                                                    Integer numValueOf = Integer.valueOf(yufVarM2.g);
                                                                    yufVar = yufVarM2;
                                                                    iArr2 = iArr;
                                                                    a3aVar2 = a3aVar;
                                                                    z2 = z;
                                                                    o32Var3 = o32Var2;
                                                                    uu5Var.O(r13Var, r13Var2, numValueOf, ut9Var2.f, new tt(uu5Var, ut9Var, (byte) 14));
                                                                    c13Var.e = z2;
                                                                    c13Var.b = o32Var3;
                                                                    o32Var3.getClass();
                                                                    if (!o32Var.g.m0()) {
                                                                        mra mraVar5 = o32Var3.g;
                                                                        mraVar5.n0(cqa.c);
                                                                        bv3.N(mraVar5, 0, o32Var, 1, x47Var);
                                                                    }
                                                                    uu5Var.H = yufVar2;
                                                                    uu5Var.o = iArr2;
                                                                    uu5Var.v = a3aVar2;
                                                                    yufVar.c();
                                                                } else {
                                                                    tt9Var = tt9VarP;
                                                                    l13Var = l13Var2;
                                                                }
                                                                uu5Var.H = yufVar2;
                                                                uu5Var.o = iArr2;
                                                                uu5Var.v = a3aVar2;
                                                                yufVar.c();
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                yufVar.c();
                                                                throw th;
                                                            }
                                                            c13Var.b = o32Var3;
                                                            o32Var3.getClass();
                                                            if (!o32Var.g.m0()) {
                                                                mra mraVar6 = o32Var3.g;
                                                                mraVar6.n0(cqa.c);
                                                                bv3.N(mraVar6, 0, o32Var, 1, x47Var);
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            uu5Var.H = yufVar2;
                                                            uu5Var.o = iArr2;
                                                            uu5Var.v = a3aVar2;
                                                            throw th;
                                                        }
                                                        c13Var.e = z2;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        c13Var.b = o32Var3;
                                                        throw th;
                                                    }
                                                    uu5Var.O(r13Var, r13Var2, numValueOf, ut9Var2.f, new tt(uu5Var, ut9Var, (byte) 14));
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    c13Var.e = z2;
                                                    throw th;
                                                }
                                                yufVar = yufVarM2;
                                                iArr2 = iArr;
                                                a3aVar2 = a3aVar;
                                                z2 = z;
                                                o32Var3 = o32Var2;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                o32Var3 = o32Var2;
                                                yufVar = yufVarM2;
                                                iArr2 = iArr;
                                                a3aVar2 = a3aVar;
                                                z2 = z;
                                            }
                                            r13 r13Var3 = ut9Var.c;
                                            Integer numValueOf2 = Integer.valueOf(yufVarM2.g);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            o32Var3 = o32Var2;
                                            z2 = z;
                                            yufVar = yufVarM2;
                                            iArr2 = iArr;
                                            a3aVar2 = a3aVar;
                                        }
                                        c13Var.e = false;
                                        r13 r13Var4 = ut9Var2.c;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        a3aVar2 = a3aVar;
                                        o32Var3 = o32Var2;
                                        z2 = z;
                                        yufVar = yufVarM2;
                                        iArr2 = iArr;
                                    }
                                    c13Var.b = o32Var;
                                    z = c13Var.e;
                                } catch (Throwable th10) {
                                    th = th10;
                                    a3aVar2 = a3aVar;
                                    o32Var3 = o32Var2;
                                    yufVar = yufVarM2;
                                    iArr2 = iArr;
                                }
                                uu5Var.H = yufVarM2;
                                int iB4 = zufVarA4.b(v7h.J(nu5VarJ));
                                yufVarM2.r(iB4);
                                c13Var.f = iB4;
                                o32Var = new o32();
                                o32Var2 = c13Var.b;
                            } catch (Throwable th11) {
                                th = th11;
                                a3aVar2 = a3aVar;
                                yufVar = yufVarM2;
                                iArr2 = iArr;
                            }
                            yufVar2 = uu5Var.H;
                            iArr = uu5Var.o;
                            a3aVar = uu5Var.v;
                            uu5Var.o = null;
                            uu5Var.v = null;
                        } catch (Throwable th12) {
                            th = th12;
                            yufVar = yufVarM2;
                        }
                        v7h.N(yufVarM, arrayList2, zufVarA4.b(nu5VarJ));
                        yufVarM.c();
                        if (arrayList2.isEmpty()) {
                            o32Var4 = c13Var.b;
                            o32Var4.getClass();
                            if (!arrayList2.isEmpty()) {
                                mra mraVar7 = o32Var4.g;
                                mraVar7.n0(dqa.c);
                                bv3.N(mraVar7, 1, arrayList2, 0, x47Var);
                            }
                            zufVar = uu5Var.c;
                            if (zufVarA2 == zufVar) {
                                int iB5 = zufVar.b(nu5VarJ2);
                                uu5Var.q0(iB5, uu5Var.v0(iB5) + arrayList2.size());
                            }
                        } else {
                            nu5VarJ = nu5VarJ;
                        }
                        mra mraVar8 = c13Var.b.g;
                        mraVar8.n0(eqa.c);
                        int i4 = mraVar8.w - mraVar8.r[mraVar8.s - 1].b;
                        Object[] objArr2 = mraVar8.v;
                        objArr2[i4] = tt9Var;
                        objArr2[i4 + 1] = l13Var;
                        objArr2[i4 + 3] = ut9Var;
                        objArr2[i4 + 2] = ut9Var2;
                        yufVarM2 = zufVarA4.m();
                    } catch (Throwable th13) {
                        yufVarM.c();
                        throw th13;
                    }
                    nu5Var = ut9Var2.e;
                    nu5VarJ = v7h.J(nu5Var);
                    arrayList2 = new ArrayList();
                    yufVarM = zufVarA4.m();
                }
                c13Var.b.g.n0(ara.c);
                i2++;
                size = size;
                l13Var2 = l13Var;
                i = 0;
            }
            c13Var.b();
            c13Var.b.g.n0(kqa.c);
            c13Var.f = 0;
            c13Var.b = o32Var6;
        } catch (Throwable th14) {
            c13Var.b = o32Var6;
            throw th14;
        }
    }

    public final void I(List list) {
        hi2 hi2Var = this.g;
        Trace.beginSection("Compose:insertMovableContent");
        try {
            hi2Var.getClass();
            try {
                tu5 tu5Var = this.E;
                h4a h4aVarA = g07.a();
                h4aVarA.b(tu5Var);
                try {
                    H((ArrayList) list);
                    h4aVarA.m(h4aVarA.u - 1);
                    j();
                    Trace.endSection();
                } catch (Throwable th) {
                    h4aVarA.m(h4aVarA.u - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                a();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void J(st9 st9Var, scb scbVar, Object obj, boolean z) {
        f0(126665345, st9Var);
        L();
        u0(obj);
        long j = this.U;
        byte b = 1;
        try {
            this.U = 126665345L;
            if (this.T) {
                cvf.z(this.J);
            }
            boolean z2 = (this.T || e77.i(this.H.f(), scbVar)) ? false : true;
            if (z2) {
                R(scbVar);
            }
            c0(202, 0, g13.c, scbVar);
            this.L = null;
            if (!this.T || z) {
                boolean z3 = this.w;
                this.w = z2;
                tl8.u(this, new cz2(-59194059, true, new oa0(st9Var, obj, (byte) 6)));
                this.w = z3;
            } else {
                this.K = true;
                cvf cvfVar = this.J;
                this.b.m(new ut9(st9Var, obj, this.h, this.I, cvfVar.b(cvfVar.G(cvfVar.b, cvfVar.v)), mp4.q, m(), null));
            }
            r(false);
            this.L = null;
            this.U = j;
            r(false);
        } catch (Throwable th) {
            try {
                yy1.G(th, new qu5(this, b));
                throw th;
            } catch (Throwable th2) {
                r(false);
                this.L = null;
                this.U = j;
                r(false);
                throw th2;
            }
        }
    }

    public final Object K(Object obj, Object obj2) {
        yuf yufVar = this.H;
        int i = yufVar.g;
        Object objX = v7h.X(i < yufVar.h ? yufVar.p(yufVar.b, i) : null, obj, obj2);
        return objX == null ? new fa7(obj, obj2) : objX;
    }

    public final Object L() {
        boolean z = this.T;
        jy1 jy1Var = a13.a;
        if (!z) {
            Object objM = this.H.m();
            if (!this.y || (objM instanceof wcd)) {
                return objM;
            }
        } else if (this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected");
            return jy1Var;
        }
        return jy1Var;
    }

    public final List M() {
        l13 l13Var = this.b;
        k13 k13VarI = l13Var.i();
        r13 r13Var = k13VarI != null ? (r13) k13VarI : null;
        if (r13Var != null) {
            zuf zufVar = r13Var.x;
            Integer numJ = sy1.J(bvf.a(zufVar), l13Var);
            if (numJ != null) {
                yuf yufVarM = bvf.a(zufVar).m();
                try {
                    return ql2.f1(sy1.j0(yufVarM, numJ.intValue(), 0), r13Var.O.M());
                } finally {
                    yufVarM.c();
                }
            }
        }
        return mp4.q;
    }

    public final int N(int i) {
        int iQ = this.H.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.H.k(iQ)) {
                i2++;
            }
            iQ += this.H.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:10:0x0027, B:9:0x0024, B:13:0x002e, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:23:0x004c, B:24:0x0050, B:25:0x0051, B:27:0x0057, B:20:0x0042), top: B:33:0x0005, inners: #1 }] */
    public final Object O(r13 r13Var, r13 r13Var2, Integer num, List list, et5 et5Var) {
        Object objB;
        boolean z = this.G;
        int i = this.k;
        try {
            this.G = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                k3b k3bVar = (k3b) list.get(i2);
                f0d f0dVar = (f0d) k3bVar.q;
                Object obj = k3bVar.t;
                if (obj != null) {
                    o0(f0dVar, obj);
                } else {
                    o0(f0dVar, null);
                }
            }
            if (r13Var == null) {
                objB = et5Var.b();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (r13Var2 == null || r13Var2.equals(r13Var) || iIntValue < 0) {
                    objB = et5Var.b();
                } else {
                    r13Var.K = r13Var2;
                    r13Var.L = iIntValue;
                    try {
                        objB = et5Var.b();
                        r13Var.K = null;
                        r13Var.L = 0;
                    } catch (Throwable th) {
                        r13Var.K = null;
                        r13Var.L = 0;
                        throw th;
                    }
                }
                if (objB == null) {
                    objB = et5Var.b();
                }
            }
            this.G = z;
            this.k = i;
            return objB;
        } catch (Throwable th2) {
            this.G = z;
            this.k = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x031a  */
    /* JADX WARN: Code duplicated, block: B:51:0x010f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x0150  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Code duplicated, block: B:9:0x0039  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:67:0x0162
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void P() {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu5.P():void");
    }

    public final void Q() {
        U(this.H.g);
        c13 c13Var = this.N;
        c13Var.d(false);
        c13Var.e();
        c13Var.b.g.n0(wqa.c);
        int i = c13Var.f;
        yuf yufVar = c13Var.a.H;
        c13Var.f = yufVar.b[(yufVar.g * 5) + 3] + i;
    }

    public final void R(scb scbVar) {
        a3a a3aVar = this.v;
        if (a3aVar == null) {
            a3aVar = new a3a();
            this.v = a3aVar;
        }
        a3aVar.j(this.H.g, scbVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public final void S(int i, int i2, int i3) {
        yuf yufVar = this.H;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (yufVar.q(i) == i2) {
                i3 = i2;
            } else if (yufVar.q(i2) == i) {
                i3 = i;
            } else if (yufVar.q(i) == yufVar.q(i2)) {
                i3 = yufVar.q(i);
            } else {
                int iQ = i;
                int i4 = 0;
                while (iQ > 0 && iQ != i3) {
                    iQ = yufVar.q(iQ);
                    i4++;
                }
                int iQ2 = i2;
                int i5 = 0;
                while (iQ2 > 0 && iQ2 != i3) {
                    iQ2 = yufVar.q(iQ2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iQ3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iQ3 = yufVar.q(iQ3);
                }
                int i8 = i5 - i4;
                int iQ4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iQ4 = yufVar.q(iQ4);
                }
                i3 = iQ3;
                for (int iQ5 = iQ4; i3 != iQ5; iQ5 = yufVar.q(iQ5)) {
                    i3 = yufVar.q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (yufVar.l(i)) {
                this.N.a();
            }
            i = yufVar.q(i);
        }
        q(i2, i3);
    }

    public final Object T() {
        boolean z = this.T;
        jy1 jy1Var = a13.a;
        if (!z) {
            Object objM = this.H.m();
            if (!this.y || (objM instanceof wcd)) {
                return objM instanceof x2d ? ((x2d) objM).a() : objM;
            }
        } else if (this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected");
            return jy1Var;
        }
        return jy1Var;
    }

    public final void U(int i) {
        boolean zL = this.H.l(i);
        c13 c13Var = this.N;
        if (zL) {
            c13Var.c();
            Object objN = this.H.n(i);
            c13Var.c();
            c13Var.h.add(objN);
        }
        X(i, i, 0, this, zL);
        c13Var.c();
        if (zL) {
            c13Var.a();
        }
    }

    public final boolean Y(int i, boolean z) {
        f0d f0dVarC;
        if ((i & 1) == 0 && (this.T || this.y)) {
            nre nreVar = this.Q;
            if (nreVar == null || (f0dVarC = C()) == null || !nreVar.a() || (f0dVarC.b & 512) != 0) {
                return true;
            }
            f0dVarC.f();
            boolean z2 = this.y;
            int i2 = f0dVarC.b;
            f0dVarC.b = (z2 ? i2 | 128 : i2 & (-129)) | 256;
            mra mraVar = this.N.b.g;
            mraVar.n0(vqa.c);
            bv3.M(mraVar, 0, f0dVarC);
            this.b.t(f0dVarC);
            return false;
        }
        if (!z && G()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    public final void Z() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.H.s() + this.l;
            return;
        }
        yuf yufVar = this.H;
        int iG = yufVar.g();
        int[] iArr = yufVar.b;
        int i = yufVar.g;
        Object objP = i < yufVar.h ? yufVar.p(iArr, i) : null;
        Object objF = yufVar.f();
        int i2 = this.m;
        jy1 jy1Var = a13.a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(jy1Var)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) iG), 3) ^ ((long) i2);
            } else {
                this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i2);
            }
            h0(null, (iArr[(yufVar.g * 5) + 1] & 1073741824) != 0);
            P();
            yufVar.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(jy1Var)) {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i2), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i2), 3) ^ ((long) iG), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.U = jRotateLeft;
        h0(null, (iArr[(yufVar.g * 5) + 1] & 1073741824) != 0);
        P();
        yufVar.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.U = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i2), 3) ^ ((long) iG), 3);
        } else if (objP instanceof Enum) {
            this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.U = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void a() {
        if (this.B) {
            this.B = false;
            this.b.d();
        }
        j();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        rf5 rf5Var = this.P;
        rf5Var.s.k0();
        rf5Var.r.k0();
        this.U = 0L;
        this.A = 0;
        this.r = false;
        this.T = false;
        this.y = false;
        this.G = false;
        this.z = -1;
        yuf yufVar = this.H;
        if (!yufVar.f) {
            yufVar.c();
        }
        if (this.J.w) {
            return;
        }
        z();
    }

    public final void a0() {
        yuf yufVar = this.H;
        int i = yufVar.i;
        this.l = i >= 0 ? yufVar.b[(i * 5) + 1] & 67108863 : 0;
        yufVar.t();
    }

    public final void b(ut5 ut5Var, Object obj) {
        if (this.T) {
            mra mraVar = this.P.r;
            mraVar.n0(gra.c);
            bv3.M(mraVar, 0, obj);
            bki.h(2, ut5Var);
            bv3.M(mraVar, 1, ut5Var);
            return;
        }
        c13 c13Var = this.N;
        c13Var.b();
        mra mraVar2 = c13Var.b.g;
        mraVar2.n0(gra.c);
        bki.h(2, ut5Var);
        bv3.N(mraVar2, 0, obj, 1, ut5Var);
    }

    public final void b0() {
        if (this.l != 0) {
            g13.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.T) {
            return;
        }
        f0d f0dVarC = C();
        if (f0dVarC != null) {
            int i = f0dVarC.b;
            if ((i & 128) == 0) {
                f0dVarC.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            a0();
        } else {
            P();
        }
    }

    public final boolean c(double d) {
        Object objL = L();
        if (objL instanceof Double) {
            double dDoubleValue = ((Number) objL).doubleValue();
            if (d == dDoubleValue) {
                return false;
            }
            if (Double.isNaN(d) && Double.isNaN(dDoubleValue)) {
                return false;
            }
        }
        u0(Double.valueOf(d));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:170:0x031a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0320 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0326  */
    /* JADX WARN: Code duplicated, block: B:176:0x032d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0330  */
    /* JADX WARN: Code duplicated, block: B:179:0x0332  */
    /* JADX WARN: Code duplicated, block: B:183:0x035e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0360  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    /* JADX WARN: Code duplicated, block: B:73:0x012c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0130  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:81:0x015c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:85:0x017a  */
    /* JADX WARN: Code duplicated, block: B:86:0x017c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    public final void c0(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        xu5 xu5Var;
        xu5 xu5Var2;
        ArrayList arrayList;
        a3a a3aVar;
        int i3;
        Object objValueOf;
        y3a y3aVar;
        Object objG;
        p3a p3aVar;
        cvf cvfVar;
        int i4;
        Object obj3;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        yuf yufVar;
        int[] iArr;
        ArrayList arrayList2;
        int i9;
        int i10;
        int i11;
        yuf yufVar2;
        int i12;
        Object objP;
        cvf cvfVar2;
        int i13;
        xu5 xu5Var3;
        Object obj4 = obj;
        if (this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i14 = this.m;
        Object obj5 = a13.a;
        if (obj4 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) i), 3) ^ ((long) i14);
            } else {
                this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i14);
            }
            if (obj4 != null || (i == 201 && obj4.equals(g13.b))) {
                this.m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.T) {
                this.H.k++;
                cvfVar2 = this.J;
                i13 = cvfVar2.t;
                if (z) {
                    cvfVar2.S(i, obj5, obj5, true);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    cvfVar2.S(i, obj4, obj2, false);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    cvfVar2.S(i, obj4, obj5, false);
                }
                xu5Var3 = this.j;
                if (xu5Var3 != null) {
                    int i15 = (-2) - i13;
                    qd7 qd7Var = new qd7(-1, i, i15, -1);
                    xu5Var3.e.j(i15, new b66(-1, this.k - xu5Var3.b, 0));
                    xu5Var3.d.add(qd7Var);
                }
                y(z, null);
                return;
            }
            if (i2 == 1 || !this.y) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.j == null) {
                int iG = this.H.g();
                if (!z2 && iG == i) {
                    yufVar2 = this.H;
                    i12 = yufVar2.g;
                    if (i12 < yufVar2.h) {
                        objP = yufVar2.p(yufVar2.b, i12);
                    } else {
                        objP = null;
                    }
                    if (e77.i(obj4, objP)) {
                        h0(obj2, z);
                        z3 = z2;
                    }
                }
                yufVar = this.H;
                iArr = yufVar.b;
                arrayList2 = new ArrayList();
                if (yufVar.k <= 0) {
                    i9 = yufVar.g;
                    while (i9 < yufVar.h) {
                        int i16 = i9 * 5;
                        int i17 = iArr[i16];
                        Object objP2 = yufVar.p(iArr, i9);
                        i10 = iArr[i16 + 1];
                        if ((i10 & 1073741824) != 0) {
                            i11 = 1;
                        } else {
                            i11 = i10 & 67108863;
                        }
                        arrayList2.add(new qd7(objP2, i17, i9, i11));
                        i9 += iArr[i16 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.j = new xu5(this.k, arrayList2);
            } else {
                z3 = z2;
            }
            xu5Var = this.j;
            if (xu5Var != null) {
                arrayList = xu5Var.d;
                a3aVar = xu5Var.e;
                i3 = xu5Var.b;
                if (obj4 != null) {
                    objValueOf = new fa7(Integer.valueOf(i), obj4);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                y3aVar = ((f2a) xu5Var.f.getValue()).a;
                objG = y3aVar.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof p3a) {
                    p3aVar = (p3a) objG;
                    Object objM = p3aVar.m(0);
                    if (p3aVar.j()) {
                        y3aVar.k(objValueOf);
                    }
                    if (p3aVar.b == 1) {
                        y3aVar.m(objValueOf, p3aVar.g());
                    }
                    objG = objM;
                } else {
                    y3aVar.k(objValueOf);
                }
                qd7 qd7Var2 = (qd7) objG;
                if (!z3 || qd7Var2 == null) {
                    this.H.k++;
                    this.T = true;
                    this.L = null;
                    if (this.J.w) {
                        cvf cvfVarO = this.I.o();
                        this.J = cvfVarO;
                        cvfVarO.O();
                        this.K = false;
                        this.L = null;
                    }
                    this.J.d();
                    cvfVar = this.J;
                    int i18 = cvfVar.t;
                    if (z) {
                        cvfVar.S(i, obj5, obj5, true);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i4 = 0;
                        cvfVar.S(i, obj5, obj2, false);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        cvfVar.S(i, obj3, obj5, false);
                    }
                    this.O = this.J.b(i18);
                    int i19 = (-2) - i18;
                    qd7 qd7Var3 = new qd7(-1, i, i19, -1);
                    a3aVar.j(i19, new b66(-1, this.k - i3, i4));
                    arrayList.add(qd7Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.k;
                    }
                    xu5Var2 = new xu5(i5, arrayList3);
                } else {
                    int i20 = qd7Var2.c;
                    arrayList.add(qd7Var2);
                    b66 b66Var = (b66) a3aVar.b(i20);
                    this.k = (b66Var != null ? b66Var.b : -1) + i3;
                    b66 b66Var2 = (b66) a3aVar.b(i20);
                    int i21 = b66Var2 != null ? b66Var2.a : -1;
                    int i22 = xu5Var.c;
                    int i23 = i21 - i22;
                    int i24 = 8;
                    if (i21 <= i22) {
                        i6 = i23;
                        if (i22 > i21) {
                            Object[] objArr3 = a3aVar.c;
                            long[] jArr = a3aVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j = jArr[i25];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i26 = 8 - ((~(i25 - length)) >>> 31);
                                        int i27 = 0;
                                        while (i27 < i26) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                b66 b66Var3 = (b66) objArr3[(i25 << 3) + i27];
                                                int i28 = b66Var3.a;
                                                if (i28 == i21) {
                                                    b66Var3.a = i22;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i21 + 1 <= i28 && i28 < i22) {
                                                        b66Var3.a = i28 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i27++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i26 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i25 == length) {
                                        break;
                                    }
                                    i25++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = a3aVar.c;
                        long[] jArr2 = a3aVar.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i29 = 0;
                            while (true) {
                                long j2 = jArr2[i29];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                    int i31 = 0;
                                    while (i31 < i30) {
                                        if ((j2 & 255) < 128) {
                                            i8 = i24;
                                            b66 b66Var4 = (b66) objArr4[(i29 << 3) + i31];
                                            i7 = i23;
                                            int i32 = b66Var4.a;
                                            if (i32 == i21) {
                                                b66Var4.a = i22;
                                            } else if (i22 <= i32 && i32 < i21) {
                                                b66Var4.a = i32 + 1;
                                            }
                                        } else {
                                            i7 = i23;
                                            i8 = i24;
                                        }
                                        j2 >>= i8;
                                        i31++;
                                        i23 = i7;
                                        i24 = i8;
                                    }
                                    i6 = i23;
                                    if (i30 != i24) {
                                        break;
                                    }
                                } else {
                                    i6 = i23;
                                }
                                if (i29 == length2) {
                                    break;
                                }
                                i29++;
                                i23 = i6;
                                i24 = 8;
                            }
                        } else {
                            i6 = i23;
                        }
                    }
                    c13 c13Var = this.N;
                    c13Var.f = (i20 - c13Var.a.H.g) + c13Var.f;
                    this.H.r(i20);
                    if (i6 > 0) {
                        c13Var.d(false);
                        c13Var.e();
                        mra mraVar = c13Var.b.g;
                        mraVar.n0(rqa.c);
                        mraVar.t[mraVar.u - mraVar.r[mraVar.s - 1].a] = i6;
                    }
                    h0(obj2, z);
                    xu5Var2 = null;
                }
            } else {
                xu5Var2 = null;
            }
            y(z, xu5Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.U = jRotateLeft;
        if (obj4 != null) {
            this.m++;
        } else {
            this.m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.T) {
            this.H.k++;
            cvfVar2 = this.J;
            i13 = cvfVar2.t;
            if (z) {
                cvfVar2.S(i, obj5, obj5, true);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                cvfVar2.S(i, obj4, obj2, false);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                cvfVar2.S(i, obj4, obj5, false);
            }
            xu5Var3 = this.j;
            if (xu5Var3 != null) {
                int i110 = (-2) - i13;
                qd7 qd7Var4 = new qd7(-1, i, i110, -1);
                xu5Var3.e.j(i110, new b66(-1, this.k - xu5Var3.b, 0));
                xu5Var3.d.add(qd7Var4);
            }
            y(z, null);
            return;
        }
        if (i2 == 1) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (this.j == null) {
            int iG2 = this.H.g();
            if (!z2) {
                yufVar2 = this.H;
                i12 = yufVar2.g;
                if (i12 < yufVar2.h) {
                    objP = yufVar2.p(yufVar2.b, i12);
                } else {
                    objP = null;
                }
                if (e77.i(obj4, objP)) {
                    h0(obj2, z);
                    z3 = z2;
                }
            }
            yufVar = this.H;
            iArr = yufVar.b;
            arrayList2 = new ArrayList();
            if (yufVar.k <= 0) {
                i9 = yufVar.g;
                while (i9 < yufVar.h) {
                    int i111 = i9 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = yufVar.p(iArr, i9);
                    i10 = iArr[i111 + 1];
                    if ((i10 & 1073741824) != 0) {
                        i11 = 1;
                    } else {
                        i11 = i10 & 67108863;
                    }
                    arrayList2.add(new qd7(objP3, i112, i9, i11));
                    i9 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.j = new xu5(this.k, arrayList2);
        } else {
            z3 = z2;
        }
        xu5Var = this.j;
        if (xu5Var != null) {
            arrayList = xu5Var.d;
            a3aVar = xu5Var.e;
            i3 = xu5Var.b;
            if (obj4 != null) {
                objValueOf = new fa7(Integer.valueOf(i), obj4);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            y3aVar = ((f2a) xu5Var.f.getValue()).a;
            objG = y3aVar.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof p3a) {
                p3aVar = (p3a) objG;
                Object objM2 = p3aVar.m(0);
                if (p3aVar.j()) {
                    y3aVar.k(objValueOf);
                }
                if (p3aVar.b == 1) {
                    y3aVar.m(objValueOf, p3aVar.g());
                }
                objG = objM2;
            } else {
                y3aVar.k(objValueOf);
            }
            qd7 qd7Var5 = (qd7) objG;
            if (z3) {
            }
            this.H.k++;
            this.T = true;
            this.L = null;
            if (this.J.w) {
                cvf cvfVarO2 = this.I.o();
                this.J = cvfVarO2;
                cvfVarO2.O();
                this.K = false;
                this.L = null;
            }
            this.J.d();
            cvfVar = this.J;
            int i113 = cvfVar.t;
            if (z) {
                cvfVar.S(i, obj5, obj5, true);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i4 = 0;
                cvfVar.S(i, obj5, obj2, false);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                cvfVar.S(i, obj3, obj5, false);
            }
            this.O = this.J.b(i113);
            int i114 = (-2) - i113;
            qd7 qd7Var6 = new qd7(-1, i, i114, -1);
            a3aVar.j(i114, new b66(-1, this.k - i3, i4));
            arrayList.add(qd7Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.k;
            }
            xu5Var2 = new xu5(i5, arrayList4);
        } else {
            xu5Var2 = null;
        }
        y(z, xu5Var2);
    }

    public final boolean d(float f) {
        Object objL = L();
        if (objL instanceof Float) {
            float fFloatValue = ((Number) objL).floatValue();
            if (f == fFloatValue) {
                return false;
            }
            if (Float.isNaN(f) && Float.isNaN(fFloatValue)) {
                return false;
            }
        }
        u0(Float.valueOf(f));
        return true;
    }

    public final void d0() {
        c0(-127, 0, null, null);
    }

    public final boolean e(int i) {
        Object objL = L();
        if ((objL instanceof Integer) && i == ((Number) objL).intValue()) {
            return false;
        }
        u0(Integer.valueOf(i));
        return true;
    }

    public final void e0(int i, npa npaVar) {
        c0(i, 0, npaVar, null);
    }

    public final boolean f(long j) {
        Object objL = L();
        if ((objL instanceof Long) && j == ((Number) objL).longValue()) {
            return false;
        }
        u0(Long.valueOf(j));
        return true;
    }

    public final void f0(int i, Object obj) {
        c0(i, 0, obj, null);
    }

    public final boolean g(Object obj) {
        if (e77.i(L(), obj)) {
            return false;
        }
        u0(obj);
        return true;
    }

    public final void g0() {
        c0(125, 1, null, null);
        this.r = true;
    }

    public final boolean h(boolean z) {
        Object objL = L();
        if ((objL instanceof Boolean) && z == ((Boolean) objL).booleanValue()) {
            return false;
        }
        u0(Boolean.valueOf(z));
        return true;
    }

    public final void h0(Object obj, boolean z) {
        if (z) {
            yuf yufVar = this.H;
            if (yufVar.k <= 0) {
                if ((yufVar.b[(yufVar.g * 5) + 1] & 1073741824) == 0) {
                    gpb.a("Expected a node group");
                }
                yufVar.u();
                return;
            }
            return;
        }
        if (obj != null && this.H.f() != obj) {
            c13 c13Var = this.N;
            c13Var.getClass();
            c13Var.d(false);
            mra mraVar = c13Var.b.g;
            mraVar.n0(fra.c);
            bv3.M(mraVar, 0, obj);
        }
        this.H.u();
    }

    public final boolean i(Object obj) {
        if (L() == obj) {
            return false;
        }
        u0(obj);
        return true;
    }

    public final void i0(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            c0(i, 0, null, null);
            return;
        }
        if (this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.U = Long.rotateLeft(Long.rotateLeft(this.U, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        yuf yufVar = this.H;
        boolean z = this.T;
        jy1 jy1Var = a13.a;
        if (z) {
            yufVar.k++;
            this.J.S(i, jy1Var, jy1Var, false);
            y(false, null);
            return;
        }
        if (yufVar.g() == i && ((i3 = yufVar.g) >= yufVar.h || (yufVar.b[(i3 * 5) + 1] & 536870912) == 0)) {
            yufVar.u();
            y(false, null);
            return;
        }
        if (yufVar.k <= 0 && (i2 = yufVar.g) != yufVar.h) {
            int i4 = this.k;
            Q();
            this.N.f(i4, yufVar.s());
            v7h.m0(this.s, i2, yufVar.g);
        }
        yufVar.k++;
        this.T = true;
        this.L = null;
        if (this.J.w) {
            cvf cvfVarO = this.I.o();
            this.J = cvfVarO;
            cvfVarO.O();
            this.K = false;
            this.L = null;
        }
        cvf cvfVar = this.J;
        cvfVar.d();
        int i5 = cvfVar.t;
        cvfVar.S(i, jy1Var, jy1Var, false);
        this.O = cvfVar.b(i5);
        y(false, null);
    }

    public final void j() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.U = 0L;
        this.r = false;
        c13 c13Var = this.N;
        c13Var.c = false;
        c13Var.d.b = 0;
        c13Var.f = 0;
        c13Var.e = true;
        c13Var.g = 0;
        c13Var.h.clear();
        c13Var.i = -1;
        c13Var.j = -1;
        c13Var.k = -1;
        c13Var.l = 0;
        this.F.clear();
        this.o = null;
        this.p = null;
    }

    public final void j0(int i) {
        c0(i, 0, null, null);
    }

    public final Object k(egc egcVar) {
        return e9e.z(m(), egcVar);
    }

    public final uu5 k0(int i) {
        f0d f0dVar;
        boolean z;
        i0(i);
        boolean z2 = this.T;
        hi2 hi2Var = this.g;
        ArrayList arrayList = this.F;
        r13 r13Var = this.h;
        if (z2) {
            f0d f0dVar2 = new f0d(r13Var);
            arrayList.add(f0dVar2);
            u0(f0dVar2);
            f0dVar2.e = this.C;
            f0dVar2.b &= -17;
            hi2Var.getClass();
            return this;
        }
        int i2 = this.H.i;
        ArrayList arrayList2 = this.s;
        int iV = v7h.V(i2, arrayList2);
        t87 t87Var = iV >= 0 ? (t87) arrayList2.remove(iV) : null;
        Object objM = this.H.m();
        if (e77.i(objM, a13.a)) {
            f0dVar = new f0d(r13Var);
            u0(f0dVar);
        } else {
            objM.getClass();
            f0dVar = (f0d) objM;
        }
        if (t87Var == null) {
            int i3 = f0dVar.b;
            if ((i3 & 64) != 0) {
                f0dVar.b = i3 & (-65);
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = f0dVar.b;
        f0dVar.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(f0dVar);
        f0dVar.e = this.C;
        f0dVar.b &= -17;
        hi2Var.getClass();
        int i5 = f0dVar.b;
        if ((i5 & 256) != 0) {
            f0dVar.b = (i5 & (-257)) | 512;
            mra mraVar = this.N.b.g;
            mraVar.n0(bra.c);
            bv3.M(mraVar, 0, f0dVar);
            if (!this.y) {
                int i6 = f0dVar.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.H.i;
                    f0dVar.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final void l(et5 et5Var) {
        if (!this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.T) {
            g13.a("createNode() can only be called when inserting");
        }
        b57 b57Var = this.n;
        int i = b57Var.a[b57Var.b - 1];
        cvf cvfVar = this.J;
        nu5 nu5VarB = cvfVar.b(cvfVar.v);
        this.l++;
        rf5 rf5Var = this.P;
        mra mraVar = rf5Var.r;
        mraVar.n0(oqa.d);
        bv3.M(mraVar, 0, et5Var);
        mraVar.t[mraVar.u - mraVar.r[mraVar.s - 1].a] = i;
        bv3.M(mraVar, 1, nu5VarB);
        mra mraVar2 = rf5Var.s;
        mraVar2.n0(oqa.e);
        mraVar2.t[mraVar2.u - mraVar2.r[mraVar2.s - 1].a] = i;
        bv3.M(mraVar2, 0, nu5VarB);
    }

    public final void l0(Object obj) {
        if (!this.T && this.H.g() == 207 && !e77.i(this.H.f(), obj) && this.z < 0) {
            this.z = this.H.g;
            this.y = true;
        }
        c0(207, 0, null, obj);
    }

    public final scb m() {
        scb scbVar = this.L;
        return scbVar != null ? scbVar : n(this.H.i);
    }

    public final void m0() {
        c0(125, 2, null, null);
        this.r = true;
    }

    public final scb n(int i) {
        scb scbVar;
        boolean z = this.T;
        npa npaVar = g13.c;
        if (z && this.K) {
            int iG = this.J.v;
            while (iG > 0) {
                if (this.J.s(iG) == 202 && e77.i(this.J.t(iG), npaVar)) {
                    Object objQ = this.J.q(iG);
                    objQ.getClass();
                    scb scbVar2 = (scb) objQ;
                    this.L = scbVar2;
                    return scbVar2;
                }
                cvf cvfVar = this.J;
                iG = cvfVar.G(cvfVar.b, iG);
            }
        }
        if (this.H.c > 0) {
            while (i > 0) {
                if (this.H.i(i) == 202) {
                    yuf yufVar = this.H;
                    if (e77.i(yufVar.p(yufVar.b, i), npaVar)) {
                        a3a a3aVar = this.v;
                        if (a3aVar == null || (scbVar = (scb) a3aVar.b(i)) == null) {
                            yuf yufVar2 = this.H;
                            Object objB = yufVar2.b(yufVar2.b, i);
                            objB.getClass();
                            scbVar = (scb) objB;
                        }
                        this.L = scbVar;
                        return scbVar;
                    }
                }
                i = this.H.q(i);
            }
        }
        scb scbVar3 = this.u;
        this.L = scbVar3;
        return scbVar3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n0() {
        this.m = 0;
        this.H = this.c.m();
        c0(100, 0, null, null);
        l13 l13Var = this.b;
        l13Var.w();
        this.B = true;
        scb scbVarJ = l13Var.j();
        this.U = l13Var.h();
        this.x.c(this.w ? 1 : 0);
        this.w = g(scbVarJ);
        this.L = null;
        if (!this.q) {
            this.q = l13Var.f();
        }
        boolean zG = this.D;
        if (!zG) {
            zG = l13Var.g();
            this.D = zG;
        }
        if (zG) {
            zk4 zk4VarA = p13.a();
            zk4VarA.getClass();
            scbVarJ = scbVarJ.j(zk4VarA, new s6g(E()));
        }
        this.u = scbVarJ;
        Set set = (Set) e9e.z(scbVarJ, f37.a);
        if (set != null) {
            set.add(A());
            l13Var.r(set);
        }
    }

    public final r03 o() {
        if (!this.b.l()) {
            return null;
        }
        pw7 pw7VarW = bn1.w();
        pw7VarW.addAll(sy1.z(this.J));
        pw7VarW.addAll(sy1.x(this.H));
        pw7VarW.addAll(M());
        return new r03(bn1.n(pw7VarW), this.D);
    }

    public final boolean o0(f0d f0dVar, Object obj) {
        nu5 nu5Var = f0dVar.c;
        if (nu5Var == null) {
            return false;
        }
        int iB = this.H.a.b(v7h.J(nu5Var));
        if (!this.G || iB < this.H.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iV = v7h.V(iB, arrayList);
        if (iV < 0) {
            int i = -(iV + 1);
            if (!(obj instanceof m14)) {
                obj = null;
            }
            arrayList.add(i, new t87(f0dVar, iB, obj));
            return true;
        }
        t87 t87Var = (t87) arrayList.get(iV);
        if (!(obj instanceof m14)) {
            t87Var.c = null;
            return true;
        }
        Object obj2 = t87Var.c;
        if (obj2 == null) {
            t87Var.c = obj;
            return true;
        }
        if (obj2 instanceof z3a) {
            ((z3a) obj2).a(obj);
            return true;
        }
        z3a z3aVar = eod.a;
        z3a z3aVar2 = new z3a(2);
        z3aVar2.k(obj2);
        z3aVar2.k(obj);
        t87Var.c = z3aVar2;
        return true;
    }

    public final void p(y3a y3aVar, ut5 ut5Var) {
        ArrayList arrayList = this.s;
        hi2 hi2Var = this.g;
        if (this.G) {
            g13.a("Reentrant composition is not supported");
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.C = Long.hashCode(xyf.h().g());
            this.v = null;
            p0(y3aVar);
            byte b = 0;
            this.k = 0;
            this.G = true;
            hi2Var.getClass();
            try {
                n0();
                Object objL = L();
                if (objL != ut5Var && ut5Var != null) {
                    u0(ut5Var);
                }
                tu5 tu5Var = this.E;
                h4a h4aVarA = g07.a();
                h4aVarA.b(tu5Var);
                npa npaVar = g13.a;
                try {
                    if (ut5Var != null) {
                        e0(200, npaVar);
                        tl8.u(this, ut5Var);
                        r(false);
                    } else if (!this.w || objL == null || objL.equals(a13.a)) {
                        Z();
                    } else {
                        e0(200, npaVar);
                        bki.h(2, objL);
                        tl8.u(this, (ut5) objL);
                        r(false);
                    }
                    h4aVarA.m(h4aVarA.u - 1);
                    x();
                    this.G = false;
                    arrayList.clear();
                    if (!this.J.w) {
                        g13.a("Check failed");
                    }
                    z();
                    Trace.endSection();
                } catch (Throwable th) {
                    h4aVarA.m(h4aVarA.u - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    yy1.G(th2, new qu5(this, b));
                    throw th2;
                } catch (Throwable th3) {
                    this.G = false;
                    arrayList.clear();
                    a();
                    if (!this.J.w) {
                        g13.a("Check failed");
                    }
                    z();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void p0(y3a y3aVar) {
        ArrayList arrayList = this.s;
        for (int iG = bn1.G(arrayList); -1 < iG; iG--) {
            t87 t87Var = (t87) arrayList.get(iG);
            nu5 nu5Var = t87Var.a.c;
            nu5 nu5VarJ = nu5Var != null ? v7h.J(nu5Var) : null;
            if (nu5VarJ == null || !nu5VarJ.a()) {
                arrayList.remove(iG);
            } else {
                int i = t87Var.b;
                int i2 = nu5VarJ.a;
                if (i != i2) {
                    t87Var.b = i2;
                }
            }
        }
        Object[] objArr = y3aVar.b;
        Object[] objArr2 = y3aVar.c;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            f0d f0dVar = (f0d) obj;
                            nu5 nu5Var2 = f0dVar.c;
                            if (nu5Var2 != null) {
                                int i7 = v7h.J(nu5Var2).a;
                                if (obj2 == ya6.J) {
                                    obj2 = null;
                                }
                                arrayList.add(new t87(f0dVar, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        ul2.w0(arrayList, v7h.b);
    }

    public final void q(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        q(this.H.q(i), i2);
        if (this.H.l(i)) {
            Object objN = this.H.n(i);
            c13 c13Var = this.N;
            c13Var.c();
            c13Var.h.add(objN);
        }
    }

    public final void q0(int i, int i2) {
        if (v0(i) != i2) {
            if (i < 0) {
                y2a y2aVar = this.p;
                if (y2aVar == null) {
                    y2aVar = new y2a();
                    this.p = y2aVar;
                }
                y2aVar.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                iArr = new int[this.H.c];
                ze0.I0(-1, 0, 6, iArr);
                this.o = iArr;
            }
            iArr[i] = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0397  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r(boolean z) {
        long jRotateRight;
        b57 b57Var;
        int i;
        ArrayList arrayList;
        int i2;
        ?? r5;
        int i3;
        b57 b57Var2;
        int i4;
        z3a z3aVar;
        int i5;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i7;
        int i8;
        Object[] objArr;
        long[] jArr;
        int i9;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        Object[] objArr3;
        long[] jArr3;
        int i11;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        b57 b57Var3 = this.n;
        int i12 = b57Var3.a[b57Var3.b - 2] - 1;
        boolean z2 = this.T;
        jy1 jy1Var = a13.a;
        if (z2) {
            cvf cvfVar = this.J;
            int i13 = cvfVar.v;
            int iS = cvfVar.s(i13);
            Object objT = this.J.t(i13);
            Object objQ = this.J.q(i13);
            if (objT != null) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) (objT instanceof Enum ? ((Enum) objT).ordinal() : objT.hashCode())), 3);
            } else if (objQ == null || iS != 207 || objQ.equals(jy1Var)) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i12), 3) ^ ((long) iS), 3);
            } else {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i12), 3) ^ ((long) objQ.hashCode()), 3);
            }
            this.U = jRotateRight2;
        } else {
            yuf yufVar = this.H;
            int i14 = yufVar.i;
            int i15 = yufVar.i(i14);
            yuf yufVar2 = this.H;
            Object objP = yufVar2.p(yufVar2.b, i14);
            yuf yufVar3 = this.H;
            Object objB = yufVar3.b(yufVar3.b, i14);
            if (objP != null) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.U, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
            } else if (objB == null || i15 != 207 || objB.equals(jy1Var)) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i12), 3) ^ ((long) i15), 3);
            } else {
                this.U = Long.rotateRight(Long.rotateRight(this.U ^ ((long) i12), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.U = jRotateRight;
        }
        int i16 = this.l;
        xu5 xu5Var = this.j;
        ArrayList arrayList4 = this.s;
        c13 c13Var = this.N;
        if (xu5Var != null) {
            a3a a3aVar = xu5Var.e;
            int i17 = xu5Var.b;
            ArrayList arrayList5 = xu5Var.a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = xu5Var.d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i18 = 0; i18 < size; i18++) {
                    hashSet2.add(arrayList6.get(i18));
                }
                i2 = -1;
                z3a z3aVar2 = eod.a;
                z3a z3aVar3 = new z3a();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                i = 1;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < size3) {
                    qd7 qd7Var = (qd7) arrayList5.get(i19);
                    if (hashSet2.contains(qd7Var)) {
                        b57Var2 = b57Var3;
                        i4 = i19;
                        if (!z3aVar3.c(qd7Var)) {
                            int i22 = i20;
                            if (i22 < size2) {
                                qd7 qd7Var2 = (qd7) arrayList6.get(i22);
                                if (qd7Var2 != qd7Var) {
                                    b66 b66Var = (b66) a3aVar.b(qd7Var2.c);
                                    int i23 = b66Var != null ? b66Var.b : -1;
                                    z3aVar3.a(qd7Var2);
                                    i7 = i21;
                                    if (i23 != i7) {
                                        b66 b66Var2 = (b66) a3aVar.b(qd7Var2.c);
                                        int i24 = b66Var2 != null ? b66Var2.c : qd7Var2.d;
                                        z3aVar = z3aVar3;
                                        int i25 = i23 + i17;
                                        i5 = size2;
                                        int i26 = i7 + i17;
                                        i6 = i17;
                                        if (i24 > 0) {
                                            int i27 = c13Var.l;
                                            if (i27 > 0) {
                                                arrayList2 = arrayList5;
                                                if (c13Var.j == i25 - i27 && c13Var.k == i26 - i27) {
                                                    c13Var.l = i27 + i24;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            c13Var.c();
                                            c13Var.j = i25;
                                            c13Var.k = i26;
                                            c13Var.l = i24;
                                        } else {
                                            arrayList2 = arrayList5;
                                            c13Var.getClass();
                                        }
                                        if (i23 <= i7) {
                                            int i28 = i24;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i7 > i23) {
                                                Object[] objArr5 = a3aVar.c;
                                                long[] jArr5 = a3aVar.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i29 = 0;
                                                    while (true) {
                                                        long j = jArr5[i29];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i30 = 8 - ((~(i29 - length)) >>> 31);
                                                            int i31 = 0;
                                                            while (i31 < i30) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    b66 b66Var3 = (b66) objArr5[(i29 << 3) + i31];
                                                                    jArr2 = jArr5;
                                                                    int i32 = b66Var3.b;
                                                                    i10 = i23;
                                                                    if (i23 <= i32 && i32 < i10 + i28) {
                                                                        b66Var3.b = (i32 - i10) + i7;
                                                                    } else if (i10 + 1 <= i32 && i32 < i7) {
                                                                        b66Var3.b = i32 - i28;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i10 = i23;
                                                                }
                                                                j >>= 8;
                                                                i31++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i23 = i10;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i9 = i23;
                                                            if (i30 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i9 = i23;
                                                        }
                                                        if (i29 == length) {
                                                            break;
                                                        }
                                                        i29++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i23 = i9;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = a3aVar.c;
                                            long[] jArr6 = a3aVar.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i33 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i33];
                                                    int i34 = i24;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i35 = 8 - ((~(i33 - length2)) >>> 31);
                                                        int i36 = 0;
                                                        while (i36 < i35) {
                                                            if ((j2 & 255) < 128) {
                                                                i11 = i36;
                                                                b66 b66Var4 = (b66) objArr6[(i33 << 3) + i36];
                                                                objArr4 = objArr6;
                                                                int i37 = b66Var4.b;
                                                                jArr4 = jArr6;
                                                                if (i23 <= i37 && i37 < i23 + i34) {
                                                                    b66Var4.b = (i37 - i23) + i7;
                                                                } else if (i7 <= i37 && i37 < i23) {
                                                                    b66Var4.b = i37 + i34;
                                                                }
                                                            } else {
                                                                i11 = i36;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i36 = i11 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i35 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i33 == length2) {
                                                        break;
                                                    }
                                                    i33++;
                                                    arrayList4 = arrayList4;
                                                    i24 = i34;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i8 = i4;
                                    } else {
                                        z3aVar = z3aVar3;
                                        i5 = size2;
                                        i6 = i17;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i8 = i4;
                                } else {
                                    arrayList4 = arrayList4;
                                    z3aVar = z3aVar3;
                                    i5 = size2;
                                    i6 = i17;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i7 = i21;
                                    i8 = i4 + 1;
                                }
                                i20 = i22 + 1;
                                b66 b66Var5 = (b66) a3aVar.b(qd7Var2.c);
                                int i38 = i7 + (b66Var5 != null ? b66Var5.c : qd7Var2.d);
                                i19 = i8;
                                xu5Var = xu5Var;
                                z3aVar3 = z3aVar;
                                size2 = i5;
                                i17 = i6;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i21 = i38;
                                b57Var3 = b57Var2;
                            } else {
                                i20 = i22;
                                b57Var3 = b57Var2;
                                i19 = i4;
                            }
                        }
                    } else {
                        b57Var2 = b57Var3;
                        b66 b66Var6 = (b66) a3aVar.b(qd7Var.c);
                        int i39 = b66Var6 != null ? b66Var6.b : -1;
                        int i40 = qd7Var.c;
                        i4 = i19;
                        c13Var.f(i39 + i17, qd7Var.d);
                        xu5Var.a(i40, 0);
                        c13Var.f = (i40 - c13Var.a.H.g) + c13Var.f;
                        this.H.r(i40);
                        Q();
                        this.H.s();
                        v7h.m0(arrayList4, i40, this.H.b[(i40 * 5) + 3] + i40);
                    }
                    i19 = i4 + 1;
                    b57Var3 = b57Var2;
                }
                b57Var = b57Var3;
                arrayList = arrayList4;
                c13Var.c();
                if (arrayList5.size() > 0) {
                    yuf yufVar4 = this.H;
                    c13Var.f = (yufVar4.h - c13Var.a.H.g) + c13Var.f;
                    yufVar4.t();
                }
            } else {
                b57Var = b57Var3;
                i = 1;
                arrayList = arrayList4;
                i2 = -1;
            }
        } else {
            b57Var = b57Var3;
            i = 1;
            arrayList = arrayList4;
            i2 = -1;
        }
        boolean z3 = this.T;
        if (!z3) {
            yuf yufVar5 = this.H;
            int i41 = yufVar5.m - yufVar5.l;
            if (i41 > 0) {
                if (i41 > 0) {
                    c13Var.d(false);
                    c13Var.e();
                    mra mraVar = c13Var.b.g;
                    mraVar.n0(era.c);
                    mraVar.t[mraVar.u - mraVar.r[mraVar.s - 1].a] = i41;
                } else {
                    c13Var.getClass();
                }
            }
        }
        int i42 = this.k;
        while (true) {
            yuf yufVar6 = this.H;
            if (yufVar6.k > 0 || (i3 = yufVar6.g) == yufVar6.h) {
                break;
            }
            Q();
            c13Var.f(i42, this.H.s());
            v7h.m0(arrayList, i3, this.H.g);
        }
        if (z3) {
            if (z) {
                rf5 rf5Var = this.P;
                mra mraVar2 = rf5Var.s;
                if (mraVar2.s == 0) {
                    g13.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                mra mraVar3 = rf5Var.r;
                jra[] jraVarArr = mraVar2.r;
                int i43 = mraVar2.s - 1;
                mraVar2.s = i43;
                jra jraVar = jraVarArr[i43];
                jraVarArr[i43] = null;
                mraVar3.n0(jraVar);
                Object[] objArr7 = mraVar2.v;
                Object[] objArr8 = mraVar3.v;
                int i44 = mraVar3.w;
                int i45 = jraVar.b;
                int i46 = mraVar2.w;
                int i47 = i46 - i45;
                System.arraycopy(objArr7, i47, objArr8, i44 - i45, i46 - i47);
                Object[] objArr9 = mraVar2.v;
                int i48 = mraVar2.w;
                Arrays.fill(objArr9, i48 - i45, i48, (Object) null);
                int[] iArr = mraVar2.t;
                int[] iArr2 = mraVar3.t;
                int i49 = mraVar3.u;
                int i50 = jraVar.a;
                int i51 = mraVar2.u;
                ze0.y0(i49 - i50, i51 - i50, i51, iArr, iArr2);
                mraVar2.w -= i45;
                mraVar2.u -= i50;
                i16 = i;
            }
            yuf yufVar7 = this.H;
            if (yufVar7.k <= 0) {
                gpb.a("Unbalanced begin/end empty");
            }
            yufVar7.k--;
            cvf cvfVar2 = this.J;
            int i52 = cvfVar2.v;
            cvfVar2.k();
            if (this.H.k <= 0) {
                int i53 = (-2) - i52;
                this.J.l();
                this.J.f(i);
                nu5 nu5Var = this.O;
                boolean zM0 = this.P.r.m0();
                zuf zufVar = this.I;
                if (zM0) {
                    c13Var.b();
                    r5 = 0;
                    c13Var.d(false);
                    c13Var.e();
                    c13Var.c();
                    mra mraVar4 = c13Var.b.g;
                    mraVar4.n0(pqa.c);
                    bv3.N(mraVar4, 0, nu5Var, 1, zufVar);
                } else {
                    rf5 rf5Var2 = this.P;
                    c13Var.b();
                    c13Var.d(false);
                    c13Var.e();
                    c13Var.c();
                    mra mraVar5 = c13Var.b.g;
                    mraVar5.n0(qqa.c);
                    bv3.O(mraVar5, nu5Var, zufVar, rf5Var2);
                    this.P = new rf5();
                    r5 = 0;
                }
                this.T = r5;
                if (this.c.t != 0) {
                    q0(i53, r5);
                    r0(i53, i16);
                }
            }
        } else {
            if (z) {
                c13Var.a();
            }
            int i54 = c13Var.a.H.i;
            b57 b57Var4 = c13Var.d;
            int i55 = i2;
            if (b57Var4.a(i55) > i54) {
                g13.a("Missed recording an endGroup");
            }
            if (b57Var4.a(i55) == i54) {
                c13Var.d(false);
                b57Var4.b();
                c13Var.b.g.n0(jqa.c);
            }
            int i56 = this.H.i;
            if (i16 != v0(i56)) {
                r0(i56, i16);
            }
            if (z) {
                i16 = 1;
            }
            this.H.e();
            c13Var.c();
        }
        xu5 xu5Var2 = (xu5) bki.R(this.i);
        if (xu5Var2 != null && !z3) {
            xu5Var2.c++;
        }
        this.j = xu5Var2;
        this.k = b57Var.b() + i16;
        this.m = b57Var.b();
        this.l = b57Var.b() + i16;
    }

    public final void r0(int i, int i2) {
        int iV0 = v0(i);
        if (iV0 != i2) {
            int i3 = i2 - iV0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iV1 = v0(i) + i3;
                q0(i, iV1);
                for (int i4 = size; -1 < i4; i4--) {
                    xu5 xu5Var = (xu5) arrayList.get(i4);
                    if (xu5Var != null && xu5Var.a(i, iV1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                yuf yufVar = this.H;
                if (i < 0) {
                    i = yufVar.i;
                } else if (yufVar.l(i)) {
                    return;
                } else {
                    i = this.H.q(i);
                }
            }
        }
    }

    public final void s() {
        r(false);
        f0d f0dVarC = C();
        if (f0dVarC != null) {
            int i = f0dVarC.b;
            if ((i & 1) != 0) {
                f0dVarC.b = i | 2;
            }
        }
    }

    public final scb s0(scb scbVar, scb scbVar2) {
        rcb rcbVarBuilder = scbVar.builder();
        rcbVarBuilder.putAll(scbVar2);
        scb scbVarJ = rcbVarBuilder.f();
        e0(204, g13.d);
        L();
        u0(scbVarJ);
        L();
        u0(scbVar2);
        r(false);
        return scbVarJ;
    }

    public final void t() {
        r(false);
    }

    public final void t0(Object obj) {
        if (obj instanceof w2d) {
            yu5 yu5Var = new yu5((w2d) obj, this.m - 1);
            if (this.T) {
                mra mraVar = this.N.b.g;
                mraVar.n0(uqa.c);
                bv3.M(mraVar, 0, yu5Var);
            }
            this.d.add(obj);
            obj = yu5Var;
        }
        u0(obj);
    }

    public final void u() {
        r(true);
    }

    public final void u0(Object obj) {
        if (this.T) {
            this.J.U(obj);
            return;
        }
        yuf yufVar = this.H;
        boolean z = yufVar.n;
        c13 c13Var = this.N;
        if (!z) {
            nu5 nu5VarA = yufVar.a(yufVar.i);
            mra mraVar = c13Var.b.g;
            mraVar.n0(bqa.c);
            bv3.N(mraVar, 0, nu5VarA, 1, obj);
            return;
        }
        int iD = (yufVar.l - bvf.d(yufVar.b, yufVar.i)) - 1;
        if (c13Var.a.H.i - c13Var.f >= 0) {
            c13Var.d(true);
            mra mraVar2 = c13Var.b.g;
            mraVar2.n0(oqa.g);
            bv3.M(mraVar2, 0, obj);
            mraVar2.t[mraVar2.u - mraVar2.r[mraVar2.s - 1].a] = iD;
            return;
        }
        yuf yufVar2 = this.H;
        nu5 nu5VarA2 = yufVar2.a(yufVar2.i);
        mra mraVar3 = c13Var.b.g;
        mraVar3.n0(oqa.f);
        bv3.N(mraVar3, 0, obj, 1, nu5VarA2);
        mraVar3.t[mraVar3.u - mraVar3.r[mraVar3.s - 1].a] = iD;
    }

    public final void v() {
        r(false);
    }

    public final int v0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.H.o(i) : i2;
        }
        y2a y2aVar = this.p;
        if (y2aVar == null || y2aVar.c(i) < 0) {
            return 0;
        }
        int iC = y2aVar.c(i);
        if (iC >= 0) {
            return y2aVar.c[iC];
        }
        p7b.q0("Cannot find value for key " + i);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[LOOP:0: B:14:0x003d->B:26:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[EDGE_INSN: B:27:0x0081->B:28:0x0082 BREAK  A[LOOP:0: B:14:0x003d->B:26:0x007e]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:59:0x0081 A[SYNTHETIC] */
    public final f0d w() {
        f0d f0dVar;
        nu5 nu5VarA;
        c16 c16Var;
        ArrayList arrayList = this.F;
        f0d f0dVar2 = bki.M(arrayList) ? (f0d) arrayList.remove(arrayList.size() - 1) : null;
        if (f0dVar2 != null) {
            f0dVar2.b &= -9;
            this.g.getClass();
            int i = this.C;
            l3a l3aVar = f0dVar2.f;
            if (l3aVar == null || (f0dVar2.b & 16) != 0) {
                c16Var = null;
                break;
            }
            Object[] objArr = l3aVar.b;
            int[] iArr = l3aVar.c;
            long[] jArr = l3aVar.a;
            byte b = 2;
            int length = jArr.length - 2;
            if (length < 0) {
                c16Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                c16Var = new c16(f0dVar2, i, l3aVar, b);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    c16Var = null;
                    break;
                }
                if (i2 == length) {
                    c16Var = null;
                    break;
                }
                i2++;
            }
            c13 c13Var = this.N;
            if (c16Var != null) {
                mra mraVar = c13Var.b.g;
                mraVar.n0(iqa.c);
                bv3.N(mraVar, 0, c16Var, 1, this.h);
            }
            int i6 = f0dVar2.b;
            if ((i6 & 512) != 0) {
                f0dVar2.b = i6 & (-513);
                mra mraVar2 = c13Var.b.g;
                mraVar2.n0(lqa.c);
                bv3.M(mraVar2, 0, f0dVar2);
                int i7 = f0dVar2.b;
                f0dVar2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    f0dVar2.b = i7 & (-1153);
                    if (this.z == this.H.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (f0dVar2 != null) {
            int i8 = f0dVar2.b;
            if ((i8 & 16) != 0 || ((i8 & 1) == 0 && !this.q)) {
                f0dVar = null;
            } else {
                if (f0dVar2.c == null) {
                    if (this.T) {
                        cvf cvfVar = this.J;
                        nu5VarA = cvfVar.b(cvfVar.v);
                    } else {
                        yuf yufVar = this.H;
                        nu5VarA = yufVar.a(yufVar.i);
                    }
                    f0dVar2.c = nu5VarA;
                }
                f0dVar2.b &= -5;
                f0dVar = f0dVar2;
            }
        } else {
            f0dVar = null;
        }
        r(false);
        return f0dVar;
    }

    public final void w0() {
        if (!this.r) {
            g13.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.T) {
            g13.a("useNode() called while inserting");
        }
        yuf yufVar = this.H;
        Object objN = yufVar.n(yufVar.i);
        c13 c13Var = this.N;
        c13Var.c();
        c13Var.h.add(objN);
        if (this.y && (objN instanceof g03)) {
            c13Var.b();
            c13Var.b.g.n0(ira.c);
        }
    }

    public final void x() {
        this.B = false;
        this.b.d();
        this.U = 0L;
        r(false);
        c13 c13Var = this.N;
        if (c13Var.c) {
            c13Var.d(false);
            c13Var.d(false);
            c13Var.b.g.n0(jqa.c);
            c13Var.c = false;
        }
        c13Var.b();
        if (c13Var.d.b != 0) {
            g13.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            g13.a("Start/end imbalance");
        }
        j();
        this.H.c();
        this.w = this.x.b() != 0;
    }

    public final void y(boolean z, xu5 xu5Var) {
        this.i.add(this.j);
        this.j = xu5Var;
        int i = this.l;
        b57 b57Var = this.n;
        b57Var.c(i);
        b57Var.c(this.m);
        b57Var.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void z() {
        zuf zufVar = new zuf();
        if (this.D) {
            zufVar.d();
        }
        if (this.b.e()) {
            zufVar.C = new a3a();
        }
        this.I = zufVar;
        cvf cvfVarO = zufVar.o();
        cvfVarO.f(true);
        this.J = cvfVarO;
    }
}
