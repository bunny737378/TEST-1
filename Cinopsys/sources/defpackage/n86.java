package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class n86 {
    public static final zk4 a;
    public static final zk4 d;
    public static final zk4 e;
    public static final zk4 f;
    public static final zk4 i;
    public static final dd5 b = new dd5(new qz4(16));
    public static final dd5 c = new dd5(new qz4(17));
    public static final jhd g = khd.b(28.0f);
    public static final jhd h = khd.b(16.0f);
    public static final float j = 24.0f;
    public static final float k = 20.0f;
    public static final float l = 16.0f;
    public static final dd5 m = new dd5(new qz4(18));
    public static final List n = bn1.O(Float.valueOf(0.0f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f));

    static {
        byte b2 = 22;
        byte b3 = 1;
        a = new zk4(new wg(b2), b3);
        byte b4 = 0;
        d = new zk4(new my5((byte) 5), b4);
        e = new zk4(new wg(b2), b3);
        f = new zk4(new my5((byte) 6), b4);
        i = new zk4(new my5((byte) 7), b3);
    }

    public static final void a(int i2, cz2 cz2Var, uu5 uu5Var, boolean z) {
        int i3;
        ofd ofdVar;
        uu5Var.k0(-1612303319);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            z13 z13Var = sfd.b;
            if (z) {
                uu5Var.i0(-1508749292);
                uu5Var.r(false);
                ofdVar = null;
            } else {
                uu5Var.i0(1059710448);
                ofdVar = (ofd) uu5Var.k(z13Var);
                uu5Var.r(false);
            }
            ick.c(z13Var.a(ofdVar), cz2Var, uu5Var, 8 | (i3 & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new k86(z, cz2Var, i2);
        }
    }

    public static final void b(cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1545015968);
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.g(uu5Var);
            }
            ea6 ea6VarM = m((ea6) objT, uu5Var);
            d(ea6VarM, uu5Var, 0);
            ick.c(f.a(ea6VarM), cz2Var, uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i2, (byte) 16);
        }
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-2093473457);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            gy5 gy5Var = (gy5) uu5Var.k(i);
            ick.c(f.a(gy5Var != null ? (ea6) ql2.T0(gy5Var.a) : null), cz2Var, uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new h26(cz2Var, i2, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(final ea6 ea6Var, uu5 uu5Var, final int i2) {
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(-1977221956);
        int i3 = (uu5Var.g(ea6Var) ? 4 : 2) | i2;
        final byte b2 = 0;
        final byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            gy5 gy5Var = (gy5) uu5Var.k(i);
            if (gy5Var == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5(ea6Var, i2, b2) { // from class: h86
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ ea6 t;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            ea6 ea6Var2 = this.t;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    n86.d(ea6Var2, uu5Var2, nal.K(1));
                                    break;
                                default:
                                    n86.d(ea6Var2, uu5Var2, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                boolean z = ((i3 & 14) == 4 ? (byte) 1 : (byte) 0) | (uu5Var.g(gy5Var) ? 1 : 0);
                Object objT = uu5Var.T();
                if (z != 0 || objT == a13.a) {
                    objT = new ju0((Object) ea6Var, (Object) gy5Var, (byte) 13);
                    uu5Var.t0(objT);
                }
                jn4.d(gy5Var, ea6Var, (gt5) objT, uu5Var);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            ut5Var = new ut5(ea6Var, i2, b3) { // from class: h86
                public final /* synthetic */ byte q;
                public final /* synthetic */ ea6 t;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    ea6 ea6Var2 = this.t;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            n86.d(ea6Var2, uu5Var2, nal.K(1));
                            break;
                        default:
                            n86.d(ea6Var2, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0151  */
    /* JADX WARN: Code duplicated, block: B:79:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0132, please report this as an issue */
    public static final void e(final long j2, final et5 et5Var, sr9 sr9Var, final ea6 ea6Var, final float f2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        boolean z;
        final sr9 sr9Var3;
        f0d f0dVarW;
        ut5 ut5Var;
        float fD;
        boolean z2;
        Object objT;
        float f3;
        boolean z3;
        boolean zD;
        Object objT2;
        boolean z4;
        Object objT3;
        int i5;
        int i6;
        et5Var.getClass();
        uu5Var.k0(-457540310);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.f(j2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (uu5Var.g(ea6Var)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (uu5Var.d(f2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i7 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                WeakHashMap weakHashMap = mak.w;
                fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
                jy1 jy1Var = a13.a;
                if (ea6Var != null) {
                    uu5Var.i0(1643139550);
                    float f4 = fD + f2 + 0.0f;
                    float f5 = k + f4 + 0.0f;
                    f3 = f4 / f5;
                    if ((i4 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zD = z3 | uu5Var.d(f3);
                    objT2 = uu5Var.T();
                    if (zD || objT2 == jy1Var) {
                        objT2 = a86.a(new ud4(j2, f3, b2));
                        uu5Var.t0(objT2);
                    }
                    y76 y76Var = (y76) objT2;
                    sr9 sr9VarB = d26.B(ttf.h(ttf.w(ttf.f(sr9Var3, 1.0f), xe8.D, true), f5), ea6Var, 0.5f, 4);
                    z4 = (i4 & 112) == 32;
                    objT3 = uu5Var.T();
                    if (z4 || objT3 == jy1Var) {
                        objT3 = new qf(et5Var, (byte) 24);
                        uu5Var.t0(objT3);
                    }
                    tn1.a(0, uu5Var, gq4.Y(ick.Z(sr9VarB, (gt5) objT3), new j96(ea6Var, m, 4), y76Var));
                    uu5Var.r(false);
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b3 = 0;
                    ut5Var = new ut5() { // from class: j86
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            int i8 = i2;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i8 | 1);
                                    n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i8 | 1);
                                    n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK2, i3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    uu5Var.i0(1644333112);
                    uu5Var.r(false);
                    float f6 = j + fD + 0.0f;
                    float f7 = fD / f6;
                    sr9 sr9VarH = ttf.h(ttf.f(sr9Var3, 1.0f), f6);
                    z2 = (i4 & 112) == 32;
                    objT = uu5Var.T();
                    if (z2 || objT == jy1Var) {
                        objT = new qf(et5Var, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    tn1.a(0, uu5Var, v76.v(ick.Z(sr9VarH, (gt5) objT), pp6.B(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.95f, j2))), new k3b(Float.valueOf(f7), new wl2(wl2.c(0.85f, j2))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.0f, j2)))}), null, 6));
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b4 = 1;
                ut5Var = new ut5() { // from class: j86
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        int i8 = i2;
                        switch (b5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i8 | 1);
                                n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i8 | 1);
                                n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        if ((i2 & 3072) == 0) {
            if (uu5Var.g(ea6Var)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        if ((i2 & 24576) == 0) {
            if (uu5Var.d(f2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i7 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            WeakHashMap weakHashMap2 = mak.w;
            fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            jy1 jy1Var2 = a13.a;
            if (ea6Var != null) {
                uu5Var.i0(1643139550);
                float f8 = fD + f2 + 0.0f;
                float f9 = k + f8 + 0.0f;
                f3 = f8 / f9;
                if ((i4 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zD = z3 | uu5Var.d(f3);
                objT2 = uu5Var.T();
                if (zD) {
                    objT2 = a86.a(new ud4(j2, f3, b2));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = a86.a(new ud4(j2, f3, b2));
                    uu5Var.t0(objT2);
                }
                y76 y76Var2 = (y76) objT2;
                sr9 sr9VarB2 = d26.B(ttf.h(ttf.w(ttf.f(sr9Var3, 1.0f), xe8.D, true), f9), ea6Var, 0.5f, 4);
                if ((i4 & 112) == 32) {
                }
                objT3 = uu5Var.T();
                if (z4) {
                    objT3 = new qf(et5Var, (byte) 24);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new qf(et5Var, (byte) 24);
                    uu5Var.t0(objT3);
                }
                tn1.a(0, uu5Var, gq4.Y(ick.Z(sr9VarB2, (gt5) objT3), new j96(ea6Var, m, 4), y76Var2));
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b5 = 0;
                ut5Var = new ut5() { // from class: j86
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b6 = b5;
                        woi woiVar = woi.a;
                        int i8 = i2;
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i8 | 1);
                                n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i8 | 1);
                                n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(1644333112);
                uu5Var.r(false);
                float f10 = j + fD + 0.0f;
                float f11 = fD / f10;
                sr9 sr9VarH2 = ttf.h(ttf.f(sr9Var3, 1.0f), f10);
                if ((i4 & 112) == 32) {
                }
                objT = uu5Var.T();
                if (z2) {
                    objT = new qf(et5Var, (byte) 25);
                    uu5Var.t0(objT);
                } else {
                    objT = new qf(et5Var, (byte) 25);
                    uu5Var.t0(objT);
                }
                tn1.a(0, uu5Var, v76.v(ick.Z(sr9VarH2, (gt5) objT), pp6.B(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.95f, j2))), new k3b(Float.valueOf(f11), new wl2(wl2.c(0.85f, j2))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.0f, j2)))}), null, 6));
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var3 = sr9Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b6 = 1;
            ut5Var = new ut5() { // from class: j86
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b7 = b6;
                    woi woiVar = woi.a;
                    int i8 = i2;
                    switch (b7) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i8 | 1);
                            n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i8 | 1);
                            n86.e(j2, et5Var, sr9Var3, ea6Var, f2, (uu5) obj, iK2, i3);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final sr9 f(int i2, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9VarB;
        sr9Var.getClass();
        float f2 = (i2 & 1) != 0 ? 0.0f : -2.0f;
        ea6 ea6Var = (ea6) uu5Var.k(f);
        return (ea6Var == null || (sr9VarB = d26.B(sr9Var, ea6Var, f2, 4)) == null) ? sr9Var : sr9VarB;
    }

    public static final sr9 g(sr9 sr9Var, ea6 ea6Var, mp7 mp7Var, et5 et5Var, long j2, uu5 uu5Var, int i2, int i3) {
        et5 et5Var2;
        boolean z;
        sr9Var.getClass();
        ea6Var.getClass();
        uu5Var.i0(1723217515);
        int i4 = i3 & 4;
        jy1 jy1Var = a13.a;
        if (i4 != 0) {
            Object objT = uu5Var.T();
            if (objT == jy1Var) {
                objT = new rm5((byte) 3);
                uu5Var.t0(objT);
            }
            et5Var2 = (et5) objT;
        } else {
            et5Var2 = et5Var;
        }
        final long j3 = (i3 & 8) != 0 ? ((pl8) uu5Var.k(sl8.a)).a.n : j2;
        float f2 = (i3 & 16) != 0 ? 0.0f : 48.0f;
        float f3 = (i3 & 32) != 0 ? 0.0f : 12.0f;
        boolean z2 = true;
        if (!((Boolean) uu5Var.k(a)).booleanValue()) {
            uu5Var.i0(-1370816691);
            if (mp7Var == null) {
                uu5Var.r(false);
                uu5Var.r(false);
                return sr9Var;
            }
            if ((((i2 & 7168) ^ 3072) <= 2048 || !uu5Var.g(et5Var2)) && (i2 & 3072) != 2048) {
                z2 = false;
            }
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new qf(et5Var2, (byte) 22);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarY = gq4.Y(ick.Z(sr9Var, (gt5) objT2), new j96(ea6Var, null, 6), mp7Var);
            uu5Var.r(false);
            uu5Var.r(false);
            return sr9VarY;
        }
        uu5Var.i0(-1370653321);
        uu5Var.r(false);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        WeakHashMap weakHashMap = mak.w;
        final float f4 = e9e.j(uu5Var).f.e().b;
        boolean zD = ((((57344 & i2) ^ 24576) > 16384 && uu5Var.f(j3)) || (i2 & 24576) == 16384) | ((((458752 & i2) ^ 196608) > 131072 && uu5Var.d(f2)) || (i2 & 196608) == 131072) | ((((3670016 & i2) ^ 1572864) > 1048576 && uu5Var.d(f3)) || (i2 & 1572864) == 1048576) | uu5Var.d(f4);
        Object objT3 = uu5Var.T();
        if (zD || objT3 == jy1Var) {
            if (cf4.c(f2, 0.0f)) {
                boolean z3 = g86.a;
                objT3 = a86.a(new xa(j3, (byte) 8));
                z = false;
            } else {
                boolean z4 = g86.a;
                final float fY0 = w04Var.y0(f2);
                final float fY1 = w04Var.y0(f3);
                z = false;
                objT3 = a86.a(new gt5() { // from class: f86
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        z76 z76Var = (z76) obj;
                        z76Var.getClass();
                        long j4 = j3;
                        z76Var.a(j4);
                        z76Var.e = ql2.y1(bn1.N(new ubh(new wpd(wl2.c(0.8f, j4), wl2.c(rn3.I(j4) <= 0.5f ? 0.3f : 0.5f, j4), fY0, fY1, f4))));
                        z76Var.b(g86.b);
                        z76Var.c(0.0f);
                        return woi.a;
                    }
                });
            }
            uu5Var.t0(objT3);
        } else {
            z = false;
        }
        y76 y76Var = (y76) objT3;
        sr9 sr9VarB = d26.B(sr9Var, ea6Var, 0.5f, 4);
        if ((((i2 & 7168) ^ 3072) <= 2048 || !uu5Var.g(et5Var2)) && (i2 & 3072) != 2048) {
            z2 = z;
        }
        Object objT4 = uu5Var.T();
        if (z2 || objT4 == jy1Var) {
            objT4 = new qf(et5Var2, (byte) 23);
            uu5Var.t0(objT4);
        }
        sr9 sr9VarY2 = gq4.Y(ick.Z(sr9VarB, (gt5) objT4), new j96(ea6Var, m, 4), y76Var);
        uu5Var.r(z);
        return sr9VarY2;
    }

    public static final sr9 h(uu5 uu5Var, sr9 sr9Var) {
        sr9Var.getClass();
        uu5Var.i0(290097431);
        ea6 ea6Var = (ea6) uu5Var.k(d);
        if (ea6Var == null) {
            uu5Var.r(false);
            return sr9Var;
        }
        sr9 sr9VarB = bv3.B(sr9Var, new j96(ea6Var, null, 6), ((w16) uu5Var.k(x16.a)).e);
        uu5Var.r(false);
        return sr9VarB;
    }

    public static final sr9 i(sr9 sr9Var, ea6 ea6Var, float f2, long j2, dd5 dd5Var, boolean z, uu5 uu5Var, int i2, int i3) {
        boolean z2;
        sr9Var.getClass();
        da6 da6Var = dd5Var;
        if ((i3 & 8) != 0) {
            da6Var = ca6.a;
        }
        if ((i3 & 16) != 0) {
            z = false;
        }
        uu5Var.i0(1701355697);
        if (f2 <= 0.01f) {
            uu5Var.i0(1701356372);
            uu5Var.r(false);
        } else {
            boolean z3 = true;
            if (ea6Var == null) {
                uu5Var.i0(1202450542);
                uu5Var.r(false);
                z2 = true;
            } else {
                uu5Var.i0(1701357353);
                z2 = !((Boolean) uu5Var.k(a)).booleanValue();
                uu5Var.r(false);
            }
            if (z2) {
                uu5Var.i0(1701358743);
                uu5Var.r(false);
                sr9Var = v76.w(sr9Var, wl2.c(f2 * 0.7f, j2), khd.a);
            } else {
                uu5Var.i0(1202603507);
                w16 w16Var = (w16) uu5Var.k(x16.a);
                boolean zG = uu5Var.g(w16Var) | ((((i2 & 896) ^ 384) > 256 && uu5Var.d(f2)) || (i2 & 384) == 256);
                if ((((458752 & i2) ^ 196608) <= 131072 || !uu5Var.h(z)) && (i2 & 196608) != 131072) {
                    z3 = false;
                }
                boolean z4 = zG | z3;
                Object objT = uu5Var.T();
                if (z4 || objT == a13.a) {
                    objT = w16Var.b(9.0f, w16Var.a(z)).a(new x22(f2, (byte) 18));
                    uu5Var.t0(objT);
                }
                sr9Var = bv3.B(dtk.g(sr9Var, khd.a), new j96(ea6Var, da6Var, 4), (o16) objT);
                uu5Var.r(false);
            }
        }
        uu5Var.r(false);
        return sr9Var;
    }

    public static final sr9 j(sr9 sr9Var, ea6 ea6Var, jhd jhdVar, uu5 uu5Var, int i2, int i3) {
        sr9Var.getClass();
        ea6Var.getClass();
        if ((i3 & 2) != 0) {
            jhdVar = h;
        }
        w16 w16Var = (w16) uu5Var.k(x16.a);
        boolean zG = uu5Var.g(w16Var) | ((((i2 & 896) ^ 384) > 256 && uu5Var.g(jhdVar)) || (i2 & 384) == 256);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            w16Var.getClass();
            jhdVar.getClass();
            o16.f.getClass();
            objT = n16.v.a(new ju0((Object) jhdVar, (Object) w16Var, (byte) 11));
            uu5Var.t0(objT);
        }
        return bv3.B(sr9Var, new j96(ea6Var, b, 4), (o16) objT);
    }

    public static final sr9 k(sr9 sr9Var, ea6 ea6Var, final boolean z, final float f2, long j2, long j3, uu5 uu5Var, int i2) {
        sr9Var.getClass();
        ea6Var.getClass();
        boolean zBooleanValue = ((Boolean) uu5Var.k(a)).booleanValue();
        Object obj = a13.a;
        boolean z2 = true;
        byte b2 = 0;
        if (!zBooleanValue) {
            uu5Var.i0(-530702406);
            boolean z3 = ((hc2) uu5Var.k(p6h.g)).m;
            if ((((57344 & i2) ^ 24576) <= 16384 || !uu5Var.f(j2)) && (i2 & 24576) != 16384) {
                z2 = false;
            }
            boolean zH = z2 | uu5Var.h(z3);
            Object objT = uu5Var.T();
            if (zH || objT == obj) {
                boolean z4 = g86.a;
                objT = a86.a(new c86(b2, j2, z3));
                uu5Var.t0(objT);
            }
            sr9 sr9VarE = ual.e(gq4.Y(sr9Var, new j96(ea6Var, null, 6), (y76) objT), 1.0f, new fv7(bn1.O(new wl2(wl2.c(0.3f, j3)), new wl2(wl2.c(0.1f, j3))), null, 0L, 2139095040L), khd.b(f2));
            uu5Var.r(false);
            return sr9VarE;
        }
        uu5Var.i0(-530946841);
        final w16 w16Var = (w16) uu5Var.k(x16.a);
        boolean zG = uu5Var.g(w16Var) | ((((i2 & 7168) ^ 3072) > 2048 && uu5Var.d(f2)) || (i2 & 3072) == 2048);
        if ((((i2 & 896) ^ 384) <= 256 || !uu5Var.h(z)) && (i2 & 384) != 256) {
            z2 = false;
        }
        boolean z5 = zG | z2;
        Object objT2 = uu5Var.T();
        if (z5 || objT2 == obj) {
            w16Var.getClass();
            o16.f.getClass();
            objT2 = n16.y.a(new gt5() { // from class: s16
                @Override // defpackage.gt5
                public final Object j(Object obj2) {
                    q16 q16Var = (q16) obj2;
                    q16Var.getClass();
                    jhd jhdVarB = khd.b(f2);
                    r16 r16Var = q16Var.a;
                    r16Var.a = jhdVarB;
                    r16Var.k = hjg.u;
                    r16Var.b = new tz5(0.85f, 0.35f, 56.0f, new ora(Float.valueOf(1.0f)), new ora(new cf4(5.0f)), 0.76f, new t1d(28.0f), 96);
                    w16 w16Var2 = w16Var;
                    w16Var2.c(q16Var, 0.35f, 0.42f);
                    if (w16Var2.a) {
                        q16Var.k(0.08f);
                    }
                    q16Var.e(0.18f);
                    q16Var.h(1.0f);
                    x3g x3gVarE0 = ayc.e0(1.0f, 1500.0f, null, 4);
                    x3g x3gVarE1 = ayc.e0(1.0f, 400.0f, null, 4);
                    if (1.0f > Float.MAX_VALUE || 1.0f < 0.0f || 1.0f > 1.0f) {
                        ds.g(lra.p("lightingIntensity", " must be ", "finite and in 0f..1f"));
                        return null;
                    }
                    t06 t06Var = new t06(1.0f, x3gVarE0, x3gVarE1);
                    if (0.04f > Float.MAX_VALUE || 0.04f < -1.0f || 0.04f > 1.0f) {
                        ds.g(lra.p("whitePointDelta", " must be ", "finite and in -1f..1f"));
                        return null;
                    }
                    r16Var.t = new bz5(t06Var, null, new t06(0.04f, x3gVarE0, x3gVarE1));
                    r16Var.u = 1.5f;
                    q16Var.a(z ? 1.0f : 0.0f);
                    return woi.a;
                }
            });
            uu5Var.t0(objT2);
        }
        sr9 sr9VarB = bv3.B(sr9Var, new j96(ea6Var, b, 4), (o16) objT2);
        uu5Var.r(false);
        return sr9VarB;
    }

    public static final sr9 l(sr9 sr9Var, ea6 ea6Var, float f2, uu5 uu5Var) {
        sr9Var.getClass();
        ea6Var.getClass();
        return ((Boolean) uu5Var.k(a)).booleanValue() ? d26.B(sr9Var, ea6Var, f2, 4) : sr9Var;
    }

    public static final ea6 m(ea6 ea6Var, uu5 uu5Var) {
        ea6Var.getClass();
        uu5Var.i0(813850292);
        if (!((Boolean) uu5Var.k(a)).booleanValue()) {
            ea6Var = null;
        }
        uu5Var.r(false);
        return ea6Var;
    }

    public static final sr9 n(sr9 sr9Var, ea6 ea6Var, uu5 uu5Var, int i2, int i3) {
        sr9Var.getClass();
        float f2 = (i3 & 2) != 0 ? 28.0f : 9.0f;
        w16 w16Var = (w16) uu5Var.k(x16.a);
        boolean zG = uu5Var.g(w16Var) | ((((i2 & 896) ^ 384) > 256 && uu5Var.d(f2)) || (i2 & 384) == 256);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = w16Var.b(f2, w16Var.a(true)).a(new sp5((byte) 8));
            uu5Var.t0(objT);
        }
        return bv3.B(sr9Var, new j96(ea6Var, null, 6), (o16) objT);
    }

    public static final ey5 o(uu5 uu5Var) {
        Float fValueOf;
        uu5Var.i0(972430299);
        if (Build.VERSION.SDK_INT < 34) {
            ey5 ey5Var = new ey5(15, false);
            uu5Var.r(false);
            return ey5Var;
        }
        Context context = (Context) uu5Var.k(st.b);
        boolean zG = uu5Var.g(context);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            UiModeManager uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
            objT = null;
            if (uiModeManager != null) {
                try {
                    fValueOf = Float.valueOf(uiModeManager.getContrast());
                } catch (LinkageError unused) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    objT = uiModeManager;
                }
            }
            uu5Var.t0(objT);
        }
        UiModeManager uiModeManager2 = (UiModeManager) objT;
        boolean zG2 = uu5Var.g(uiModeManager2);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == obj) {
            objT2 = new b4b(uiModeManager2 != null ? uiModeManager2.getContrast() : 0.0f);
            uu5Var.t0(objT2);
        }
        b4b b4bVar = (b4b) objT2;
        boolean zI = uu5Var.i(uiModeManager2) | uu5Var.g(b4bVar) | uu5Var.i(context);
        Object objT3 = uu5Var.T();
        if (zI || objT3 == obj) {
            objT3 = new yh1((Object) uiModeManager2, (Object) context, (Object) b4bVar, (byte) 4);
            uu5Var.t0(objT3);
        }
        jn4.c(uiModeManager2, (gt5) objT3, uu5Var);
        boolean zD = uu5Var.d(b4bVar.h());
        Object objT4 = uu5Var.T();
        if (zD || objT4 == obj) {
            objT4 = new ey5(13, b4bVar.h() > 0.0f);
            uu5Var.t0(objT4);
        }
        ey5 ey5Var2 = (ey5) objT4;
        uu5Var.r(false);
        return ey5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.UiModeManager$ContrastChangeListener, i86] */
    public static final jd4 p(UiModeManager uiModeManager, Context context, final b4b b4bVar, kd4 kd4Var) {
        kd4Var.getClass();
        if (uiModeManager == 0) {
            return new l86((byte) 0);
        }
        ?? r3 = new UiModeManager.ContrastChangeListener() { // from class: i86
            @Override // android.app.UiModeManager.ContrastChangeListener
            public final void onContrastChanged(float f2) {
                b4bVar.i(f2);
            }
        };
        uiModeManager.addContrastChangeListener(context.getMainExecutor(), r3);
        return new m86(uiModeManager, r3);
    }

    public static final ea6 q(uu5 uu5Var) {
        ea6 ea6Var = (ea6) uu5Var.k(f);
        if (ea6Var == null) {
            uu5Var.i0(-712657078);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.g(uu5Var);
            }
            ea6Var = (ea6) objT;
        } else {
            uu5Var.i0(-2101199850);
        }
        uu5Var.r(false);
        return ea6Var;
    }
}
