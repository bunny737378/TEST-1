package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mp3 implements eo3 {
    public final fb5 a;
    public final sc3 b;
    public final da3 c;
    public final ba0 d;
    public final v4a e;
    public int f;
    public p4g g;
    public final p26 h;
    public final bm2 i;
    public final cvg j;
    public final cvg k;
    public final gy0 l;

    public mp3(fb5 fb5Var, List list, sc3 sc3Var, yb3 yb3Var) {
        this.a = fb5Var;
        this.b = sc3Var;
        u97 u97Var = (u97) yb3Var.R(akd.H);
        ja3 ja3Var = null;
        if (u97Var == null) {
            w46.r("Missing Job on Coroutine context: ", yb3Var);
            throw null;
        }
        da3 da3VarA = bv3.a(yb3Var.O(u97Var));
        this.c = da3VarA;
        this.d = new ba0(new ij0(this, ja3Var, (byte) 2), (byte) 11);
        this.e = new v4a();
        this.h = new p26((byte) 9);
        this.i = new bm2(this, list, da3VarA.q);
        final byte b = 0;
        this.j = new cvg(new et5(this) { // from class: fo3
            public final /* synthetic */ mp3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws IOException {
                byte b2 = b;
                mp3 mp3Var = this.t;
                switch (b2) {
                    case 0:
                        fb5 fb5Var2 = mp3Var.a;
                        File canonicalFile = ((File) fb5Var2.c.b()).getCanonicalFile();
                        synchronized (fb5.e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = fb5.d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new ib5(canonicalFile, fb5Var2.a, (r57) fb5Var2.b.j(canonicalFile), new bf0(canonicalFile, (byte) 11));
                    default:
                        return ((ib5) mp3Var.j.getValue()).c;
                }
            }
        });
        final byte b2 = 1;
        this.k = new cvg(new et5(this) { // from class: fo3
            public final /* synthetic */ mp3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws IOException {
                byte b3 = b2;
                mp3 mp3Var = this.t;
                switch (b3) {
                    case 0:
                        fb5 fb5Var2 = mp3Var.a;
                        File canonicalFile = ((File) fb5Var2.c.b()).getCanonicalFile();
                        synchronized (fb5.e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = fb5.d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new ib5(canonicalFile, fb5Var2.a, (r57) fb5Var2.b.j(canonicalFile), new bf0(canonicalFile, (byte) 11));
                    default:
                        return ((ib5) mp3Var.j.getValue()).c;
                }
            }
        });
        this.l = new gy0(da3VarA, new d2(this, (byte) 13), new e00((byte) 26), new vt(this, ja3Var, (byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        po3 po3Var;
        v4a v4aVar;
        if (la3Var instanceof po3) {
            po3Var = (po3) la3Var;
            int i = po3Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                po3Var.y = i - Integer.MIN_VALUE;
            } else {
                po3Var = new po3(this, la3Var);
            }
        } else {
            po3Var = new po3(this, la3Var);
        }
        Object obj = po3Var.w;
        int i2 = po3Var.y;
        if (i2 == 0) {
            d26.N(obj);
            v4a v4aVar2 = this.e;
            po3Var.v = v4aVar2;
            po3Var.y = 1;
            Object objC = v4aVar2.c(po3Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            v4aVar = v4aVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = po3Var.v;
            d26.N(obj);
        }
        try {
            int i3 = this.f - 1;
            this.f = i3;
            if (i3 == 0) {
                p4g p4gVar = this.g;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                this.g = null;
            }
            return woi.a;
        } finally {
            v4aVar.g(null);
        }
    }

    @Override // defpackage.eo3
    public final rg5 b() {
        return this.d;
    }

    @Override // defpackage.eo3
    public final Object c(ja3 ja3Var, ut5 ut5Var) {
        ick.O(this.c.q);
        return dtk.H(ja3Var, new lo3(this, ut5Var, (ja3) null));
    }

    public final r57 d() {
        return (r57) this.k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(xk9 xk9Var, la3 la3Var) {
        qo3 qo3Var;
        if (la3Var instanceof qo3) {
            qo3Var = (qo3) la3Var;
            int i = qo3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qo3Var.x = i - Integer.MIN_VALUE;
            } else {
                qo3Var = new qo3(this, la3Var);
            }
        } else {
            qo3Var = new qo3(this, la3Var);
        }
        Object obj = qo3Var.v;
        int i2 = qo3Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xk9Var.getClass();
            ro3 ro3Var = new ro3(this, xk9Var, null);
            qo3Var.x = 1;
            Object objH = dtk.H(qo3Var, ro3Var);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var) {
        so3 so3Var;
        v4a v4aVar;
        if (la3Var instanceof so3) {
            so3Var = (so3) la3Var;
            int i = so3Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                so3Var.y = i - Integer.MIN_VALUE;
            } else {
                so3Var = new so3(this, la3Var);
            }
        } else {
            so3Var = new so3(this, la3Var);
        }
        Object obj = so3Var.w;
        int i2 = so3Var.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            v4a v4aVar2 = this.e;
            so3Var.v = v4aVar2;
            so3Var.y = 1;
            Object objC = v4aVar2.c(so3Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            v4aVar = v4aVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4aVar = so3Var.v;
            d26.N(obj);
        }
        try {
            int i3 = this.f + 1;
            this.f = i3;
            if (i3 == 1) {
                this.g = i53.A(this.c, null, null, new vo3(this, ja3Var, (byte) 0), 3);
            }
            return woi.a;
        } finally {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r12 != r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        if (r12 == r7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(boolean r11, defpackage.ja3 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.yo3
            if (r0 == 0) goto L13
            r0 = r12
            yo3 r0 = (defpackage.yo3) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            yo3 r0 = new yo3
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.x
            int r1 = r0.z
            p26 r2 = r10.h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            defpackage.d26.N(r12)
            goto La9
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r6
        L37:
            defpackage.d26.N(r12)
            goto L90
        L3b:
            boolean r11 = r0.v
            c5g r1 = r0.w
            defpackage.d26.N(r12)
            goto L5e
        L43:
            defpackage.d26.N(r12)
            c5g r1 = r2.o()
            boolean r12 = r1 instanceof defpackage.coi
            if (r12 != 0) goto Lbd
            r57 r12 = r10.d()
            r0.w = r1
            r0.v = r11
            r0.z = r5
            java.lang.Object r12 = r12.b(r0)
            if (r12 == r7) goto La8
        L5e:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            boolean r8 = r1 instanceof defpackage.nn3
            if (r8 == 0) goto L6e
            r9 = r1
            nn3 r9 = (defpackage.nn3) r9
            int r9 = r9.a
            goto L6f
        L6e:
            r9 = -1
        L6f:
            if (r8 == 0) goto L74
            if (r12 != r9) goto L74
            return r1
        L74:
            ap3 r12 = new ap3
            r12.<init>(r10, r9, r6)
            if (r11 == 0) goto L93
            r57 r1 = r10.d()
            zo3 r3 = new zo3
            r3.<init>(r10, r12, r11, r6)
            r0.w = r6
            r0.v = r11
            r0.z = r4
            java.lang.Object r12 = r1.a(r0, r3)
            if (r12 == r7) goto La8
        L90:
            k3b r12 = (defpackage.k3b) r12
            goto Lab
        L93:
            r57 r1 = r10.d()
            bc2 r4 = new bc2
            r4.<init>(r5, r6, r10, r12)
            r0.w = r6
            r0.v = r11
            r0.z = r3
            java.lang.Object r12 = r1.d(r0, r4)
            if (r12 != r7) goto La9
        La8:
            return r7
        La9:
            k3b r12 = (defpackage.k3b) r12
        Lab:
            java.lang.Object r10 = r12.q
            c5g r10 = (defpackage.c5g) r10
            java.lang.Object r11 = r12.t
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lbc
            r2.G(r10)
        Lbc:
            return r10
        Lbd:
            java.lang.String r10 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.ds.r(r10)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp3.g(boolean, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ut5] */
    public final Object h(boolean z, ut5 ut5Var, la3 la3Var) {
        bp3 bp3Var;
        ?? r13;
        if (la3Var instanceof bp3) {
            bp3Var = (bp3) la3Var;
            int i = bp3Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bp3Var.z = i - Integer.MIN_VALUE;
            } else {
                bp3Var = new bp3(this, la3Var);
            }
        } else {
            bp3Var = new bp3(this, la3Var);
        }
        Object obj = bp3Var.x;
        int i2 = bp3Var.z;
        if (i2 == 0) {
            d26.N(obj);
            bp3Var.w = (ojg) ut5Var;
            bp3Var.v = z;
            bp3Var.z = 1;
            obj = null;
            r13 = ut5Var;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = bp3Var.v;
            ut5 ut5Var2 = (ut5) bp3Var.w;
            d26.N(obj);
            r13 = ut5Var2;
        }
        boolean z2 = z;
        ?? r9 = r13;
        yb3 yb3Var = this.c.q;
        fp3 fp3Var = new fp3(this, (mfc) obj, z2, r9, null);
        bp3Var.w = null;
        bp3Var.v = z2;
        bp3Var.z = 2;
        Object objT = i53.T(yb3Var, fp3Var, bp3Var);
        jc3 jc3Var = jc3.q;
        return objT == jc3Var ? jc3Var : objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        gp3 gp3Var;
        if (la3Var instanceof gp3) {
            gp3Var = (gp3) la3Var;
            int i = gp3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gp3Var.x = i - Integer.MIN_VALUE;
            } else {
                gp3Var = new gp3(this, la3Var);
            }
        } else {
            gp3Var = new gp3(this, la3Var);
        }
        Object obj = gp3Var.v;
        int i2 = gp3Var.x;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                p26 p26Var = this.h;
                if (p26Var.o() instanceof gd5) {
                    return p26Var.o();
                }
                gp3Var.x = 1;
                Object objH = dtk.H(gp3Var, new xo3(this, null));
                if (objH != obj2) {
                    objH = woi.a;
                }
                if (objH != obj2) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            gp3Var.x = 2;
            Object objG = g(false, gp3Var);
            return objG == obj2 ? obj2 : objG;
        } catch (Throwable th) {
            return new jyc(th, -1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z, la3 la3Var) {
        jp3 jp3Var;
        m1d m1dVar;
        if (la3Var instanceof jp3) {
            jp3Var = (jp3) la3Var;
            int i = jp3Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jp3Var.y = i - Integer.MIN_VALUE;
            } else {
                jp3Var = new jp3(this, la3Var);
            }
        } else {
            jp3Var = new jp3(this, la3Var);
        }
        Object obj2 = jp3Var.w;
        int i2 = jp3Var.y;
        if (i2 == 0) {
            d26.N(obj2);
            m1d m1dVar2 = new m1d();
            ib5 ib5Var = (ib5) this.j.getValue();
            lp3 lp3Var = new lp3(this, m1dVar2, obj, z, null);
            jp3Var.v = m1dVar2;
            jp3Var.y = 1;
            Object objB = ib5Var.b(lp3Var, jp3Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
            m1dVar = m1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m1dVar = jp3Var.v;
            d26.N(obj2);
        }
        return new Integer(m1dVar.q);
    }
}
