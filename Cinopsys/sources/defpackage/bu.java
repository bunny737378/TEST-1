package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.autofill.AutofillId;
import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bu implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public long A;
    public final a3a B;
    public e8e C;
    public boolean D;
    public final n0 E;
    public final gt q;
    public final bt t;
    public y63 u;
    public final ArrayList v = new ArrayList();
    public wt w = wt.q;
    public boolean x = true;
    public final rp1 y = rn3.d(1, 6, null);
    public a3a z;

    public bu(gt gtVar, bt btVar) {
        this.q = gtVar;
        this.t = btVar;
        new Handler(Looper.getMainLooper());
        a3a a3aVar = q47.a;
        a3aVar.getClass();
        this.z = a3aVar;
        this.B = new a3a();
        this.C = new e8e(gtVar.getSemanticsOwner().a(), a3aVar);
        this.E = new n0(this, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (defpackage.bf3.p(100, r0) == r4) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.au
            if (r0 == 0) goto L13
            r0 = r9
            au r0 = (defpackage.au) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            au r0 = new au
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            ip1 r1 = r0.v
            defpackage.d26.N(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            r8 = 0
            return r8
        L34:
            ip1 r1 = r0.v
            defpackage.d26.N(r9)
            goto L51
        L3a:
            defpackage.d26.N(r9)
            ip1 r9 = new ip1
            rp1 r1 = r8.y
            r9.<init>(r1)
        L44:
            r0.v = r9
            r0.y = r3
            java.lang.Object r1 = r9.a(r0)
            if (r1 == r4) goto L84
            r7 = r1
            r1 = r9
            r9 = r7
        L51:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L85
            r1.c()
            boolean r9 = r8.e()
            if (r9 == 0) goto L65
            r8.f()
        L65:
            gt r9 = r8.q
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.D
            if (r5 != 0) goto L78
            if (r9 == 0) goto L78
            r8.D = r3
            n0 r5 = r8.E
            r9.post(r5)
        L78:
            r0.v = r1
            r0.y = r2
            r5 = 100
            java.lang.Object r9 = defpackage.bf3.p(r5, r0)
            if (r9 != r4) goto L2b
        L84:
            return r4
        L85:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu.a(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0175 A[EDGE_INSN: B:105:0x0175->B:80:0x0175 BREAK  A[LOOP:4: B:47:0x00ea->B:78:0x016d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd A[LOOP:2: B:21:0x0071->B:42:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x016d A[LOOP:4: B:47:0x00ea->B:78:0x016d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0174 A[EDGE_INSN: B:99:0x0174->B:79:0x0174 BREAK  A[LOOP:2: B:21:0x0071->B:42:0x00cd], SYNTHETIC] */
    public final void b(p47 p47Var) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        p47 p47Var2 = p47Var;
        int[] iArr3 = p47Var2.b;
        long[] jArr = p47Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        e8e e8eVar = (e8e) this.B.b(i7);
                        ti tiVar = (ti) p47Var2.b(i7);
                        d8e d8eVarB = tiVar != null ? tiVar.b() : null;
                        if (d8eVarB == null) {
                            throw lra.g("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = d8eVarB.f;
                        y3a y3aVar = d8eVarB.d.q;
                        if (e8eVar == null) {
                            Object[] objArr = y3aVar.b;
                            long[] jArr2 = y3aVar.a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                k8e k8eVar = (k8e) objArr[(i10 << 3) + i12];
                                                k8e k8eVar2 = i8e.D;
                                                if (e77.i(k8eVar, k8eVar2)) {
                                                    Object objG = y3aVar.g(k8eVar2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    h(i8, String.valueOf(list != null ? (b40) ql2.M0(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 != length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    } else if (i10 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = y3aVar.b;
                            long[] jArr3 = y3aVar.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                k8e k8eVar3 = (k8e) objArr2[(i13 << 3) + i15];
                                                k8e k8eVar4 = i8e.D;
                                                if (e77.i(k8eVar3, k8eVar4)) {
                                                    Object objG2 = e8eVar.a.q.g(k8eVar4);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    b40 b40Var = list2 != null ? (b40) ql2.M0(list2) : null;
                                                    Object objG3 = y3aVar.g(k8eVar4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    b40 b40Var2 = list3 != null ? (b40) ql2.M0(list3) : null;
                                                    if (!e77.i(b40Var, b40Var2)) {
                                                        h(i8, String.valueOf(b40Var2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    } else if (i13 != length3) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    p47Var2 = p47Var;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            p47Var2 = p47Var;
            iArr3 = iArr;
        }
    }

    public final p47 d() {
        if (this.x) {
            this.x = false;
            this.z = jn4.G(this.q.getSemanticsOwner(), new mh((byte) 13));
            this.A = System.currentTimeMillis();
        }
        return this.z;
    }

    public final boolean e() {
        return this.u != null;
    }

    public final void f() {
        y63 y63Var = this.u;
        if (y63Var == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.v;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            v63 v63Var = (v63) arrayList.get(i);
            int iOrdinal = v63Var.c().ordinal();
            if (iOrdinal == 0) {
                z8a z8aVarB = v63Var.b();
                if (z8aVarB != null) {
                    ((x63) y63Var).d(z8aVarB.v());
                }
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return;
                }
                x63 x63Var = (x63) y63Var;
                AutofillId autofillIdB = x63Var.b(v63Var.a());
                if (autofillIdB != null) {
                    x63Var.e(autofillIdB);
                }
            }
        }
        ((x63) y63Var).a();
        arrayList.clear();
    }

    public final void g(d8e d8eVar, e8e e8eVar) {
        c6 c6Var = new c6((Object) e8eVar, (Object) this, (byte) 4);
        d8eVar.getClass();
        List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        int size = listI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listI.get(i2);
            if (d().a(((d8e) obj).f)) {
                c6Var.p(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listI2 = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            d8e d8eVar2 = (d8e) listI2.get(i3);
            p47 p47VarD = d();
            int i4 = d8eVar2.f;
            if (p47VarD.a(i4)) {
                a3a a3aVar = this.B;
                if (a3aVar.a(i4)) {
                    Object objB = a3aVar.b(i4);
                    if (objB == null) {
                        throw lra.g("node not present in pruned tree before this change");
                    }
                    g(d8eVar2, (e8e) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void h(int i, String str) {
        y63 y63Var;
        if (Build.VERSION.SDK_INT < 29 || (y63Var = this.u) == null) {
            return;
        }
        x63 x63Var = (x63) y63Var;
        AutofillId autofillIdB = x63Var.b(i);
        if (autofillIdB == null) {
            throw lra.g("Invalid content capture ID");
        }
        x63Var.f(autofillIdB, str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0178  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    public final void i(int i, d8e d8eVar) {
        gt5 gt5Var;
        z8a z8aVar;
        tr0 tr0VarW;
        AutofillId autofillIdC;
        b1d b1dVarA;
        String strF0;
        gt5 gt5Var2;
        if (e()) {
            y3a y3aVar = d8eVar.d.q;
            Object objG = y3aVar.g(i8e.F);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = (Boolean) objG;
            if (this.w == wt.q && e77.i(bool, Boolean.TRUE)) {
                Object objG2 = y3aVar.g(u7e.m);
                if (objG2 == null) {
                    objG2 = null;
                }
                k4 k4Var = (k4) objG2;
                if (k4Var != null && (gt5Var2 = (gt5) k4Var.b) != null) {
                }
            } else if (this.w == wt.t && e77.i(bool, Boolean.FALSE)) {
                Object objG3 = y3aVar.g(u7e.m);
                if (objG3 == null) {
                    objG3 = null;
                }
                k4 k4Var2 = (k4) objG3;
                if (k4Var2 != null && (gt5Var = (gt5) k4Var2.b) != null) {
                }
            }
            int i2 = d8eVar.f;
            y63 y63Var = this.u;
            if (y63Var == null || Build.VERSION.SDK_INT < 29 || (tr0VarW = bv3.w(this.q)) == null) {
                z8aVar = null;
            } else {
                d8e d8eVarL = d8eVar.l();
                int i3 = d8eVar.f;
                if (d8eVarL != null) {
                    autofillIdC = ((x63) y63Var).b(d8eVarL.f);
                    if (autofillIdC == null) {
                        z8aVar = null;
                    }
                } else {
                    autofillIdC = tr0VarW.c();
                }
                z8a z8aVarC = ((x63) y63Var).c(autofillIdC, i3);
                if (z8aVarC != null) {
                    w7e w7eVar = d8eVar.d;
                    k8e k8eVar = i8e.O;
                    y3a y3aVar2 = w7eVar.q;
                    if (y3aVar2.c(k8eVar)) {
                        z8aVar = null;
                    } else {
                        Bundle bundleI = z8aVarC.i();
                        if (bundleI != null) {
                            bundleI.putLong("android.view.contentcapture.EventTimestamp", this.A);
                            bundleI.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                        }
                        Object objG4 = y3aVar2.g(i8e.B);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        String str = (String) objG4;
                        if (str != null) {
                            z8aVarC.r(i3, str);
                        }
                        Object objG5 = y3aVar2.g(i8e.n);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        if (((Boolean) objG5) != null) {
                            z8aVarC.o("android.widget.ViewGroup");
                        }
                        Object objG6 = y3aVar2.g(i8e.D);
                        if (objG6 == null) {
                            objG6 = null;
                        }
                        List list = (List) objG6;
                        if (list != null) {
                            z8aVarC.o("android.widget.TextView");
                            z8aVarC.t(a78.a(list, "\n", null, 62));
                        }
                        Object objG7 = y3aVar2.g(i8e.H);
                        if (objG7 == null) {
                            objG7 = null;
                        }
                        b40 b40Var = (b40) objG7;
                        if (b40Var != null) {
                            z8aVarC.o("android.widget.EditText");
                            z8aVarC.t(b40Var);
                        }
                        Object objG8 = y3aVar2.g(i8e.a);
                        if (objG8 == null) {
                            objG8 = null;
                        }
                        List list2 = (List) objG8;
                        if (list2 != null) {
                            z8aVarC.p(a78.a(list2, "\n", null, 62));
                        }
                        Object objG9 = y3aVar2.g(i8e.A);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        hgd hgdVar = (hgd) objG9;
                        if (hgdVar != null && (strF0 = ick.F0(hgdVar.a)) != null) {
                            z8aVarC.o(strF0);
                        }
                        u4h u4hVarY = ick.Y(w7eVar);
                        if (u4hVarY != null) {
                            t4h t4hVar = u4hVarY.a;
                            t5h t5hVar = t4hVar.b;
                            w04 w04Var = t4hVar.g;
                            z8aVarC.u(w04Var.r0() * w04Var.b() * e6h.c(t5hVar.a.c));
                        }
                        gca gcaVarD = d8eVar.d();
                        if (gcaVarD == null) {
                            b1dVarA = b1d.e;
                        } else {
                            gca gcaVar = gcaVarD.q1().F ? gcaVarD : null;
                            if (gcaVar != null) {
                                b1dVarA = d8eVar.a(gcaVar);
                            } else {
                                b1dVarA = b1d.e;
                            }
                        }
                        float f = b1dVarA.a;
                        float f2 = b1dVarA.b;
                        z8aVarC.q((int) f, (int) f2, (int) (b1dVarA.c - f), (int) (b1dVarA.d - f2));
                        z8aVar = z8aVarC;
                    }
                } else {
                    z8aVar = null;
                }
            }
            if (z8aVar != null) {
                this.v.add(new v63(i2, this.A, w63.q, z8aVar));
            }
            List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
            int size = listI.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Object obj = listI.get(i5);
                if (d().a(((d8e) obj).f)) {
                    i(i4, (d8e) obj);
                    i4++;
                }
            }
        }
    }

    public final void j(d8e d8eVar) {
        if (e()) {
            this.v.add(new v63(d8eVar.f, this.A, w63.t, null));
            List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                j((d8e) listI.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005d A[LOOP:0: B:5:0x0017->B:15:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[EDGE_INSN: B:19:0x0060->B:16:0x0060 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005d], SYNTHETIC] */
    public final void k() {
        a3a a3aVar = this.B;
        a3aVar.c();
        p47 p47VarD = d();
        int[] iArr = p47VarD.b;
        Object[] objArr = p47VarD.c;
        long[] jArr = p47VarD.a;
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
                            int i4 = (i << 3) + i3;
                            a3aVar.j(iArr[i4], new e8e(((ti) objArr[i4]).b(), d()));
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
        this.C = new e8e(this.q.getSemanticsOwner().a(), d());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(ns7 ns7Var) {
        this.u = (y63) this.t.b();
        i(-1, this.q.getSemanticsOwner().a());
        f();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(ns7 ns7Var) {
        j(this.q.getSemanticsOwner().a());
        f();
        this.u = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.q.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.E);
        }
        this.u = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
