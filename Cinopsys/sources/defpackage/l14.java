package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l14 extends y5g {
    public static final Object h = new Object();
    public long c;
    public int d;
    public l3a e;
    public Object f;
    public int g;

    public l14(long j) {
        super(j);
        l3a l3aVar = qka.a;
        l3aVar.getClass();
        this.e = l3aVar;
        this.f = h;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        l14 l14Var = (l14) y5gVar;
        this.e = l14Var.e;
        this.f = l14Var.f;
        this.g = l14Var.g;
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new l14(j);
    }

    public final boolean d(m14 m14Var, syf syfVar) {
        boolean z;
        boolean z2;
        Object obj = xyf.d;
        synchronized (obj) {
            z = true;
            z2 = (this.c == syfVar.g() && this.d == syfVar.h()) ? false : true;
        }
        if (this.f == h || (z2 && this.g != e(m14Var, syfVar))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.c = syfVar.g();
            this.d = syfVar.h();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00db A[PHI: r13
      0x00db: PHI (r13v1 int) = (r13v0 int), (r13v2 int) binds: [B:31:0x00ae, B:39:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00de A[Catch: all -> 0x014f, LOOP:3: B:30:0x00a1->B:43:0x00de, LOOP_END, TryCatch #1 {all -> 0x014f, blocks: (B:13:0x0028, B:16:0x0035, B:18:0x0045, B:20:0x0053, B:22:0x005d, B:50:0x0114, B:25:0x0078, B:27:0x007c, B:30:0x00a1, B:32:0x00b0, B:34:0x00ba, B:36:0x00c0, B:37:0x00d0, B:47:0x00f8, B:43:0x00de, B:46:0x00ea, B:56:0x012f, B:59:0x013b), top: B:76:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7 A[EDGE_INSN: B:85:0x00e7->B:45:0x00e7 BREAK  A[LOOP:3: B:30:0x00a1->B:43:0x00de], SYNTHETIC] */
    public final int e(m14 m14Var, syf syfVar) {
        l3a l3aVar;
        int i;
        int i2;
        int iIdentityHashCode;
        long[] jArr;
        int i3;
        Object[] objArr;
        long j;
        int i4;
        y5g y5gVarF;
        synchronized (xyf.d) {
            l3aVar = this.e;
        }
        int i5 = 7;
        if (l3aVar.e == 0) {
            return 7;
        }
        h4a h4aVarA = g07.a();
        Object[] objArr2 = h4aVarA.q;
        int i6 = h4aVarA.u;
        for (int i7 = 0; i7 < i6; i7++) {
            ((i07) objArr2[i7]).a(m14Var);
        }
        h07 h07Var = h07.a;
        try {
            Object[] objArr3 = l3aVar.b;
            int[] iArr = l3aVar.c;
            long[] jArr2 = l3aVar.a;
            int length = jArr2.length - 2;
            if (length < 0) {
                iIdentityHashCode = i5;
                break;
            }
            iIdentityHashCode = 7;
            int i8 = 0;
            while (true) {
                long j2 = jArr2[i8];
                if ((((~j2) << i5) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8;
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    i3 = i5;
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j2 & 255) < 128) {
                            int i12 = (i8 << 3) + i11;
                            int i13 = i9;
                            w5g w5gVar = (w5g) objArr3[i12];
                            if (iArr[i12] != 1) {
                                i11 = i11;
                                objArr3 = objArr3;
                                j = j2;
                            } else {
                                if (w5gVar instanceof m14) {
                                    m14 m14Var2 = (m14) w5gVar;
                                    l14 l14VarH = m14Var2.h((l14) xyf.f(m14Var2.v, syfVar), syfVar, false, m14Var2.t);
                                    l3a l3aVar2 = l14VarH.e;
                                    Object[] objArr4 = l3aVar2.b;
                                    long[] jArr3 = l3aVar2.a;
                                    int length2 = jArr3.length - 2;
                                    if (length2 >= 0) {
                                        int i14 = 0;
                                        while (true) {
                                            long j3 = jArr3[i14];
                                            j = j2;
                                            int iIdentityHashCode2 = iIdentityHashCode;
                                            if ((((~j3) << i3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                for (int i16 = 0; i16 < i15; i16++) {
                                                    if ((j3 & 255) < 128) {
                                                        iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((w5g) objArr4[(i14 << 3) + i16]);
                                                    }
                                                    j3 >>= i13;
                                                }
                                                if (i15 != i13) {
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    break;
                                                }
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i14 != length2) {
                                                    break;
                                                }
                                                i14++;
                                                j2 = j;
                                                i13 = 8;
                                            } else {
                                                iIdentityHashCode = iIdentityHashCode2;
                                                if (i14 != length2) {
                                                    break;
                                                    break;
                                                }
                                                i14++;
                                                j2 = j;
                                                i13 = 8;
                                            }
                                        }
                                    } else {
                                        j = j2;
                                    }
                                    y5gVarF = l14VarH;
                                } else {
                                    j = j2;
                                    y5gVarF = xyf.f(w5gVar.b(), syfVar);
                                }
                                iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(y5gVarF)) * 31) + Long.hashCode(y5gVarF.a);
                            }
                            i4 = 8;
                        } else {
                            i11 = i11;
                            objArr3 = objArr3;
                            j = j2;
                            i4 = i9;
                        }
                        j2 = j >> i4;
                        i11++;
                        i9 = i4;
                        jArr2 = jArr2;
                        objArr3 = objArr3;
                    }
                    jArr = jArr2;
                    objArr = objArr3;
                    if (i10 != i9) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    i3 = i5;
                    objArr = objArr3;
                }
                if (i8 == length) {
                    i5 = iIdentityHashCode;
                    iIdentityHashCode = i5;
                    break;
                }
                i8++;
                i5 = i3;
                jArr2 = jArr;
                objArr3 = objArr;
            }
            woi woiVar = woi.a;
            Object[] objArr5 = h4aVarA.q;
            i = h4aVarA.u;
            for (int i17 = 0; i2 < i; i2++) {
                ((i07) objArr5[i2]).b(m14Var, woiVar);
            }
            return iIdentityHashCode;
        } finally {
            Object[] objArr6 = h4aVarA.q;
            i = h4aVarA.u;
            for (i2 = 0; i2 < i; i2++) {
                ((i07) objArr6[i2]).b(m14Var, h07Var);
            }
        }
    }
}
