package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r5h extends rr9 implements qh7, nh4, b8e {
    public String G;
    public t5h H;
    public fn5 I;
    public pd8 J;
    public int K;
    public boolean L;
    public int M;
    public int N;
    public HashMap O;
    public r3b P;
    public o5h Q;
    public q5h R;

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        r3b r3bVarT1;
        q5h q5hVar = this.R;
        if (q5hVar == null) {
            r3bVarT1 = t1();
        } else {
            if (!q5hVar.c()) {
                q5hVar = null;
            }
            if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                r3bVarT1 = t1();
            }
        }
        r3bVarT1.c(og8Var);
        return r3bVarT1.a(i, og8Var.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        r3b r3bVarT1;
        if (this.F) {
            q5h q5hVar = this.R;
            if (q5hVar == null) {
                r3bVarT1 = t1();
            } else {
                if (!q5hVar.c()) {
                    q5hVar = null;
                }
                if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                    r3bVarT1 = t1();
                }
            }
            zv zvVar = r3bVarT1.k;
            if (zvVar == null) {
                m17.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.P + ", textSubstitution=" + this.R + ")");
                qp3.j();
                return;
            }
            my1 my1VarH = ei7Var.q.t.H();
            boolean z = r3bVarT1.l;
            if (z) {
                long j = r3bVarT1.m;
                my1VarH.j();
                my1VarH.o(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                t5h t5hVar = this.H;
                f2g f2gVar = t5hVar.a;
                j0h j0hVar = f2gVar.n;
                if (j0hVar == null) {
                    j0hVar = j0h.b;
                }
                j0h j0hVar2 = j0hVar;
                wie wieVar = f2gVar.o;
                if (wieVar == null) {
                    wieVar = wie.d;
                }
                wie wieVar2 = wieVar;
                qh4 qh4Var = f2gVar.q;
                if (qh4Var == null) {
                    qh4Var = zb5.a;
                }
                qh4 qh4Var2 = qh4Var;
                xo1 xo1VarB = t5hVar.b();
                if (xo1VarB != null) {
                    zvVar.k(my1VarH, xo1VarB, t5hVar.a.b.a(), wieVar2, j0hVar2, qh4Var2);
                } else {
                    long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    if (jE == 16) {
                        jE = t5hVar.c() != 16 ? t5hVar.c() : -72057594037927936L;
                    }
                    zvVar.j(my1VarH, jE, wieVar2, j0hVar2, qh4Var2);
                }
            } finally {
                if (z) {
                    my1VarH.q();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        r3b r3bVarT1;
        q5h q5hVar = this.R;
        if (q5hVar == null) {
            r3bVarT1 = t1();
        } else {
            if (!q5hVar.c()) {
                q5hVar = null;
            }
            if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                r3bVarT1 = t1();
            }
        }
        r3bVarT1.c(og8Var);
        return ick.A(((dw) r3bVarT1.d(og8Var.getLayoutDirection())).b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [gt5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [o5h] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        o5h o5hVar = this.Q;
        final byte b = 0;
        ?? r0 = o5hVar;
        if (o5hVar == null) {
            ?? r1 = new gt5(this) { // from class: o5h
                public final /* synthetic */ r5h t;

                {
                    this.t = this;
                }

                /* JADX WARN: Code duplicated, block: B:25:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:30:0x014d  */
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    u4h u4hVar;
                    ab9 ab9Var;
                    byte b2 = b;
                    u4h u4hVar2 = null;
                    boolean z = true;
                    r5h r5hVar = this.t;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            r3b r3bVarT1 = r5hVar.t1();
                            t5h t5hVarF = t5h.f(r5hVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214);
                            eh7 eh7Var = r3bVarT1.p;
                            if (eh7Var == null || (ab9Var = r3bVarT1.j) == null) {
                                u4hVar = null;
                            } else {
                                b40 b40Var = new b40(r3bVarT1.a);
                                if (r3bVarT1.k == null || r3bVarT1.o == null) {
                                    u4hVar = null;
                                } else {
                                    long j = r3bVarT1.q & (-8589934589L);
                                    int i = r3bVarT1.g;
                                    boolean z2 = r3bVarT1.f;
                                    int i2 = r3bVarT1.e;
                                    fn5 fn5Var = r3bVarT1.c;
                                    pd8 pd8Var = r3bVarT1.d;
                                    mp4 mp4Var = mp4.q;
                                    u4hVar = new u4h(new t4h(b40Var, t5hVarF, mp4Var, i, z2, i2, ab9Var, eh7Var, fn5Var, pd8Var, j), new q1a(new bm2(b40Var, t5hVarF, mp4Var, ab9Var, fn5Var, z2, pd8Var), j, r3bVarT1.g, r3bVarT1.e), r3bVarT1.m);
                                }
                            }
                            if (u4hVar != null) {
                                list.add(u4hVar);
                                u4hVar2 = u4hVar;
                            }
                            if (u4hVar2 == null) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            String str = ((b40) obj).t;
                            q5h q5hVar = r5hVar.R;
                            if (q5hVar == null) {
                                q5h q5hVar2 = new q5h(r5hVar.G, str);
                                r3b r3bVar = new r3b(str, r5hVar.H, r5hVar.I, r5hVar.J, r5hVar.K, r5hVar.L, r5hVar.M, r5hVar.N);
                                r3bVar.c(r5hVar.t1().j);
                                q5hVar2.d(r3bVar);
                                r5hVar.R = q5hVar2;
                            } else if (!e77.i(str, q5hVar.b())) {
                                q5hVar.f(str);
                                r3b r3bVarA = q5hVar.a();
                                if (r3bVarA != null) {
                                    t5h t5hVar = r5hVar.H;
                                    fn5 fn5Var2 = r5hVar.I;
                                    pd8 pd8Var2 = r5hVar.J;
                                    int i3 = r5hVar.K;
                                    boolean z3 = r5hVar.L;
                                    int i4 = r5hVar.M;
                                    int i5 = r5hVar.N;
                                    r3bVarA.a = str;
                                    r3bVarA.b = t5hVar;
                                    r3bVarA.c = fn5Var2;
                                    r3bVarA.d = pd8Var2;
                                    r3bVarA.e = i3;
                                    r3bVarA.f = z3;
                                    r3bVarA.g = i4;
                                    r3bVarA.h = i5;
                                    r3bVarA.t = (r3bVarA.t << 2) | 2;
                                    r3bVarA.k = null;
                                    r3bVarA.o = null;
                                    r3bVarA.p = null;
                                    r3bVarA.r = -1;
                                    r3bVarA.s = -1;
                                    r3bVarA.u = false;
                                    r3bVarA.q = h63.h(0, 0, 0, 0);
                                    r3bVarA.m = 0L;
                                    r3bVarA.l = false;
                                }
                            }
                            leg.v0(r5hVar);
                            bf3.L(r5hVar);
                            leg.u0(r5hVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            q5h q5hVar3 = r5hVar.R;
                            if (q5hVar3 != null) {
                                q5hVar3.e(zBooleanValue);
                                leg.v0(r5hVar);
                                bf3.L(r5hVar);
                                leg.u0(r5hVar);
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.Q = r1;
            r0 = r1;
        }
        j8e.v(l8eVar, new b40(this.G));
        q5h q5hVar = this.R;
        if (q5hVar != null) {
            boolean zC = q5hVar.c();
            k8e k8eVar = i8e.F;
            hd7[] hd7VarArr = j8e.a;
            hd7 hd7Var = hd7VarArr[19];
            Boolean boolValueOf = Boolean.valueOf(zC);
            k8eVar.getClass();
            l8eVar.b(k8eVar, boolValueOf);
            b40 b40Var = new b40(q5hVar.b());
            k8e k8eVar2 = i8e.E;
            hd7 hd7Var2 = hd7VarArr[18];
            k8eVar2.getClass();
            l8eVar.b(k8eVar2, b40Var);
        }
        final byte b2 = 1;
        l8eVar.b(u7e.l, new k4(null, new gt5(this) { // from class: o5h
            public final /* synthetic */ r5h t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:30:0x014d  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                u4h u4hVar;
                ab9 ab9Var;
                byte b3 = b2;
                u4h u4hVar2 = null;
                boolean z = true;
                r5h r5hVar = this.t;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        r3b r3bVarT1 = r5hVar.t1();
                        t5h t5hVarF = t5h.f(r5hVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214);
                        eh7 eh7Var = r3bVarT1.p;
                        if (eh7Var == null || (ab9Var = r3bVarT1.j) == null) {
                            u4hVar = null;
                        } else {
                            b40 b40Var2 = new b40(r3bVarT1.a);
                            if (r3bVarT1.k == null || r3bVarT1.o == null) {
                                u4hVar = null;
                            } else {
                                long j = r3bVarT1.q & (-8589934589L);
                                int i = r3bVarT1.g;
                                boolean z2 = r3bVarT1.f;
                                int i2 = r3bVarT1.e;
                                fn5 fn5Var = r3bVarT1.c;
                                pd8 pd8Var = r3bVarT1.d;
                                mp4 mp4Var = mp4.q;
                                u4hVar = new u4h(new t4h(b40Var2, t5hVarF, mp4Var, i, z2, i2, ab9Var, eh7Var, fn5Var, pd8Var, j), new q1a(new bm2(b40Var2, t5hVarF, mp4Var, ab9Var, fn5Var, z2, pd8Var), j, r3bVarT1.g, r3bVarT1.e), r3bVarT1.m);
                            }
                        }
                        if (u4hVar != null) {
                            list.add(u4hVar);
                            u4hVar2 = u4hVar;
                        }
                        if (u4hVar2 == null) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        String str = ((b40) obj).t;
                        q5h q5hVar2 = r5hVar.R;
                        if (q5hVar2 == null) {
                            q5h q5hVar3 = new q5h(r5hVar.G, str);
                            r3b r3bVar = new r3b(str, r5hVar.H, r5hVar.I, r5hVar.J, r5hVar.K, r5hVar.L, r5hVar.M, r5hVar.N);
                            r3bVar.c(r5hVar.t1().j);
                            q5hVar3.d(r3bVar);
                            r5hVar.R = q5hVar3;
                        } else if (!e77.i(str, q5hVar2.b())) {
                            q5hVar2.f(str);
                            r3b r3bVarA = q5hVar2.a();
                            if (r3bVarA != null) {
                                t5h t5hVar = r5hVar.H;
                                fn5 fn5Var2 = r5hVar.I;
                                pd8 pd8Var2 = r5hVar.J;
                                int i3 = r5hVar.K;
                                boolean z3 = r5hVar.L;
                                int i4 = r5hVar.M;
                                int i5 = r5hVar.N;
                                r3bVarA.a = str;
                                r3bVarA.b = t5hVar;
                                r3bVarA.c = fn5Var2;
                                r3bVarA.d = pd8Var2;
                                r3bVarA.e = i3;
                                r3bVarA.f = z3;
                                r3bVarA.g = i4;
                                r3bVarA.h = i5;
                                r3bVarA.t = (r3bVarA.t << 2) | 2;
                                r3bVarA.k = null;
                                r3bVarA.o = null;
                                r3bVarA.p = null;
                                r3bVarA.r = -1;
                                r3bVarA.s = -1;
                                r3bVarA.u = false;
                                r3bVarA.q = h63.h(0, 0, 0, 0);
                                r3bVarA.m = 0L;
                                r3bVarA.l = false;
                            }
                        }
                        leg.v0(r5hVar);
                        bf3.L(r5hVar);
                        leg.u0(r5hVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        q5h q5hVar4 = r5hVar.R;
                        if (q5hVar4 != null) {
                            q5hVar4.e(zBooleanValue);
                            leg.v0(r5hVar);
                            bf3.L(r5hVar);
                            leg.u0(r5hVar);
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        final byte b3 = 2;
        l8eVar.b(u7e.m, new k4(null, new gt5(this) { // from class: o5h
            public final /* synthetic */ r5h t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:30:0x014d  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                u4h u4hVar;
                ab9 ab9Var;
                byte b4 = b3;
                u4h u4hVar2 = null;
                boolean z = true;
                r5h r5hVar = this.t;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        r3b r3bVarT1 = r5hVar.t1();
                        t5h t5hVarF = t5h.f(r5hVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214);
                        eh7 eh7Var = r3bVarT1.p;
                        if (eh7Var == null || (ab9Var = r3bVarT1.j) == null) {
                            u4hVar = null;
                        } else {
                            b40 b40Var2 = new b40(r3bVarT1.a);
                            if (r3bVarT1.k == null || r3bVarT1.o == null) {
                                u4hVar = null;
                            } else {
                                long j = r3bVarT1.q & (-8589934589L);
                                int i = r3bVarT1.g;
                                boolean z2 = r3bVarT1.f;
                                int i2 = r3bVarT1.e;
                                fn5 fn5Var = r3bVarT1.c;
                                pd8 pd8Var = r3bVarT1.d;
                                mp4 mp4Var = mp4.q;
                                u4hVar = new u4h(new t4h(b40Var2, t5hVarF, mp4Var, i, z2, i2, ab9Var, eh7Var, fn5Var, pd8Var, j), new q1a(new bm2(b40Var2, t5hVarF, mp4Var, ab9Var, fn5Var, z2, pd8Var), j, r3bVarT1.g, r3bVarT1.e), r3bVarT1.m);
                            }
                        }
                        if (u4hVar != null) {
                            list.add(u4hVar);
                            u4hVar2 = u4hVar;
                        }
                        if (u4hVar2 == null) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        String str = ((b40) obj).t;
                        q5h q5hVar2 = r5hVar.R;
                        if (q5hVar2 == null) {
                            q5h q5hVar3 = new q5h(r5hVar.G, str);
                            r3b r3bVar = new r3b(str, r5hVar.H, r5hVar.I, r5hVar.J, r5hVar.K, r5hVar.L, r5hVar.M, r5hVar.N);
                            r3bVar.c(r5hVar.t1().j);
                            q5hVar3.d(r3bVar);
                            r5hVar.R = q5hVar3;
                        } else if (!e77.i(str, q5hVar2.b())) {
                            q5hVar2.f(str);
                            r3b r3bVarA = q5hVar2.a();
                            if (r3bVarA != null) {
                                t5h t5hVar = r5hVar.H;
                                fn5 fn5Var2 = r5hVar.I;
                                pd8 pd8Var2 = r5hVar.J;
                                int i3 = r5hVar.K;
                                boolean z3 = r5hVar.L;
                                int i4 = r5hVar.M;
                                int i5 = r5hVar.N;
                                r3bVarA.a = str;
                                r3bVarA.b = t5hVar;
                                r3bVarA.c = fn5Var2;
                                r3bVarA.d = pd8Var2;
                                r3bVarA.e = i3;
                                r3bVarA.f = z3;
                                r3bVarA.g = i4;
                                r3bVarA.h = i5;
                                r3bVarA.t = (r3bVarA.t << 2) | 2;
                                r3bVarA.k = null;
                                r3bVarA.o = null;
                                r3bVarA.p = null;
                                r3bVarA.r = -1;
                                r3bVarA.s = -1;
                                r3bVarA.u = false;
                                r3bVarA.q = h63.h(0, 0, 0, 0);
                                r3bVarA.m = 0L;
                                r3bVarA.l = false;
                            }
                        }
                        leg.v0(r5hVar);
                        bf3.L(r5hVar);
                        leg.u0(r5hVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        q5h q5hVar4 = r5hVar.R;
                        if (q5hVar4 != null) {
                            q5hVar4.e(zBooleanValue);
                            leg.v0(r5hVar);
                            bf3.L(r5hVar);
                            leg.u0(r5hVar);
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        l8eVar.b(u7e.n, new k4(null, new p5h(this, (byte) 0)));
        j8e.c(l8eVar, r0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0005, B:5:0x0009, B:9:0x0012, B:12:0x001c, B:14:0x002b, B:15:0x002e, B:17:0x0037, B:19:0x0043, B:20:0x004a, B:21:0x0073, B:11:0x0018), top: B:27:0x0005 }] */
    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        r3b r3bVarT1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            q5h q5hVar = this.R;
            if (q5hVar == null) {
                r3bVarT1 = t1();
            } else {
                if (!q5hVar.c()) {
                    q5hVar = null;
                }
                if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                    r3bVarT1 = t1();
                }
            }
            r3bVarT1.c(ab9Var);
            boolean zB = r3bVarT1.b(j, ab9Var.getLayoutDirection());
            dw dwVar = r3bVarT1.o;
            if (dwVar != null) {
                dwVar.a();
            }
            zv zvVar = r3bVarT1.k;
            zvVar.getClass();
            long j2 = r3bVarT1.m;
            if (zB) {
                rn3.P(this, 2).y1();
                HashMap map = this.O;
                if (map == null) {
                    map = new HashMap(2);
                    this.O = map;
                }
                map.put(ym.a, Integer.valueOf(Math.round(zvVar.c(0))));
                map.put(ym.b, Integer.valueOf(Math.round(zvVar.c(zvVar.d.g - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            lib libVarI = sa9Var.I(ual.A(i, i, i2, i2));
            HashMap map2 = this.O;
            map2.getClass();
            return ab9Var.a0(i, i2, map2, new p0(libVarI, (byte) 12));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        r3b r3bVarT1;
        q5h q5hVar = this.R;
        if (q5hVar == null) {
            r3bVarT1 = t1();
        } else {
            if (!q5hVar.c()) {
                q5hVar = null;
            }
            if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                r3bVarT1 = t1();
            }
        }
        r3bVarT1.c(og8Var);
        return ick.A(((dw) r3bVarT1.d(og8Var.getLayoutDirection())).C.c());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        r3b r3bVarT1;
        q5h q5hVar = this.R;
        if (q5hVar == null) {
            r3bVarT1 = t1();
        } else {
            if (!q5hVar.c()) {
                q5hVar = null;
            }
            if (q5hVar == null || (r3bVarT1 = q5hVar.a()) == null) {
                r3bVarT1 = t1();
            }
        }
        r3bVarT1.c(og8Var);
        return r3bVarT1.a(i, og8Var.getLayoutDirection());
    }

    public final r3b t1() {
        t5h t5hVar = this.H;
        r3b r3bVar = this.P;
        if (r3bVar == null) {
            r3bVar = new r3b(this.G, t5hVar, this.I, this.J, this.K, this.L, this.M, this.N);
            this.P = r3bVar;
        }
        r3bVar.getClass();
        return r3bVar;
    }
}
