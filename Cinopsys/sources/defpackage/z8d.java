package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z8d {
    public final z8a a;
    public final hc3 b;
    public final e4a c;
    public final float d;
    public final s e;
    public final grd f;
    public final dqd g;
    public final eh7 h;
    public final ut5 i;
    public final v4a j;
    public final f4b k;
    public final m14 l;
    public final f4b m;
    public final f4b n;
    public final f4b o;
    public final f4b p;
    public long q;
    public final HashSet r;
    public final f4b s;
    public final yz t;
    public final ba0 u;

    public z8d(z8a z8aVar, hc3 hc3Var, e4a e4aVar, float f, s sVar, grd grdVar, dqd dqdVar, eh7 eh7Var, ut5 ut5Var, int i) {
        dqdVar = (i & 64) != 0 ? dqd.q : dqdVar;
        ut5Var = (i & 512) != 0 ? p8d.u : ut5Var;
        this.a = z8aVar;
        this.b = hc3Var;
        this.c = e4aVar;
        this.d = f;
        this.e = sVar;
        this.f = grdVar;
        this.g = dqdVar;
        this.h = eh7Var;
        this.i = ut5Var;
        this.j = new v4a();
        this.k = tl8.B(null);
        this.l = gzf.a(new s8d(this, (byte) 0));
        this.m = tl8.B(new rma(0L));
        this.n = tl8.B(new r47(0L));
        this.o = tl8.B(null);
        this.p = tl8.B(null);
        this.q = 0L;
        this.r = new HashSet();
        this.s = tl8.B(null);
        this.t = new yz(new rma(0L), ick.n, (Object) null, 12);
        this.u = e77.W(new s8d(this, (byte) 1));
    }

    public static bk7 a(z8d z8dVar, b1d b1dVar, List list, zqd zqdVar, m8d m8dVar, int i) {
        if ((i & 4) != 0) {
            zqdVar = zqd.t;
        }
        gt5 gt5Var = m8dVar;
        if ((i & 8) != 0) {
            gt5Var = q8d.t;
        }
        r8d r8dVar = new r8d(z8dVar, b1dVar, gt5Var);
        int iOrdinal = zqdVar.ordinal();
        Object obj = null;
        if (iOrdinal == 0) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                Object objPrevious = listIterator.previous();
                if (((Boolean) r8dVar.j(objPrevious)).booleanValue()) {
                    obj = objPrevious;
                    break;
                }
            }
            return (bk7) obj;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return null;
        }
        for (Object obj2 : list) {
            if (((Boolean) r8dVar.j(obj2)).booleanValue()) {
                obj = obj2;
                break;
            }
        }
        return (bk7) obj;
    }

    public final bk7 b() {
        Object value = this.k.getValue();
        Object obj = null;
        if (value == null) {
            return null;
        }
        ArrayList arrayListN = this.a.k().n();
        int size = arrayListN.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListN.get(i);
            i++;
            if (e77.i(((bk7) obj2).getKey(), value)) {
                obj = obj2;
                break;
            }
        }
        return (bk7) obj;
    }

    public final long c() {
        long jC;
        bk7 bk7VarB = b();
        if (bk7VarB == null) {
            return 0L;
        }
        int index = bk7VarB.getIndex();
        f4b f4bVar = this.o;
        Integer num = (Integer) f4bVar.getValue();
        f4b f4bVar2 = this.p;
        if (num == null || index != num.intValue() || ((Integer) f4bVar.getValue()) == null) {
            f4bVar.setValue(null);
            f4bVar2.setValue(null);
            jC = bk7VarB.c();
        } else {
            r47 r47Var = (r47) f4bVar2.getValue();
            jC = r47Var != null ? r47Var.a : bk7VarB.c();
        }
        long j = ((rma) this.m.getValue()).a;
        long j2 = ((r47) this.n.getValue()).a;
        long jH = h(rma.h(xg7.I((int) (j2 >> 32), (int) (j2 & 4294967295L)), xg7.I((int) (jC >> 32), (int) (jC & 4294967295L))));
        i(jH);
        return rma.i(j, jH);
    }

    public final dsa d() {
        return this.a.k().i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v18 java.lang.Object, still in use, count: 2, list:
          (r10v18 java.lang.Object) from 0x018f: INVOKE (r4v16 g8d), (r10v18 java.lang.Object) VIRTUAL call: g8d.j(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):java.lang.Object (m), WRAPPED] (LINE:400)
          (r10v18 java.lang.Object) from 0x019d: PHI (r10 I:??) = (r10v15 java.lang.Object), (r10v18 java.lang.Object) binds: [B:83:0x019c, B:116:0x019d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object e(defpackage.zqd r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8d.e(zqd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x014c A[Catch: all -> 0x01bf, TryCatch #2 {all -> 0x01bf, blocks: (B:15:0x003a, B:63:0x01b1, B:20:0x004f, B:56:0x0142, B:58:0x014c, B:60:0x0192, B:59:0x0189, B:23:0x0060, B:53:0x0111), top: B:75:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0189 A[Catch: all -> 0x01bf, TryCatch #2 {all -> 0x01bf, blocks: (B:15:0x003a, B:63:0x01b1, B:20:0x004f, B:56:0x0142, B:58:0x014c, B:60:0x0192, B:59:0x0189, B:23:0x0060, B:53:0x0111), top: B:75:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01ae, code lost:
    
        if (defpackage.bv3.V(1000, r1, r2) == r10) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [t4a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [t4a] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.bk7 r17, defpackage.bk7 r18, defpackage.la3 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8d.f(bk7, bk7, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, la3 la3Var, String str) {
        x8d x8dVar;
        Object obj;
        bk7 bk7Var;
        long j2;
        Object objB0;
        if (la3Var instanceof x8d) {
            x8dVar = (x8d) la3Var;
            int i = x8dVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                x8dVar.B = i - Integer.MIN_VALUE;
            } else {
                x8dVar = new x8d(this, la3Var);
            }
        } else {
            x8dVar = new x8d(this, la3Var);
        }
        Object obj2 = x8dVar.z;
        int i2 = x8dVar.B;
        if (i2 == 0) {
            d26.N(obj2);
            z8a z8aVar = this.a;
            ArrayList arrayListN = z8aVar.k().n();
            int size = arrayListN.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListN.get(i3);
                i3++;
            } while (!e77.i(((bk7) obj).getKey(), str));
            bk7Var = (bk7) obj;
            if (bk7Var != null) {
                long jC = bk7Var.c();
                dsa dsaVarD = d();
                dsaVarD.getClass();
                int iOrdinal = dsaVarD.ordinal();
                if (iOrdinal == 0) {
                    j2 = jC & 4294967295L;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    j2 = jC >> 32;
                }
                int i4 = (int) j2;
                if (i4 < 0) {
                    float f = i4;
                    x3g x3gVarE0 = ayc.e0(0.0f, 0.0f, null, 7);
                    x8dVar.v = this;
                    x8dVar.w = str;
                    x8dVar.x = bk7Var;
                    x8dVar.y = j;
                    x8dVar.B = 1;
                    switch (z8aVar.q) {
                        case 4:
                            objB0 = vbb.b0((ml7) z8aVar.t, f, x3gVarE0, x8dVar);
                            break;
                        default:
                            objB0 = vbb.b0((do7) z8aVar.t, f, x3gVarE0, x8dVar);
                            break;
                    }
                    jc3 jc3Var = jc3.q;
                    if (objB0 == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = x8dVar.y;
        bk7 bk7Var2 = x8dVar.x;
        str = x8dVar.w;
        z8d z8dVar = x8dVar.v;
        d26.N(obj2);
        bk7Var = bk7Var2;
        this = z8dVar;
        this.k.setValue(str);
        this.n.setValue(new r47(bk7Var.c()));
        this.q = j;
        return woi.a;
    }

    public final long h(long j) {
        boolean zJ = this.a.k().j();
        if (zJ) {
            j = nsh.s(j, d());
        } else if (zJ) {
            qp3.c();
            return 0L;
        }
        int iOrdinal = d().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                qp3.c();
                return 0L;
            }
            int iOrdinal2 = this.h.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    return nsh.s(j, dsa.t);
                }
                qp3.c();
                return 0L;
            }
        }
        return j;
    }

    public final long i(long j) {
        int iOrdinal = this.h.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return j;
        }
        qp3.c();
        return 0L;
    }
}
