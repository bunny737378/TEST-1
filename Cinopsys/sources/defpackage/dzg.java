package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dzg extends rr9 implements qh7, nh4, b8e {
    public b40 G;
    public t5h H;
    public fn5 I;
    public pd8 J;
    public gt5 K;
    public int L;
    public boolean M;
    public int N;
    public int O;
    public List P;
    public gt5 Q;
    public io0 R;
    public gt5 S;
    public LinkedHashMap T;
    public s1a U;
    public bzg V;
    public czg W;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        return u1(og8Var).a(i, og8Var.getLayoutDirection());
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        List list;
        if (this.F) {
            my1 my1VarH = ei7Var.q.t.H();
            s1a s1aVarU1 = u1(ei7Var);
            u4h u4hVar = s1aVarU1.p;
            if (u4hVar == null) {
                w46.u("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ", s1aVarU1);
                return;
            }
            q1a q1aVar = u4hVar.b;
            boolean z = u4hVar.f() && this.L != 3;
            if (z) {
                long j = u4hVar.c;
                b1d b1dVarG = qgl.g(0L, (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
                my1VarH.j();
                my1.r(my1VarH, b1dVarG);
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
                    dbg.M(q1aVar, my1VarH, xo1VarB, this.H.a.b.a(), wieVar2, j0hVar2, qh4Var2);
                } else {
                    long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    if (jE == 16) {
                        jE = this.H.c() != 16 ? this.H.c() : -72057594037927936L;
                    }
                    q1aVar.i(my1VarH, jE, wieVar2, j0hVar2, qh4Var2);
                }
                if (z) {
                    my1VarH.q();
                }
                czg czgVar = this.W;
                if (((czgVar == null || !czgVar.c()) ? bki.F(this.G) : false) || !((list = this.P) == null || list.isEmpty())) {
                    ei7Var.a();
                }
            } catch (Throwable th) {
                if (!z) {
                    throw th;
                }
                my1VarH.q();
                throw th;
            }
        }
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        return ick.A(((Number) ((zj7) u1(og8Var).e(og8Var.getLayoutDirection()).w).getValue()).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [gt5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [bzg] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        bzg bzgVar = this.V;
        ?? r0 = bzgVar;
        if (bzgVar == null) {
            final byte b = 0;
            ?? r1 = new gt5(this) { // from class: bzg
                public final /* synthetic */ dzg t;

                {
                    this.t = this;
                }

                /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    u4h u4hVar;
                    boolean z;
                    byte b2 = b;
                    dzg dzgVar = this.t;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            u4h u4hVar2 = dzgVar.t1().p;
                            if (u4hVar2 != null) {
                                t4h t4hVar = u4hVar2.a;
                                u4hVar = new u4h(new t4h(t4hVar.a, t5h.f(dzgVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214), t4hVar.c, t4hVar.d, t4hVar.e, t4hVar.f, t4hVar.g, t4hVar.h, t4hVar.i, t4hVar.j, t4hVar.k), u4hVar2.b, u4hVar2.c);
                                list.add(u4hVar);
                            } else {
                                u4hVar = null;
                            }
                            if (u4hVar != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            b40 b40Var = (b40) obj;
                            czg czgVar = dzgVar.W;
                            mp4 mp4Var = mp4.q;
                            if (czgVar == null) {
                                czg czgVar2 = new czg(dzgVar.G, b40Var);
                                s1a s1aVar = new s1a(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                                s1aVar.d(dzgVar.t1().l);
                                czgVar2.d(s1aVar);
                                dzgVar.W = czgVar2;
                            } else if (!e77.i(b40Var, czgVar.b())) {
                                czgVar.f(b40Var);
                                s1a s1aVarA = czgVar.a();
                                if (s1aVarA != null) {
                                    s1aVarA.h(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                                }
                            }
                            leg.v0(dzgVar);
                            bf3.L(dzgVar);
                            leg.u0(dzgVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            czg czgVar3 = dzgVar.W;
                            if (czgVar3 != null) {
                                gt5 gt5Var = dzgVar.S;
                                if (gt5Var != null) {
                                    gt5Var.j(czgVar3);
                                }
                                czg czgVar4 = dzgVar.W;
                                if (czgVar4 != null) {
                                    czgVar4.e(zBooleanValue);
                                }
                                leg.v0(dzgVar);
                                bf3.L(dzgVar);
                                leg.u0(dzgVar);
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.V = r1;
            r0 = r1;
        }
        j8e.v(l8eVar, this.G);
        czg czgVar = this.W;
        if (czgVar != null) {
            b40 b40VarB = czgVar.b();
            k8e k8eVar = i8e.E;
            hd7[] hd7VarArr = j8e.a;
            hd7 hd7Var = hd7VarArr[18];
            k8eVar.getClass();
            l8eVar.b(k8eVar, b40VarB);
            boolean zC = czgVar.c();
            k8e k8eVar2 = i8e.F;
            hd7 hd7Var2 = hd7VarArr[19];
            Boolean boolValueOf = Boolean.valueOf(zC);
            k8eVar2.getClass();
            l8eVar.b(k8eVar2, boolValueOf);
        }
        final byte b2 = 1;
        l8eVar.b(u7e.l, new k4(null, new gt5(this) { // from class: bzg
            public final /* synthetic */ dzg t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                u4h u4hVar;
                boolean z;
                byte b3 = b2;
                dzg dzgVar = this.t;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        u4h u4hVar2 = dzgVar.t1().p;
                        if (u4hVar2 != null) {
                            t4h t4hVar = u4hVar2.a;
                            u4hVar = new u4h(new t4h(t4hVar.a, t5h.f(dzgVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214), t4hVar.c, t4hVar.d, t4hVar.e, t4hVar.f, t4hVar.g, t4hVar.h, t4hVar.i, t4hVar.j, t4hVar.k), u4hVar2.b, u4hVar2.c);
                            list.add(u4hVar);
                        } else {
                            u4hVar = null;
                        }
                        if (u4hVar != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        b40 b40Var = (b40) obj;
                        czg czgVar2 = dzgVar.W;
                        mp4 mp4Var = mp4.q;
                        if (czgVar2 == null) {
                            czg czgVar3 = new czg(dzgVar.G, b40Var);
                            s1a s1aVar = new s1a(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                            s1aVar.d(dzgVar.t1().l);
                            czgVar3.d(s1aVar);
                            dzgVar.W = czgVar3;
                        } else if (!e77.i(b40Var, czgVar2.b())) {
                            czgVar2.f(b40Var);
                            s1a s1aVarA = czgVar2.a();
                            if (s1aVarA != null) {
                                s1aVarA.h(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                            }
                        }
                        leg.v0(dzgVar);
                        bf3.L(dzgVar);
                        leg.u0(dzgVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        czg czgVar4 = dzgVar.W;
                        if (czgVar4 != null) {
                            gt5 gt5Var = dzgVar.S;
                            if (gt5Var != null) {
                                gt5Var.j(czgVar4);
                            }
                            czg czgVar5 = dzgVar.W;
                            if (czgVar5 != null) {
                                czgVar5.e(zBooleanValue);
                            }
                            leg.v0(dzgVar);
                            bf3.L(dzgVar);
                            leg.u0(dzgVar);
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        final byte b3 = 2;
        l8eVar.b(u7e.m, new k4(null, new gt5(this) { // from class: bzg
            public final /* synthetic */ dzg t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                u4h u4hVar;
                boolean z;
                byte b4 = b3;
                dzg dzgVar = this.t;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        u4h u4hVar2 = dzgVar.t1().p;
                        if (u4hVar2 != null) {
                            t4h t4hVar = u4hVar2.a;
                            u4hVar = new u4h(new t4h(t4hVar.a, t5h.f(dzgVar.H, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), 0L, null, null, 0L, null, 0, 0L, 16777214), t4hVar.c, t4hVar.d, t4hVar.e, t4hVar.f, t4hVar.g, t4hVar.h, t4hVar.i, t4hVar.j, t4hVar.k), u4hVar2.b, u4hVar2.c);
                            list.add(u4hVar);
                        } else {
                            u4hVar = null;
                        }
                        if (u4hVar != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        b40 b40Var = (b40) obj;
                        czg czgVar2 = dzgVar.W;
                        mp4 mp4Var = mp4.q;
                        if (czgVar2 == null) {
                            czg czgVar3 = new czg(dzgVar.G, b40Var);
                            s1a s1aVar = new s1a(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                            s1aVar.d(dzgVar.t1().l);
                            czgVar3.d(s1aVar);
                            dzgVar.W = czgVar3;
                        } else if (!e77.i(b40Var, czgVar2.b())) {
                            czgVar2.f(b40Var);
                            s1a s1aVarA = czgVar2.a();
                            if (s1aVarA != null) {
                                s1aVarA.h(b40Var, dzgVar.H, dzgVar.I, dzgVar.J, dzgVar.L, dzgVar.M, dzgVar.N, dzgVar.O, mp4Var, dzgVar.R);
                            }
                        }
                        leg.v0(dzgVar);
                        bf3.L(dzgVar);
                        leg.u0(dzgVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        czg czgVar4 = dzgVar.W;
                        if (czgVar4 != null) {
                            gt5 gt5Var = dzgVar.S;
                            if (gt5Var != null) {
                                gt5Var.j(czgVar4);
                            }
                            czg czgVar5 = dzgVar.W;
                            if (czgVar5 != null) {
                                czgVar5.e(zBooleanValue);
                            }
                            leg.v0(dzgVar);
                            bf3.L(dzgVar);
                            leg.u0(dzgVar);
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        l8eVar.b(u7e.n, new k4(null, new qs7(this, (byte) 29)));
        j8e.c(l8eVar, r0);
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            s1a s1aVarU1 = u1(ab9Var);
            boolean zC = s1aVarU1.c(j, ab9Var.getLayoutDirection());
            u4h u4hVar = s1aVarU1.p;
            if (u4hVar == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + s1aVarU1);
            }
            long j2 = u4hVar.c;
            u4hVar.b.a.h();
            if (zC) {
                rn3.P(this, 2).y1();
                gt5 gt5Var = this.K;
                if (gt5Var != null) {
                    gt5Var.j(u4hVar);
                }
                LinkedHashMap linkedHashMap = this.T;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(ym.a, Integer.valueOf(Math.round(u4hVar.d)));
                linkedHashMap.put(ym.b, Integer.valueOf(Math.round(u4hVar.e)));
                this.T = linkedHashMap;
            }
            gt5 gt5Var2 = this.Q;
            if (gt5Var2 != null) {
                gt5Var2.j(u4hVar.f);
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            lib libVarI = sa9Var.I(ual.A(i, i, i2, i2));
            LinkedHashMap linkedHashMap2 = this.T;
            linkedHashMap2.getClass();
            xa9 xa9VarA0 = ab9Var.a0(i, i2, linkedHashMap2, new p0(libVarI, (byte) 11));
            Trace.endSection();
            return xa9VarA0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        return ick.A(u1(og8Var).e(og8Var.getLayoutDirection()).i());
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        return u1(og8Var).a(i, og8Var.getLayoutDirection());
    }

    public final s1a t1() {
        s1a s1aVar = this.U;
        if (s1aVar == null) {
            s1a s1aVar2 = new s1a(this.G, this.H, this.I, this.J, this.L, this.M, this.N, this.O, this.P, this.R);
            this.U = s1aVar2;
            s1aVar = s1aVar2;
        }
        s1aVar.getClass();
        return s1aVar;
    }

    public final s1a u1(w04 w04Var) {
        s1a s1aVarA;
        czg czgVar = this.W;
        if (czgVar != null && czgVar.c() && (s1aVarA = czgVar.a()) != null) {
            s1aVarA.d(w04Var);
            return s1aVarA;
        }
        s1a s1aVarT1 = t1();
        s1aVarT1.d(w04Var);
        return s1aVarT1;
    }
}
