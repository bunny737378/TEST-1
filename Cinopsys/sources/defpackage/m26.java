package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class m26 {
    public static final zk4 a = new zk4(new wg((byte) 22), (byte) 1);
    public static final zk4 b = new zk4(new my5((byte) 3), (byte) 1);
    public static final zk4 c = new zk4(new my5((byte) 4), (byte) 0);
    public static final float d = 10.0f;
    public static final float e = 8.0f;

    public static final void a(ea6 ea6Var, yqd yqdVar, sr9 sr9Var, uu5 uu5Var, int i) {
        ea6 ea6Var2;
        int i2;
        uu5 uu5Var2 = uu5Var;
        ea6Var.getClass();
        uu5Var2.k0(-78087151);
        if ((i & 6) == 0) {
            ea6Var2 = ea6Var;
            i2 = (uu5Var2.g(ea6Var2) ? 4 : 2) | i;
        } else {
            ea6Var2 = ea6Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var2.g(yqdVar) : uu5Var2.i(yqdVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        int i3 = i2;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            zz zzVarB = b00.b((yqdVar == null || yqdVar.c()) ? 1.0f : 0.0f, null, "glassHeaderBand", null, uu5Var2, 3072, 22);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = t60.u;
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = rjg.b(sr9Var, woi.a, (PointerInputEventHandler) objT);
            float fFloatValue = ((Number) zzVarB.getValue()).floatValue();
            sr9 sr9VarG = pr9.q;
            if (fFloatValue > 0.0f) {
                uu5Var2.i0(-2027289526);
                boolean zG = uu5Var2.g(zzVarB);
                Object objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new e6(zzVarB, (byte) 2);
                    uu5Var2.t0(objT2);
                }
                sr9VarG = n86.g(sr9VarG, ea6Var2, null, (et5) objT2, 0L, uu5Var, ((i3 << 3) & 112) | 390, 56);
                uu5Var2 = uu5Var;
            } else {
                uu5Var2.i0(-2027287559);
            }
            uu5Var2.r(false);
            tn1.a(0, uu5Var2, sr9VarB.K(sr9VarG));
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) ea6Var, (Object) yqdVar, (Object) sr9Var, i, (byte) 14);
        }
    }

    public static final void b(final ea6 ea6Var, final yqd yqdVar, final cz2 cz2Var, final sr9 sr9Var, final cz2 cz2Var2, uu5 uu5Var, final int i) {
        ea6 ea6Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        ea6Var.getClass();
        uu5Var.k0(-1040406128);
        byte b2 = 4;
        int i2 = (uu5Var.g(ea6Var) ? 4 : 2) | i | (uu5Var.g(yqdVar) ? 32 : 16);
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            e4a e4aVarN = tl8.N(cz2Var2, uu5Var);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new cz2(1349529900, true, new ue2(new st9(new cz2(-95003188, true, new i20(new cz2(-659923772, true, new ue2(e4aVarN, (byte) 1)), b2))), (byte) 4));
                uu5Var.t0(objT);
            }
            wt5 wt5Var = (wt5) objT;
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                ea6Var2 = ea6Var;
                uu5Var.i0(2040636978);
                uu5Var.r(false);
                p7b.s(sr9Var, ul8.N(1401212244, new e26(ea6Var2, yqdVar, cz2Var), uu5Var), null, null, null, 0, 0L, 0L, new nf5(), ul8.N(968374623, new nb(ea6Var2, wt5Var, (byte) 27), uu5Var), uu5Var, ((i2 >> 9) & 14) | 806879280, 188);
            } else {
                uu5Var.i0(2040531268);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                cz2Var.p(uu5Var, 6);
                wt5Var.n(do2.a, new cf4(0.0f), uu5Var, 438);
                uu5Var.r(true);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b3 = 1;
                ut5Var = new ut5() { // from class: f26
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                m26.b(ea6Var, yqdVar, cz2Var, sr9Var, cz2Var2, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                m26.b(ea6Var, yqdVar, cz2Var, sr9Var, cz2Var2, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        ea6Var2 = ea6Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 0;
            final ea6 ea6Var3 = ea6Var2;
            ut5Var = new ut5() { // from class: f26
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            m26.b(ea6Var3, yqdVar, cz2Var, sr9Var, cz2Var2, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            m26.b(ea6Var3, yqdVar, cz2Var, sr9Var, cz2Var2, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    public static final void c(sr9 sr9Var, yqd yqdVar, final cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        f0d f0dVarW;
        ut5 ut5Var;
        boolean z;
        int i4;
        yqd yqdVar2 = yqdVar;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        rg1 rg1Var = xe8.u;
        uu5Var.k0(-2034372158);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            sr9Var2 = sr9Var;
        } else if ((i & 6) == 0) {
            sr9Var2 = sr9Var;
            i3 = (uu5Var.g(sr9Var2) ? 4 : 2) | i;
        } else {
            sr9Var2 = sr9Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) != 0) {
                i4 = 16;
            } else {
                if ((i & 64) == 0 ? uu5Var.g(yqdVar2) : uu5Var.i(yqdVar2)) {
                    i4 = 32;
                } else {
                    i4 = 16;
                }
            }
            i3 |= i4;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.d0();
            int i6 = i & 1;
            sr9 sr9VarP = pr9.q;
            if (i6 == 0 || uu5Var.D()) {
                if (i5 != 0) {
                    sr9Var2 = sr9VarP;
                }
                if ((i2 & 2) != 0) {
                    yqdVar2 = (yqd) uu5Var.k(c);
                    i3 &= -113;
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            if ((i2 & 2) != 0) {
                i3 &= -113;
            }
            uu5Var.s();
            ea6 ea6Var = (ea6) uu5Var.k(b);
            za7 za7Var = ci7.l0;
            if (ea6Var == null || yqdVar2 == null) {
                final sr9 sr9Var3 = sr9Var2;
                uu5Var.i0(302808646);
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC);
                tl8.P(e00Var3, uu5Var, scbVarM);
                tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF0);
                cz2Var.p(uu5Var, Integer.valueOf((i3 >> 6) & 14));
                uu5Var.r(true);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final yqd yqdVar3 = yqdVar2;
                final byte b2 = 0;
                ut5Var = new ut5() { // from class: g26
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i7 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i7 | 1);
                                m26.c(sr9Var3, yqdVar3, cz2Var, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i7 | 1);
                                m26.c(sr9Var3, yqdVar3, cz2Var, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(302864384);
                uu5Var.r(false);
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = jn4.B(uu5Var);
                    uu5Var.t0(objT);
                }
                hc3 hc3Var = (hc3) objT;
                int i7 = (i3 & 112) ^ 48;
                boolean z2 = (i7 > 32 && uu5Var.g(yqdVar2)) || (i3 & 48) == 32;
                Object objT2 = uu5Var.T();
                boolean z3 = z2;
                byte b3 = 5;
                if (z3 || objT2 == jy1Var) {
                    objT2 = gzf.a(new ok5(yqdVar2, b3));
                    uu5Var.t0(objT2);
                }
                String strD0 = ual.d0(R.string.cd_scroll_to_top, uu5Var);
                if (((Boolean) ((d5g) objT2).getValue()).booleanValue()) {
                    uu5Var.i0(303210251);
                    boolean zI = uu5Var.i(hc3Var) | ((i7 > 32 && uu5Var.i(yqdVar2)) || (i3 & 48) == 32);
                    Object objT3 = uu5Var.T();
                    if (zI || objT3 == jy1Var) {
                        objT3 = new ik5(hc3Var, yqdVar2, (byte) 5);
                        uu5Var.t0(objT3);
                    }
                    sr9VarP = ayc.p(sr9VarP, null, null, false, strD0, null, (et5) objT3, 20);
                    z = false;
                    uu5Var.r(false);
                } else {
                    z = false;
                    uu5Var.i0(303390888);
                    uu5Var.r(false);
                }
                sr9 sr9Var4 = sr9Var2;
                sr9 sr9VarK = leg.J0(sr9Var4, d, 0.0f, 0.0f, 0.0f, 14).K(sr9VarP);
                wa9 wa9VarC2 = tn1.c(rg1Var, z);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC2);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                fk2.t((i3 >> 6) & 14, cz2Var, uu5Var, true);
                sr9Var2 = sr9Var4;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        final yqd yqdVar4 = yqdVar2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            final sr9 sr9Var5 = sr9Var2;
            ut5Var = new ut5() { // from class: g26
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    int i8 = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i8 | 1);
                            m26.c(sr9Var5, yqdVar4, cz2Var, (uu5) obj, iK, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i8 | 1);
                            m26.c(sr9Var5, yqdVar4, cz2Var, (uu5) obj, iK2, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void d(final String str, final sr9 sr9Var, t5h t5hVar, yqd yqdVar, uu5 uu5Var, final int i, final int i2) {
        final t5h t5hVar2;
        final yqd yqdVar2;
        t5h t5hVar3;
        int i3;
        t5h t5hVar4;
        yqd yqdVar3;
        str.getClass();
        uu5Var.k0(-1857119964);
        int i4 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i5 = i4 | (((i2 & 4) == 0 && uu5Var.g(t5hVar)) ? 256 : 128) | 1024;
        byte b2 = 0;
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 4) != 0) {
                    t5hVar3 = (t5h) uu5Var.k(r4h.a);
                    i5 &= -897;
                } else {
                    t5hVar3 = t5hVar;
                }
                i3 = i5 & (-7169);
                t5hVar4 = t5hVar3;
                yqdVar3 = (yqd) uu5Var.k(c);
            } else {
                uu5Var.b0();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
                yqdVar3 = yqdVar;
                i3 = i5 & (-7169);
                t5hVar4 = t5hVar;
            }
            uu5Var.s();
            c(sr9Var, yqdVar3, ul8.N(722112098, new i26(str, t5hVar4, b2), uu5Var), uu5Var, ((i3 >> 3) & 14) | 384, 0);
            yqdVar2 = yqdVar3;
            t5hVar2 = t5hVar4;
        } else {
            uu5Var.b0();
            t5hVar2 = t5hVar;
            yqdVar2 = yqdVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: j26
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    m26.d(str, sr9Var, t5hVar2, yqdVar2, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(ea6 ea6Var, yqd yqdVar, cz2 cz2Var, uu5 uu5Var, int i) {
        ea6 ea6Var2;
        yqd yqdVar2;
        cz2 cz2Var2;
        ea6Var.getClass();
        uu5Var.k0(-111639341);
        int i2 = (uu5Var.g(ea6Var) ? 4 : 2) | i | (uu5Var.g(yqdVar) ? 32 : 16);
        if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            ea6Var2 = ea6Var;
            yqdVar2 = yqdVar;
            cz2Var2 = cz2Var;
            uu5Var.b0();
        } else {
            if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                bvc.r(uu5Var, -1542775297, 6, cz2Var, uu5Var);
                uu5Var.r(false);
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e26(ea6Var, yqdVar, cz2Var, i, (byte) 1);
                    return;
                }
                return;
            }
            ea6Var2 = ea6Var;
            yqdVar2 = yqdVar;
            cz2Var2 = cz2Var;
            uu5Var.i0(-1542759921);
            uu5Var.r(false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            a(ea6Var2, yqdVar2, yn1.a.b(pr9Var), uu5Var, i2 & 126);
            ick.d(new ggc[]{a.a(Boolean.TRUE), b.a(ea6Var2), c.a(yqdVar2)}, cz2Var2, uu5Var, 48);
            uu5Var.r(true);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new e26(ea6Var2, yqdVar2, cz2Var2, i, (byte) 2);
        }
    }

    public static final void f(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9VarW;
        uu5Var.k0(-1571653236);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            ea6 ea6Var = (ea6) uu5Var.k(b);
            o16 o16Var = ((w16) uu5Var.k(x16.a)).c;
            if (ea6Var != null) {
                uu5Var.i0(1469744763);
                sr9VarW = bv3.B(dtk.g(qgl.N(sr9Var, true, uu5Var), khd.a), new j96(ea6Var, n86.b, 4), o16Var);
                uu5Var.r(false);
            } else if (zBooleanValue) {
                uu5Var.i0(1469751515);
                sr9VarW = v76.w(dtk.g(qgl.N(sr9Var, true, uu5Var), khd.a), wl2.c(0.16f, ((pl8) uu5Var.k(sl8.a)).a.q), qt.e);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1469754644);
                uu5Var.r(false);
                sr9VarW = sr9Var;
            }
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            n86.a(48, ul8.N(-1472685042, new h26(cz2Var), uu5Var), uu5Var, ea6Var != null);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wz5(sr9Var, cz2Var, i, i2);
        }
    }

    public static final void g(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str) {
        int i3;
        String strD0;
        sr9 sr9Var2;
        sr9 sr9Var3;
        et5Var.getClass();
        uu5Var.k0(729688099);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                strD0 = str;
                int i5 = uu5Var.g(strD0) ? 256 : 128;
                i4 |= i5;
            } else {
                strD0 = str;
            }
            i4 |= i5;
        } else {
            strD0 = str;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                int i6 = i2 & 4;
                pr9 pr9Var = pr9.q;
                if (i6 != 0) {
                    strD0 = ual.d0(R.string.back, uu5Var);
                }
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            f(leg.J0(sr9Var3, ((Boolean) uu5Var.k(n86.a)).booleanValue() ? e : 0.0f, 0.0f, 0.0f, 0.0f, 14), ul8.N(-1931904747, new k26(et5Var, strD0), uu5Var), uu5Var, 48, 0);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        String str2 = strD0;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0((byte) 2, i, i2, (Object) et5Var, (Object) sr9Var2, (Object) str2);
        }
    }

    public static final void h(ea6 ea6Var, boolean z, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        ea6Var.getClass();
        uu5Var.k0(1287685667);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(ea6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        boolean z2 = false;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                z = true;
            }
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            if (zBooleanValue && z) {
                z2 = true;
            }
            ick.d(new ggc[]{a.a(Boolean.valueOf(z2)), b.a(zBooleanValue ? ea6Var : null)}, cz2Var, uu5Var, (i3 >> 3) & 112);
        } else {
            uu5Var.b0();
        }
        boolean z3 = z;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ij4(ea6Var, z3, cz2Var, i, i2);
        }
    }

    public static final long i(long j, uu5 uu5Var) {
        if (((Boolean) uu5Var.k(a)).booleanValue()) {
            uu5Var.i0(447642638);
            j = wl2.c(0.16f, ((pl8) uu5Var.k(sl8.a)).a.q);
        } else {
            uu5Var.i0(447643796);
        }
        uu5Var.r(false);
        return j;
    }

    public static final q1b j(q1b q1bVar, uu5 uu5Var) {
        q1bVar.getClass();
        uu5Var.i0(394410058);
        if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
            uu5Var.r(false);
            return q1bVar;
        }
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        s1b s1bVarM = leg.M(leg.U(q1bVar, eh7Var), 0.0f, leg.T(q1bVar, eh7Var), q1bVar.a(), 2);
        uu5Var.r(false);
        return s1bVarM;
    }

    public static final float k(q1b q1bVar, uu5 uu5Var) {
        q1bVar.getClass();
        if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
            return q1bVar.d();
        }
        return 0.0f;
    }

    public static final mqh l(mqh mqhVar, uu5 uu5Var) {
        if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
            uu5Var.i0(-1862973389);
            uu5Var.r(false);
            return mqhVar;
        }
        uu5Var.i0(-1863136635);
        mqh mqhVarA = nqh.a(0L, uu5Var, 60);
        uu5Var.r(false);
        return mqhVarA;
    }

    public static final sr9 m(sr9 sr9Var, et5 et5Var, boolean z, boolean z2, uu5 uu5Var, int i) {
        long jC;
        long jC2;
        dl6 dl6Var = qt.e;
        sr9Var.getClass();
        et5Var.getClass();
        uu5Var.i0(1125571869);
        boolean z3 = (i & 2) != 0 ? false : z;
        boolean z4 = (i & 4) != 0 ? true : z2;
        ea6 ea6Var = (ea6) uu5Var.k(b);
        egc egcVar = p6h.g;
        long j = ((hc2) uu5Var.k(egcVar)).j;
        float f = 1.0f;
        if (ea6Var != null) {
            uu5Var.i0(1102470661);
            uu5Var.r(false);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, z4 ? 1.05f : 1.0f, uu5Var, 6, 0);
            o16 o16Var = ((w16) uu5Var.k(x16.a)).c;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.TRUE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            long jC3 = wl2.c(0.16f, ((pl8) uu5Var.k(sl8.a)).a.q);
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = new qe2(e4aVar, (byte) 3);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT3);
            boolean zG = uu5Var.g(c30VarB0);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj) {
                objT4 = new wm1(c30VarB0, (byte) 2);
                uu5Var.t0(objT4);
            }
            sr9 sr9VarG = dtk.g(ick.Z(sr9VarS, (gt5) objT4), khd.a);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            sr9 sr9VarW = pr9.q;
            sr9 sr9VarK = sr9VarG.K(zBooleanValue ? bv3.B(sr9VarW, new j96(ea6Var, n86.b, 4), o16Var) : v76.w(sr9VarW, jC3, dl6Var));
            if (z3) {
                sr9VarW = v76.w(sr9VarW, wl2.c(0.6f, j), dl6Var);
            }
            sr9 sr9VarP = ayc.p(sr9VarK.K(sr9VarW), c3aVar, null, z4, null, null, et5Var, 24);
            uu5Var.r(false);
            return sr9VarP;
        }
        uu5Var.i0(1102113169);
        if (((Boolean) uu5Var.k(a)).booleanValue()) {
            uu5Var.i0(1102149687);
            long jC4 = wl2.c(0.16f, ((pl8) uu5Var.k(sl8.a)).a.q);
            if (!z3) {
                j = jC4;
            }
            sr9 sr9VarQ = ayc.q(v76.w(dtk.g(sr9Var, khd.a), j, dl6Var), z4, null, null, et5Var, 14);
            lra.x(uu5Var, false, false, false);
            return sr9VarQ;
        }
        uu5Var.i0(1102409157);
        uu5Var.r(false);
        egc egcVar2 = sl8.a;
        long j2 = ((pl8) uu5Var.k(egcVar2)).a.r;
        z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
        long j3 = ((pl8) uu5Var.k(egcVar2)).a.s;
        if (!z4) {
            uu5Var.i0(-96968152);
            uu5Var.r(false);
            jC = wl2.c(0.25f, j2);
        } else if (z3) {
            uu5Var.i0(-96966205);
            jC = ((hc2) uu5Var.k(egcVar)).j;
            uu5Var.r(false);
        } else {
            uu5Var.i0(-96964729);
            uu5Var.r(false);
            jC = wl2.c(0.5f, j2);
        }
        if (z4) {
            jC2 = z3 ? 0L : wl2.c(0.5f, j3);
        } else {
            jC2 = wl2.c(0.25f, j3);
        }
        sr9 sr9VarW2 = v76.w(dtk.g(sr9Var, z3gVar), jC, dl6Var);
        if (z3 && z4) {
            f = 0.0f;
        }
        sr9 sr9VarQ2 = ayc.q(ual.d(sr9VarW2, f, jC2, z3gVar), z4, null, null, et5Var, 14);
        uu5Var.r(false);
        uu5Var.r(false);
        return sr9VarQ2;
    }

    public static final sr9 n(do7 do7Var, Object obj, String str, uu5 uu5Var) {
        uu5Var.i0(-1898848228);
        boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
        pr9 pr9Var = pr9.q;
        if (!zBooleanValue) {
            uu5Var.r(false);
            return pr9Var;
        }
        sr9 sr9VarO0 = bn1.o0(pr9Var, 1.0f);
        boolean zG = uu5Var.g(do7Var) | uu5Var.i(obj) | uu5Var.i(str);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new sm4((Object) do7Var, (Object) str, obj, (byte) 7);
            uu5Var.t0(objT);
        }
        sr9 sr9VarZ = ick.Z(sr9VarO0, (gt5) objT);
        uu5Var.r(false);
        return sr9VarZ;
    }
}
