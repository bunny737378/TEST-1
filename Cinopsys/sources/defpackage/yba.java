package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yba extends lca {
    public final rr9 c;
    public gca f;
    public bmb g;
    public bmb h;
    public boolean i;
    public final dm d = new dm((byte) 5);
    public final jg8 e = new jg8(2);
    public boolean j = true;
    public boolean k = true;

    public yba(rr9 rr9Var) {
        this.c = rr9Var;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.lca
    public final boolean a(jg8 jg8Var, dh7 dh7Var, q67 q67Var, boolean z) {
        dm dmVar;
        jg8 jg8Var2;
        Object obj;
        byte b;
        byte b2;
        super.a(jg8Var, dh7Var, q67Var, z);
        ?? K = this.c;
        if (K.F) {
            ?? h4aVar = 0;
            while (K != 0) {
                if (K instanceof nmb) {
                    this.f = vbb.h0((nmb) K);
                } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                    rr9 rr9Var = ((sz3) K).H;
                    int i = 0;
                    K = K;
                    h4aVar = h4aVar;
                    while (rr9Var != null) {
                        if ((rr9Var.u & 16) != 0) {
                            i++;
                            h4aVar = h4aVar;
                            if (i == 1) {
                                K = rr9Var;
                            } else {
                                if (h4aVar == 0) {
                                    h4aVar = new h4a(0, new rr9[16]);
                                }
                                if (K != 0) {
                                    h4aVar.b(K);
                                    K = 0;
                                }
                                h4aVar.b(rr9Var);
                            }
                        }
                        rr9Var = rr9Var.x;
                        K = K;
                        h4aVar = h4aVar;
                    }
                    if (i != 1) {
                    }
                }
                K = rn3.K(h4aVar);
            }
            if (this.f != null) {
                int iF = jg8Var.f();
                int i2 = 0;
                while (true) {
                    dmVar = this.d;
                    jg8Var2 = this.e;
                    if (i2 >= iF) {
                        break;
                    }
                    long jC = jg8Var.c(i2);
                    jmb jmbVar = (jmb) jg8Var.g(i2);
                    if (dmVar.c(jC)) {
                        long j = jmbVar.j();
                        jmb jmbVar2 = jmbVar;
                        long jG = jmbVar2.g();
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((jG & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            ArrayList arrayList = new ArrayList(jmbVar2.c().size());
                            List listC = jmbVar2.c();
                            int size = listC.size();
                            int i3 = 0;
                            while (i3 < size) {
                                fe6 fe6Var = (fe6) listC.get(i3);
                                List list = listC;
                                int i4 = i3;
                                long jC2 = fe6Var.c();
                                if ((((jC2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long jE = fe6Var.e();
                                    gca gcaVar = this.f;
                                    gcaVar.getClass();
                                    arrayList.add(new fe6(jE, gcaVar.c0(dh7Var, jC2, true), fe6Var.d(), fe6Var.b(), fe6Var.a()));
                                }
                                i3 = i4 + 1;
                                listC = list;
                                size = size;
                                jmbVar2 = jmbVar2;
                            }
                            gca gcaVar2 = this.f;
                            gcaVar2.getClass();
                            long jC0 = gcaVar2.c0(dh7Var, j, true);
                            gca gcaVar3 = this.f;
                            gcaVar3.getClass();
                            jg8Var2.d(jC, jmb.b(jmbVar2, gcaVar3.c0(dh7Var, jG, true), jC0, arrayList));
                        }
                    }
                    i2++;
                    iF = iF;
                }
                if (jg8Var2.f() == 0) {
                    dmVar.b();
                    this.a.i();
                    return true;
                }
                int iH = dmVar.h();
                while (true) {
                    iH--;
                    if (-1 >= iH) {
                        break;
                    }
                    long jE2 = dmVar.e(iH);
                    if (jg8Var.q) {
                        int i5 = jg8Var.v;
                        long[] jArr = jg8Var.t;
                        Object[] objArr = jg8Var.u;
                        int i6 = 0;
                        for (int i7 = 0; i7 < i5; i7++) {
                            Object obj2 = objArr[i7];
                            if (obj2 != wpa.D0) {
                                if (i7 != i6) {
                                    jArr[i6] = jArr[i7];
                                    objArr[i6] = obj2;
                                    objArr[i7] = null;
                                }
                                i6++;
                            }
                        }
                        jg8Var.q = false;
                        jg8Var.v = i6;
                    }
                    if (qt.d(jg8Var.t, jg8Var.v, jE2) < 0) {
                        dmVar.m(iH);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jg8Var2.f());
                int iF2 = jg8Var2.f();
                for (int i8 = 0; i8 < iF2; i8++) {
                    arrayList2.add(jg8Var2.g(i8));
                }
                bmb bmbVar = new bmb(arrayList2, q67Var);
                int size2 = arrayList2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size2) {
                        obj = null;
                        break;
                    }
                    Object obj3 = arrayList2.get(i9);
                    if (q67Var.a(((jmb) obj3).d())) {
                        obj = obj3;
                        break;
                    }
                    i9++;
                }
                jmb jmbVar3 = (jmb) obj;
                if (jmbVar3 != null) {
                    amb ambVar = amb.w;
                    if (!z) {
                        this.j = false;
                    } else if (!this.j && (jmbVar3.h() || jmbVar3.k() || q67Var.b() == ambVar)) {
                        gca gcaVar4 = this.f;
                        gcaVar4.getClass();
                        this.j = !q7b.T(gcaVar4.u, jmbVar3);
                    }
                    boolean z2 = q67Var.b() == ambVar || (b2 = bmbVar.f) == 10 || b2 == 11 || b2 == 12;
                    boolean z3 = this.j;
                    boolean z4 = this.i;
                    if (z3 == z4) {
                        b = bmbVar.f;
                        if (b != 4 && z4 && !this.k) {
                            bmbVar.f = (byte) 3;
                        } else if (b == 5 && z3 && jmbVar3.h()) {
                            bmbVar.f = (byte) 3;
                        }
                    } else if (z2) {
                        ArrayList arrayList3 = new ArrayList(arrayList2.size());
                        int size3 = arrayList2.size();
                        for (int i10 = 0; i10 < size3; i10++) {
                            jmb jmbVar4 = (jmb) arrayList2.get(i10);
                            arrayList3.add(new jmb(jmbVar4.d(), jmbVar4.p(), jmbVar4.g(), jmbVar4.h(), jmbVar4.i(), jmbVar4.l(), jmbVar4.j(), jmbVar4.k(), jmbVar4.q(), jmbVar4.o(), jmbVar4.c(), jmbVar4.n(), jmbVar4.m(), jmbVar4.f(), jmbVar4.e(), 0));
                        }
                        bmb bmbVar2 = new bmb(arrayList3, q67Var);
                        bmbVar2.f = this.j ? (byte) 4 : (byte) 5;
                        this.h = bmbVar2;
                    } else {
                        byte b3 = bmbVar.f;
                        if (b3 == 3 || b3 == 4 || b3 == 5) {
                            bmbVar.f = z3 ? (byte) 4 : (byte) 5;
                        } else {
                            b = bmbVar.f;
                            if (b != 4) {
                                if (b == 5) {
                                    bmbVar.f = (byte) 3;
                                }
                            } else if (b == 5) {
                                bmbVar.f = (byte) 3;
                            }
                        }
                    }
                }
                this.g = bmbVar;
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.lca
    public final void b(q67 q67Var) {
        super.b(q67Var);
        bmb bmbVar = this.g;
        if (bmbVar == null) {
            return;
        }
        this.i = this.j;
        List list = bmbVar.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            jmb jmbVar = (jmb) list.get(i);
            boolean z = (jmbVar.h() || (q67Var.a(jmbVar.d()) && this.j)) ? false : true;
            boolean z2 = q67Var.b() == amb.w;
            boolean z3 = (q67Var.b() == amb.q || q67Var.f()) ? false : true;
            if (z && (z2 || !z3)) {
                this.d.l(jmbVar.d());
            }
            i++;
        }
        this.j = false;
        this.k = bmbVar.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [h4a] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [h4a] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [rr9] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        h4a h4aVar = this.a;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((yba) objArr[i2]).c();
        }
        ?? K = this.c;
        ?? h4aVar2 = 0;
        while (K != 0) {
            if (K instanceof nmb) {
                ((nmb) K).W();
            } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                rr9 rr9Var = ((sz3) K).H;
                int i3 = 0;
                h4aVar2 = h4aVar2;
                K = K;
                while (rr9Var != null) {
                    if ((rr9Var.u & 16) != 0) {
                        i3++;
                        h4aVar2 = h4aVar2;
                        if (i3 == 1) {
                            K = rr9Var;
                        } else {
                            if (h4aVar2 == 0) {
                                h4aVar2 = new h4a(0, new rr9[16]);
                            }
                            if (K != 0) {
                                h4aVar2.b(K);
                                K = 0;
                            }
                            h4aVar2.b(rr9Var);
                        }
                    }
                    rr9Var = rr9Var.x;
                    h4aVar2 = h4aVar2;
                    K = K;
                }
                if (i3 != 1) {
                }
            }
            K = rn3.K(h4aVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(q67 q67Var) {
        ci7 ci7Var;
        jg8 jg8Var = this.e;
        boolean z = false;
        z = false;
        z = false;
        if (jg8Var.f() != 0) {
            rr9 rr9Var = this.c;
            if (rr9Var.F) {
                gca gcaVar = rr9Var.z;
                if ((gcaVar == null || (ci7Var = gcaVar.M) == null) ? false : ci7Var.K()) {
                    bmb bmbVar = this.g;
                    bmbVar.getClass();
                    gca gcaVar2 = this.f;
                    gcaVar2.getClass();
                    long j = gcaVar2.u;
                    ?? K = rr9Var;
                    ?? h4aVar = 0;
                    while (K != 0) {
                        if (K instanceof nmb) {
                            ((nmb) K).M(bmbVar, cmb.u, j);
                        } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var2 = ((sz3) K).H;
                            int i = 0;
                            K = K;
                            h4aVar = h4aVar;
                            while (rr9Var2 != null) {
                                if ((rr9Var2.u & 16) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K = rr9Var2;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar.b(K);
                                            K = 0;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                                rr9Var2 = rr9Var2.x;
                                K = K;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K = rn3.K(h4aVar);
                    }
                    if (rr9Var.F) {
                        h4a h4aVar2 = this.a;
                        Object[] objArr = h4aVar2.q;
                        int i2 = h4aVar2.u;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((yba) objArr[i3]).d(q67Var);
                        }
                    }
                    z = true;
                }
            }
        }
        b(q67Var);
        jg8Var.a();
        this.f = null;
        this.h = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [h4a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [h4a] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [rr9] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [rr9] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [rr9] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31, types: [rr9] */
    /* JADX WARN: Type inference failed for: r10v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [h4a] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [h4a] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [h4a] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27, types: [h4a] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30, types: [h4a] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34, types: [rr9] */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [h4a] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33, types: [h4a] */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [h4a] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v3, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [rr9] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final boolean e(q67 q67Var, boolean z) {
        Object obj;
        ci7 ci7Var;
        if (this.e.f() == 0) {
            return false;
        }
        ?? K = this.c;
        if (K.F) {
            gca gcaVar = K.z;
            if ((gcaVar == null || (ci7Var = gcaVar.M) == null) ? false : ci7Var.K()) {
                bmb bmbVar = this.g;
                bmbVar.getClass();
                gca gcaVar2 = this.f;
                gcaVar2.getClass();
                long j = gcaVar2.u;
                bmb bmbVar2 = this.h;
                cmb cmbVar = cmb.t;
                cmb cmbVar2 = cmb.q;
                if (bmbVar2 != null) {
                    ?? K2 = K;
                    ?? h4aVar = 0;
                    while (K2 != 0) {
                        if (K2 instanceof nmb) {
                            ((nmb) K2).M(bmbVar2, cmbVar2, j);
                        } else if ((K2.u & 16) != 0 && (K2 instanceof sz3)) {
                            rr9 rr9Var = ((sz3) K2).H;
                            int i = 0;
                            K2 = K2;
                            h4aVar = h4aVar;
                            while (rr9Var != null) {
                                if ((rr9Var.u & 16) != 0) {
                                    i++;
                                    h4aVar = h4aVar;
                                    if (i == 1) {
                                        K2 = rr9Var;
                                    } else {
                                        if (h4aVar == 0) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (K2 != 0) {
                                            h4aVar.b(K2);
                                            K2 = 0;
                                        }
                                        h4aVar.b(rr9Var);
                                    }
                                }
                                rr9Var = rr9Var.x;
                                K2 = K2;
                                h4aVar = h4aVar;
                            }
                            if (i != 1) {
                            }
                        }
                        K2 = rn3.K(h4aVar);
                    }
                    if (K.F) {
                        ?? K3 = K;
                        ?? h4aVar2 = 0;
                        while (K3 != 0) {
                            if (K3 instanceof nmb) {
                                ((nmb) K3).M(bmbVar2, cmbVar, j);
                            } else if ((K3.u & 16) != 0 && (K3 instanceof sz3)) {
                                rr9 rr9Var2 = ((sz3) K3).H;
                                int i2 = 0;
                                K3 = K3;
                                h4aVar2 = h4aVar2;
                                while (rr9Var2 != null) {
                                    if ((rr9Var2.u & 16) != 0) {
                                        i2++;
                                        h4aVar2 = h4aVar2;
                                        if (i2 == 1) {
                                            K3 = rr9Var2;
                                        } else {
                                            if (h4aVar2 == 0) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (K3 != 0) {
                                                h4aVar2.b(K3);
                                                K3 = 0;
                                            }
                                            h4aVar2.b(rr9Var2);
                                        }
                                    }
                                    rr9Var2 = rr9Var2.x;
                                    K3 = K3;
                                    h4aVar2 = h4aVar2;
                                }
                                if (i2 != 1) {
                                }
                            }
                            K3 = rn3.K(h4aVar2);
                        }
                    }
                    if (K.F) {
                        ?? K4 = K;
                        ?? h4aVar3 = 0;
                        while (K4 != 0) {
                            if (K4 instanceof nmb) {
                                ((nmb) K4).M(bmbVar2, cmb.u, j);
                            } else if ((K4.u & 16) != 0 && (K4 instanceof sz3)) {
                                rr9 rr9Var3 = ((sz3) K4).H;
                                int i3 = 0;
                                K4 = K4;
                                h4aVar3 = h4aVar3;
                                while (rr9Var3 != null) {
                                    if ((rr9Var3.u & 16) != 0) {
                                        i3++;
                                        h4aVar3 = h4aVar3;
                                        if (i3 == 1) {
                                            K4 = rr9Var3;
                                        } else {
                                            if (h4aVar3 == 0) {
                                                h4aVar3 = new h4a(0, new rr9[16]);
                                            }
                                            if (K4 != 0) {
                                                h4aVar3.b(K4);
                                                K4 = 0;
                                            }
                                            h4aVar3.b(rr9Var3);
                                        }
                                    }
                                    rr9Var3 = rr9Var3.x;
                                    K4 = K4;
                                    h4aVar3 = h4aVar3;
                                }
                                if (i3 != 1) {
                                }
                            }
                            K4 = rn3.K(h4aVar3);
                        }
                    }
                    obj = null;
                    this.h = null;
                } else {
                    obj = null;
                }
                ?? K5 = K;
                ?? h4aVar4 = obj;
                while (K5 != 0) {
                    if (K5 instanceof nmb) {
                        ((nmb) K5).M(bmbVar, cmbVar2, j);
                    } else if ((K5.u & 16) != 0 && (K5 instanceof sz3)) {
                        rr9 rr9Var4 = ((sz3) K5).H;
                        int i4 = 0;
                        K5 = K5;
                        h4aVar4 = h4aVar4;
                        while (rr9Var4 != null) {
                            if ((rr9Var4.u & 16) != 0) {
                                i4++;
                                h4aVar4 = h4aVar4;
                                if (i4 == 1) {
                                    K5 = rr9Var4;
                                } else {
                                    if (h4aVar4 == 0) {
                                        h4aVar4 = new h4a(0, new rr9[16]);
                                    }
                                    if (K5 != 0) {
                                        h4aVar4.b(K5);
                                        K5 = obj;
                                    }
                                    h4aVar4.b(rr9Var4);
                                }
                            }
                            rr9Var4 = rr9Var4.x;
                            K5 = K5;
                            h4aVar4 = h4aVar4;
                        }
                        if (i4 != 1) {
                        }
                    }
                    K5 = rn3.K(h4aVar4);
                }
                if (K.F) {
                    h4a h4aVar5 = this.a;
                    Object[] objArr = h4aVar5.q;
                    int i5 = h4aVar5.u;
                    for (int i6 = 0; i6 < i5; i6++) {
                        yba ybaVar = (yba) objArr[i6];
                        this.f.getClass();
                        ybaVar.e(q67Var, z);
                    }
                }
                if (K.F) {
                    ?? h4aVar6 = obj;
                    while (K != 0) {
                        if (K instanceof nmb) {
                            ((nmb) K).M(bmbVar, cmbVar, j);
                        } else if ((K.u & 16) != 0 && (K instanceof sz3)) {
                            rr9 rr9Var5 = ((sz3) K).H;
                            int i7 = 0;
                            h4aVar6 = h4aVar6;
                            K = K;
                            while (rr9Var5 != null) {
                                if ((rr9Var5.u & 16) != 0) {
                                    i7++;
                                    h4aVar6 = h4aVar6;
                                    if (i7 == 1) {
                                        K = rr9Var5;
                                    } else {
                                        if (h4aVar6 == 0) {
                                            h4aVar6 = new h4a(0, new rr9[16]);
                                        }
                                        if (K != 0) {
                                            h4aVar6.b(K);
                                            K = obj;
                                        }
                                        h4aVar6.b(rr9Var5);
                                    }
                                }
                                rr9Var5 = rr9Var5.x;
                                h4aVar6 = h4aVar6;
                                K = K;
                            }
                            if (i7 != 1) {
                            }
                        }
                        K = rn3.K(h4aVar6);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, p3a p3aVar) {
        dm dmVar = this.d;
        if (dmVar.c(j) && !p3aVar.f(this)) {
            dmVar.l(j);
            this.e.e(j);
        }
        h4a h4aVar = this.a;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((yba) objArr[i2]).f(j, p3aVar);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ")";
    }
}
