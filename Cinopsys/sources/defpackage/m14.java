package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m14 extends x5g implements d5g {
    public final et5 t;
    public final fzf u;
    public l14 v = new l14(xyf.h().g());

    public m14(et5 et5Var, fzf fzfVar) {
        this.t = et5Var;
        this.u = fzfVar;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.v;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        this.v = (l14) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        gt5 gt5VarE = xyf.h().e();
        if (gt5VarE != null) {
            gt5VarE.j(this);
        }
        syf syfVarH = xyf.h();
        return h((l14) xyf.f(this.v, syfVarH), syfVarH, true, this.t).f;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00a3 A[EDGE_INSN: B:109:0x00a3->B:33:0x00a3 BREAK  A[LOOP:1: B:15:0x0047->B:31:0x009c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c A[Catch: all -> 0x00b8, LOOP:1: B:15:0x0047->B:31:0x009c, LOOP_END, TryCatch #3 {all -> 0x00b8, blocks: (B:23:0x0076, B:25:0x008a, B:27:0x0090, B:33:0x00a3, B:31:0x009c), top: B:101:0x0076 }] */
    /* JADX WARN: Type inference failed for: r7v2, types: [k14] */
    public final l14 h(l14 l14Var, syf syfVar, boolean z, et5 et5Var) throws Throwable {
        fzf fzfVar;
        h07 h07Var;
        int i;
        l14 l14Var2 = l14Var;
        if (!l14Var2.d(this, syfVar)) {
            final l3a l3aVar = new l3a();
            fsc fscVar = gzf.a;
            final x47 x47Var = (x47) fscVar.get();
            if (x47Var == null) {
                x47Var = new x47();
                fscVar.s(x47Var);
            }
            final int i2 = x47Var.a;
            h4a h4aVarA = g07.a();
            Object[] objArr = h4aVarA.q;
            int i3 = h4aVarA.u;
            for (int i4 = 0; i4 < i3; i4++) {
                ((i07) objArr[i4]).a(this);
            }
            h07 h07Var2 = h07.a;
            try {
                x47Var.a = i2 + 1;
                Object objV = xw2.v(new gt5() { // from class: k14
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        if (obj == this.q) {
                            ds.r("A derived state calculation cannot read itself");
                            return null;
                        }
                        if (obj instanceof w5g) {
                            int i5 = x47Var.a - i2;
                            l3a l3aVar2 = l3aVar;
                            int iD = l3aVar2.d(obj);
                            l3aVar2.g(Math.min(i5, iD >= 0 ? l3aVar2.c[iD] : Integer.MAX_VALUE), obj);
                        }
                        return woi.a;
                    }
                }, et5Var);
                x47Var.a = i2;
                Object[] objArr2 = h4aVarA.q;
                int i5 = h4aVarA.u;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((i07) objArr2[i6]).b(this, objV);
                }
                Object obj = xyf.d;
                synchronized (obj) {
                    syf syfVarH = xyf.h();
                    Object obj2 = l14Var2.f;
                    if (obj2 == l14.h || (fzfVar = this.u) == null || !fzfVar.k(objV, obj2)) {
                        l14 l14Var3 = this.v;
                        synchronized (obj) {
                            y5g y5gVarK = xyf.k(l14Var3, this);
                            y5gVarK.a(l14Var3);
                            y5gVarK.a = syfVarH.g();
                            l14Var2 = (l14) y5gVarK;
                            l14Var2.e = l3aVar;
                            l14Var2.g = l14Var2.e(this, syfVarH);
                            l14Var2.f = objV;
                        }
                        return l14Var2;
                    }
                    l14Var2.e = l3aVar;
                    l14Var2.g = l14Var2.e(this, syfVarH);
                }
                x47 x47Var2 = (x47) gzf.a.get();
                if (x47Var2 == null || x47Var2.a != 0) {
                    return l14Var2;
                }
                xyf.h().m();
                synchronized (obj) {
                    syf syfVarH2 = xyf.h();
                    l14Var2.c = syfVarH2.g();
                    l14Var2.d = syfVarH2.h();
                    return l14Var2;
                }
            } catch (Throwable th) {
                Object[] objArr3 = h4aVarA.q;
                int i7 = h4aVarA.u;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((i07) objArr3[i8]).b(this, h07Var2);
                }
                throw th;
            }
        }
        if (z) {
            h4a h4aVarA2 = g07.a();
            Object[] objArr4 = h4aVarA2.q;
            int i9 = h4aVarA2.u;
            for (int i10 = 0; i10 < i9; i10++) {
                ((i07) objArr4[i10]).a(this);
            }
            h07 h07Var3 = h07.a;
            try {
                l3a l3aVar2 = l14Var2.e;
                fsc fscVar2 = gzf.a;
                x47 x47Var3 = (x47) fscVar2.get();
                if (x47Var3 == null) {
                    x47Var3 = new x47();
                    fscVar2.s(x47Var3);
                }
                int i11 = x47Var3.a;
                Object[] objArr5 = l3aVar2.b;
                int[] iArr = l3aVar2.c;
                long[] jArr = l3aVar2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j = jArr[i12];
                        h07Var = h07Var3;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i12 != length) {
                                break;
                                break;
                            }
                            i12++;
                            h07Var3 = h07Var;
                        } else {
                            int i13 = 8;
                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j & 255) < 128) {
                                    int i16 = (i12 << 3) + i15;
                                    try {
                                        i = i13;
                                        w5g w5gVar = (w5g) objArr5[i16];
                                        x47Var3.a = i11 + iArr[i16];
                                        gt5 gt5VarE = syfVar.e();
                                        if (gt5VarE != null) {
                                            gt5VarE.j(w5gVar);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Object[] objArr6 = h4aVarA2.q;
                                        int i17 = h4aVarA2.u;
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            ((i07) objArr6[i18]).b(this, h07Var);
                                        }
                                        throw th;
                                    }
                                } else {
                                    i = i13;
                                }
                                j >>= i;
                                i15++;
                                i13 = i;
                            }
                            if (i14 != i13) {
                                break;
                            }
                            if (i12 != length) {
                                break;
                            }
                            i12++;
                            h07Var3 = h07Var;
                        }
                    }
                } else {
                    h07Var = h07Var3;
                }
                x47Var3.a = i11;
                woi woiVar = woi.a;
                Object[] objArr7 = h4aVarA2.q;
                int i19 = h4aVarA2.u;
                for (int i20 = 0; i20 < i19; i20++) {
                    ((i07) objArr7[i20]).b(this, woiVar);
                }
            } catch (Throwable th3) {
                th = th3;
                h07Var = h07Var3;
            }
        }
        return l14Var2;
    }

    public final l14 i() {
        syf syfVarH = xyf.h();
        return h((l14) xyf.f(this.v, syfVarH), syfVarH, false, this.t);
    }

    public final boolean j(Object obj) {
        fzf fzfVar = this.u;
        if (fzfVar == null) {
            fzfVar = ya6.L;
        }
        return !fzfVar.k(i().f, obj);
    }

    public final String toString() {
        l14 l14Var = (l14) xyf.g(this.v, this);
        return "DerivedState(value=" + (l14Var.d(this, xyf.h()) ? String.valueOf(l14Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
