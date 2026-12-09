package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d4a extends syf {
    public static final int[] n = new int[0];
    public final gt5 e;
    public final gt5 f;
    public int g;
    public z3a h;
    public ArrayList i;
    public wyf j;
    public int[] k;
    public int l;
    public boolean m;

    public d4a(long j, wyf wyfVar, gt5 gt5Var, gt5 gt5Var2) {
        super(j, wyfVar);
        this.e = gt5Var;
        this.f = gt5Var2;
        this.j = wyf.w;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (xyf.d) {
            this.j = this.j.m(j);
        }
    }

    public void B(z3a z3aVar) {
        this.h = z3aVar;
    }

    public d4a C(gt5 gt5Var, gt5 gt5Var2) {
        n8a n8aVar;
        if (this.c) {
            gpb.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            gpb.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = xyf.d;
        synchronized (obj) {
            long j = xyf.f;
            xyf.f = j + 1;
            xyf.e = xyf.e.m(j);
            wyf wyfVarD = d();
            r(wyfVarD.m(j));
            n8aVar = new n8a(j, xyf.a(wyfVarD, g() + 1, j), xyf.i(gt5Var, e(), true), xyf.j(gt5Var2, i()), this);
        }
        if (this.m || this.c) {
            return n8aVar;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = xyf.f;
            xyf.f = j2 + 1;
            s(j2);
            xyf.e = xyf.e.m(g());
        }
        r(xyf.a(d(), jG + 1, g()));
        return n8aVar;
    }

    @Override // defpackage.syf
    public final void b() {
        xyf.e = xyf.e.d(g()).b(this.j);
    }

    @Override // defpackage.syf
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (xyf.d) {
            o();
        }
        l();
    }

    @Override // defpackage.syf
    public int h() {
        return this.g;
    }

    @Override // defpackage.syf
    public gt5 i() {
        return this.f;
    }

    @Override // defpackage.syf
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[LOOP:0: B:17:0x0038->B:34:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090 A[EDGE_INSN: B:38:0x0090->B:35:0x0090 BREAK  A[LOOP:0: B:17:0x0038->B:34:0x008d], SYNTHETIC] */
    @Override // defpackage.syf
    public void l() {
        if (this.l <= 0) {
            gpb.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        z3a z3aVarX = x();
        if (z3aVarX != null) {
            if (this.m) {
                gpb.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = z3aVarX.b;
            long[] jArr = z3aVarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (y5g y5gVarB = ((w5g) objArr[(i2 << 3) + i4]).b(); y5gVarB != null; y5gVarB = y5gVarB.b) {
                                    long j2 = y5gVarB.a;
                                    if (j2 == jG || ql2.E0(this.j, Long.valueOf(j2))) {
                                        hnd hndVar = xyf.a;
                                        y5gVarB.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.syf
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.syf
    public void n(w5g w5gVar) {
        z3a z3aVarX = x();
        if (z3aVarX == null) {
            z3a z3aVar = eod.a;
            z3aVarX = new z3a();
            B(z3aVarX);
        }
        z3aVarX.a(w5gVar);
    }

    @Override // defpackage.syf
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            xyf.t(this.k[i]);
        }
        o();
    }

    @Override // defpackage.syf
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.syf
    public syf u(gt5 gt5Var) {
        o8a o8aVar;
        if (this.c) {
            gpb.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            gpb.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = xyf.d;
        synchronized (obj) {
            long j = xyf.f;
            xyf.f = j + 1;
            xyf.e = xyf.e.m(j);
            o8aVar = new o8a(j, xyf.a(d(), jG + 1, j), xyf.i(gt5Var, e(), true), this);
        }
        if (this.m || this.c) {
            return o8aVar;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = xyf.f;
            xyf.f = j2 + 1;
            s(j2);
            xyf.e = xyf.e.m(g());
        }
        r(xyf.a(d(), jG2 + 1, g()));
        return o8aVar;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (xyf.d) {
            long j = xyf.f;
            xyf.f = j + 1;
            s(j);
            xyf.e = xyf.e.m(g());
        }
        r(xyf.a(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013f A[EDGE_INSN: B:100:0x013f->B:74:0x013f BREAK  A[LOOP:4: B:63:0x0110->B:73:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd A[Catch: all -> 0x015c, LOOP:2: B:47:0x00ce->B:57:0x00fd, LOOP_END, TryCatch #0 {, blocks: (B:42:0x00b2, B:44:0x00c2, B:47:0x00ce, B:49:0x00da, B:51:0x00e4, B:53:0x00ea, B:54:0x00f5, B:60:0x0106, B:63:0x0110, B:65:0x011a, B:67:0x0124, B:69:0x012a, B:70:0x0134, B:73:0x013c, B:74:0x013f, B:76:0x0143, B:78:0x014a, B:79:0x0156, B:57:0x00fd), top: B:89:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:72:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x013c A[Catch: all -> 0x015c, LOOP:4: B:63:0x0110->B:73:0x013c, LOOP_END, TryCatch #0 {, blocks: (B:42:0x00b2, B:44:0x00c2, B:47:0x00ce, B:49:0x00da, B:51:0x00e4, B:53:0x00ea, B:54:0x00f5, B:60:0x0106, B:63:0x0110, B:65:0x011a, B:67:0x0124, B:69:0x012a, B:70:0x0134, B:73:0x013c, B:74:0x013f, B:76:0x0143, B:78:0x014a, B:79:0x0156, B:57:0x00fd), top: B:89:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0104 A[EDGE_INSN: B:95:0x0104->B:59:0x0104 BREAK  A[LOOP:2: B:47:0x00ce->B:57:0x00fd], SYNTHETIC] */
    public jn4 w() {
        List list;
        z3a z3aVar;
        long j;
        long j2;
        z3a z3aVarX = x();
        HashMap mapM = (z3aVarX == null || !z3aVarX.h()) ? null : xyf.m(xyf.k.b, this, xyf.e);
        mp4 mp4Var = mp4.q;
        synchronized (xyf.d) {
            xyf.v(this);
            if (z3aVarX == null || z3aVarX.d == 0) {
                b();
                u26 u26Var = xyf.k;
                z3a z3aVar2 = u26Var.h;
                xyf.u(u26Var, xyf.a);
                if (z3aVar2 == null || !z3aVar2.h()) {
                    list = mp4Var;
                    z3aVar = null;
                } else {
                    list = xyf.i;
                    z3aVar = z3aVar2;
                }
            } else {
                u26 u26Var2 = xyf.k;
                jn4 jn4VarZ = z(xyf.f, z3aVarX, mapM, xyf.e);
                if (!jn4VarZ.equals(uyf.r)) {
                    return jn4VarZ;
                }
                b();
                z3aVar = u26Var2.h;
                xyf.u(u26Var2, xyf.a);
                B(null);
                u26Var2.h = null;
                list = xyf.i;
            }
            this.m = true;
            if (z3aVar != null) {
                fod fodVar = new fod(z3aVar);
                if (!z3aVar.g()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((ut5) list.get(i)).p(fodVar, this);
                    }
                }
            }
            if (z3aVarX != null && z3aVarX.h()) {
                fod fodVar2 = new fod(z3aVarX);
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((ut5) list.get(i2)).p(fodVar2, this);
                }
            }
            synchronized (xyf.d) {
                p();
                xyf.d();
                if (z3aVar != null) {
                    Object[] objArr = z3aVar.b;
                    long[] jArr = z3aVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        j = 128;
                        while (true) {
                            long j3 = jArr[i3];
                            j2 = 255;
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i3 != length) {
                                    break;
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((j3 & 255) < 128) {
                                        xyf.p((w5g) objArr[(i3 << 3) + i5]);
                                    }
                                    j3 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 != length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        j = 128;
                        j2 = 255;
                    }
                } else {
                    j = 128;
                    j2 = 255;
                }
                if (z3aVarX != null) {
                    Object[] objArr2 = z3aVarX.b;
                    long[] jArr2 = z3aVarX.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j4 = jArr2[i6];
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length2) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j4 & j2) < j) {
                                        xyf.p((w5g) objArr2[(i6 << 3) + i8]);
                                    }
                                    j4 >>= 8;
                                }
                                if (i7 != 8) {
                                    break;
                                }
                                if (i6 != length2) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                }
                ArrayList arrayList = this.i;
                if (arrayList != null) {
                    int size3 = arrayList.size();
                    for (int i9 = 0; i9 < size3; i9++) {
                        xyf.p((w5g) arrayList.get(i9));
                    }
                }
                this.i = null;
            }
            return uyf.r;
        }
    }

    public z3a x() {
        return this.h;
    }

    @Override // defpackage.syf
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public gt5 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[LOOP:3: B:77:0x0199->B:78:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:85:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final jn4 z(long j, z3a z3aVar, HashMap map, wyf wyfVar) {
        ArrayList arrayList;
        ArrayList arrayListF1;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        w5g w5gVar;
        y5g y5gVar;
        wyf wyfVar2;
        Object[] objArr;
        long[] jArr;
        wyf wyfVar3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        y5g y5gVarR;
        y5g y5gVarD;
        wyf wyfVarL = d().m(g()).l(this.j);
        Object[] objArr3 = z3aVar.b;
        long[] jArr3 = z3aVar.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListF1 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            w5g w5gVar2 = (w5g) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            y5g y5gVarB = w5gVar2.b();
                            i3 = i6;
                            ArrayList arrayList4 = arrayList2;
                            y5g y5gVarR2 = xyf.r(y5gVarB, j, wyfVar);
                            ArrayList arrayList5 = arrayListF1;
                            j2 = j3;
                            if (y5gVarR2 == null || (y5gVarR = xyf.r(y5gVarB, g(), wyfVarL)) == null || y5gVarR.a == 1 || y5gVarR2.equals(y5gVarR)) {
                                wyfVar3 = wyfVarL;
                            } else {
                                wyfVar3 = wyfVarL;
                                y5g y5gVarR3 = xyf.r(y5gVarB, g(), d());
                                if (y5gVarR3 == null) {
                                    xyf.q();
                                    throw null;
                                }
                                if (map == null || (y5gVarD = (y5g) map.get(y5gVarR2)) == null) {
                                    y5gVarD = w5gVar2.d(y5gVarR, y5gVarR2, y5gVarR3);
                                }
                                if (y5gVarD == null) {
                                    return new tyf(this);
                                }
                                if (!y5gVarD.equals(y5gVarR3)) {
                                    if (y5gVarD.equals(y5gVarR2)) {
                                        ArrayList arrayList6 = arrayList4 == null ? new ArrayList() : arrayList4;
                                        arrayList6.add(new k3b(w5gVar2, y5gVarR2.c(g())));
                                        arrayListF1 = arrayList5 == null ? new ArrayList() : arrayList5;
                                        arrayListF1.add(w5gVar2);
                                        arrayList2 = arrayList6;
                                    } else {
                                        arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                        arrayList2.add(!y5gVarD.equals(y5gVarR) ? new k3b(w5gVar2, y5gVarD) : new k3b(w5gVar2, y5gVarR.c(g())));
                                    }
                                }
                                arrayListF1 = arrayList5;
                            }
                            arrayList2 = arrayList4;
                            arrayListF1 = arrayList5;
                        } else {
                            wyfVar3 = wyfVarL;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        wyfVarL = wyfVar3;
                    }
                    wyfVar2 = wyfVarL;
                    objArr = objArr3;
                    jArr = jArr3;
                    arrayList2 = arrayList2;
                    arrayListF1 = arrayListF1;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    wyfVar2 = wyfVarL;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    wyfVarL = wyfVar2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    k3b k3bVar = (k3b) arrayList2.get(i2);
                    w5gVar = (w5g) k3bVar.q;
                    y5gVar = (y5g) k3bVar.t;
                    y5gVar.a = j;
                    synchronized (xyf.d) {
                        y5gVar.b = w5gVar.b();
                        w5gVar.f(y5gVar);
                    }
                }
            }
            if (arrayListF1 != null) {
                size = arrayListF1.size();
                for (i = 0; i < size; i++) {
                    z3aVar.l((w5g) arrayListF1.get(i));
                }
                arrayList3 = this.i;
                if (arrayList3 != null) {
                    arrayListF1 = ql2.f1(arrayList3, arrayListF1);
                }
                this.i = arrayListF1;
            }
            return uyf.r;
        }
        arrayList = null;
        arrayListF1 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                k3b k3bVar2 = (k3b) arrayList2.get(i2);
                w5gVar = (w5g) k3bVar2.q;
                y5gVar = (y5g) k3bVar2.t;
                y5gVar.a = j;
                synchronized (xyf.d) {
                    y5gVar.b = w5gVar.b();
                    w5gVar.f(y5gVar);
                }
            }
        }
        if (arrayListF1 != null) {
            size = arrayListF1.size();
            while (i < size) {
                z3aVar.l((w5g) arrayListF1.get(i));
            }
            arrayList3 = this.i;
            if (arrayList3 != null) {
                arrayListF1 = ql2.f1(arrayList3, arrayListF1);
            }
            this.i = arrayListF1;
        }
        return uyf.r;
    }
}
