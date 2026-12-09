package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p7e {
    public static final z3g a = new z3g(16.0f, 16.0f, 16.0f, 16.0f);

    public static final void a(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5Var.k0(528748690);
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
            sr9 sr9VarG = dtk.g(ttf.f(sr9Var, 1.0f), a);
            bo2 bo2VarA = zn2.a(new ee0(1.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG);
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
            cz2Var.g(do2.a, uu5Var, 54);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        sr9 sr9Var2 = sr9Var;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) sr9Var2, cz2Var, i, i2, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0115  */
    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x014f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0151  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01df  */
    /* JADX WARN: Code duplicated, block: B:119:0x0201  */
    /* JADX WARN: Code duplicated, block: B:121:0x0206  */
    /* JADX WARN: Code duplicated, block: B:124:0x0255  */
    /* JADX WARN: Code duplicated, block: B:126:0x0261  */
    /* JADX WARN: Code duplicated, block: B:128:0x0282  */
    /* JADX WARN: Code duplicated, block: B:131:0x0290  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x0113  */
    public static final void b(String str, boolean z, et5 et5Var, sr9 sr9Var, boolean z2, s1b s1bVar, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        s1b s1bVar2;
        int i7;
        int i8;
        cz2 cz2Var3;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        cz2 cz2Var4;
        cz2 cz2Var5;
        boolean z5;
        s1b s1bVar3;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var3;
        boolean z6;
        s1b s1bVar4;
        cz2 cz2Var6;
        long j;
        float f;
        po5 po5Var;
        cz2 cz2Var7;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(31136241);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i13 = i2 & 8;
        if (i13 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z2;
                    if (uu5Var.h(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        s1bVar2 = s1bVar;
                        if (uu5Var.g(s1bVar2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                        cz2Var3 = cz2Var;
                    } else {
                        cz2Var3 = cz2Var;
                        if ((i & 1572864) == 0) {
                            if (uu5Var.i(cz2Var3)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                    }
                    i10 = i3;
                    i11 = i2 & 128;
                    if (i11 != 0) {
                        if ((i & 12582912) == 0) {
                            if (uu5Var.i(cz2Var2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i10 |= i12;
                        }
                        if ((i10 & 4793491) != 4793490) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (uu5Var.Y(i10 & 1, z4)) {
                            pr9Var = pr9.q;
                            if (i13 != 0) {
                                sr9Var3 = pr9Var;
                            } else {
                                sr9Var3 = sr9Var2;
                            }
                            if (i4 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                            if (i6 != 0) {
                                s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                            } else {
                                s1bVar4 = s1bVar2;
                            }
                            if (i8 != 0) {
                                cz2Var3 = null;
                            }
                            if (i11 != 0) {
                                cz2Var6 = null;
                            } else {
                                cz2Var6 = cz2Var2;
                            }
                            if (z) {
                                uu5Var.i0(-132804707);
                                j = ((hc2) uu5Var.k(p6h.g)).i;
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-132747202);
                                j = ((pl8) uu5Var.k(sl8.a)).a.q;
                                uu5Var.r(false);
                            }
                            long j2 = j;
                            sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
                            if (z6) {
                                f = 1.0f;
                            } else {
                                f = 0.38f;
                            }
                            sr9 sr9VarK = h8e.k(sr9VarF, f);
                            egc egcVar = sl8.a;
                            s1b s1bVar5 = s1bVar4;
                            sr9 sr9Var4 = sr9Var3;
                            boolean z7 = z6;
                            sr9 sr9VarE0 = leg.E0(u6e.i0(v76.w(sr9VarK, qf2.g(((pl8) uu5Var.k(egcVar)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar5);
                            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                            int iHashCode = Long.hashCode(uu5Var.U);
                            scb scbVarM = uu5Var.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarE0);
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
                            if (cz2Var3 == null) {
                                uu5Var.i0(-287216009);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-287216008);
                                cz2Var3.p(uu5Var, 0);
                                ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                                uu5Var.r(false);
                            }
                            t5h t5hVar = ((pl8) uu5Var.k(egcVar)).b.j;
                            if (z) {
                                po5Var = po5.z;
                            } else {
                                po5Var = po5.x;
                            }
                            cz2 cz2Var8 = cz2Var3;
                            cz2Var7 = cz2Var6;
                            r4h.b(str, new xj7(1.0f, true), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i10 & 14, 0, 131000);
                            if (cz2Var7 == null) {
                                uu5Var.i0(-286847016);
                                uu5Var.r(false);
                            } else {
                                b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                                cz2Var7.p(uu5Var, 0);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            cz2Var4 = cz2Var7;
                            sr9Var2 = sr9Var4;
                            z5 = z7;
                            s1bVar3 = s1bVar5;
                            cz2Var5 = cz2Var8;
                        } else {
                            uu5Var.b0();
                            cz2Var4 = cz2Var2;
                            cz2Var5 = cz2Var3;
                            z5 = z3;
                            s1bVar3 = s1bVar2;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                        }
                    }
                    i10 |= 12582912;
                    if ((i10 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i10 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i13 != 0) {
                            sr9Var3 = pr9Var;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if (i8 != 0) {
                            cz2Var3 = null;
                        }
                        if (i11 != 0) {
                            cz2Var6 = null;
                        } else {
                            cz2Var6 = cz2Var2;
                        }
                        if (z) {
                            uu5Var.i0(-132804707);
                            j = ((hc2) uu5Var.k(p6h.g)).i;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-132747202);
                            j = ((pl8) uu5Var.k(sl8.a)).a.q;
                            uu5Var.r(false);
                        }
                        long j3 = j;
                        sr9 sr9VarF2 = ttf.f(sr9Var3, 1.0f);
                        if (z6) {
                            f = 1.0f;
                        } else {
                            f = 0.38f;
                        }
                        sr9 sr9VarK2 = h8e.k(sr9VarF2, f);
                        egc egcVar2 = sl8.a;
                        s1b s1bVar6 = s1bVar4;
                        sr9 sr9Var5 = sr9Var3;
                        boolean z8 = z6;
                        sr9 sr9VarE1 = leg.E0(u6e.i0(v76.w(sr9VarK2, qf2.g(((pl8) uu5Var.k(egcVar2)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar6);
                        xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        scb scbVarM2 = uu5Var.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarE1);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA2);
                        tl8.P(akd.x, uu5Var, scbVarM2);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1);
                        if (cz2Var3 == null) {
                            uu5Var.i0(-287216009);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-287216008);
                            cz2Var3.p(uu5Var, 0);
                            ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                            uu5Var.r(false);
                        }
                        t5h t5hVar2 = ((pl8) uu5Var.k(egcVar2)).b.j;
                        if (z) {
                            po5Var = po5.z;
                        } else {
                            po5Var = po5.x;
                        }
                        cz2 cz2Var9 = cz2Var3;
                        cz2Var7 = cz2Var6;
                        r4h.b(str, new xj7(1.0f, true), j3, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, i10 & 14, 0, 131000);
                        if (cz2Var7 == null) {
                            uu5Var.i0(-286847016);
                            uu5Var.r(false);
                        } else {
                            b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                            cz2Var7.p(uu5Var, 0);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        cz2Var4 = cz2Var7;
                        sr9Var2 = sr9Var5;
                        z5 = z8;
                        s1bVar3 = s1bVar6;
                        cz2Var5 = cz2Var9;
                    } else {
                        uu5Var.b0();
                        cz2Var4 = cz2Var2;
                        cz2Var5 = cz2Var3;
                        z5 = z3;
                        s1bVar3 = s1bVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                    }
                }
                i3 |= 196608;
                s1bVar2 = s1bVar;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    cz2Var3 = cz2Var;
                } else {
                    cz2Var3 = cz2Var;
                    if ((i & 1572864) == 0) {
                        if (uu5Var.i(cz2Var3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i3;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((i & 12582912) == 0) {
                        if (uu5Var.i(cz2Var2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i10 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i13 != 0) {
                            sr9Var3 = pr9Var;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if (i8 != 0) {
                            cz2Var3 = null;
                        }
                        if (i11 != 0) {
                            cz2Var6 = null;
                        } else {
                            cz2Var6 = cz2Var2;
                        }
                        if (z) {
                            uu5Var.i0(-132804707);
                            j = ((hc2) uu5Var.k(p6h.g)).i;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-132747202);
                            j = ((pl8) uu5Var.k(sl8.a)).a.q;
                            uu5Var.r(false);
                        }
                        long j4 = j;
                        sr9 sr9VarF3 = ttf.f(sr9Var3, 1.0f);
                        if (z6) {
                            f = 1.0f;
                        } else {
                            f = 0.38f;
                        }
                        sr9 sr9VarK3 = h8e.k(sr9VarF3, f);
                        egc egcVar3 = sl8.a;
                        s1b s1bVar7 = s1bVar4;
                        sr9 sr9Var6 = sr9Var3;
                        boolean z9 = z6;
                        sr9 sr9VarE2 = leg.E0(u6e.i0(v76.w(sr9VarK3, qf2.g(((pl8) uu5Var.k(egcVar3)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar7);
                        xhd xhdVarA3 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        scb scbVarM3 = uu5Var.m();
                        sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarE2);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA3);
                        tl8.P(akd.x, uu5Var, scbVarM3);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF4);
                        if (cz2Var3 == null) {
                            uu5Var.i0(-287216009);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-287216008);
                            cz2Var3.p(uu5Var, 0);
                            ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                            uu5Var.r(false);
                        }
                        t5h t5hVar3 = ((pl8) uu5Var.k(egcVar3)).b.j;
                        if (z) {
                            po5Var = po5.z;
                        } else {
                            po5Var = po5.x;
                        }
                        cz2 cz2Var10 = cz2Var3;
                        cz2Var7 = cz2Var6;
                        r4h.b(str, new xj7(1.0f, true), j4, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var, i10 & 14, 0, 131000);
                        if (cz2Var7 == null) {
                            uu5Var.i0(-286847016);
                            uu5Var.r(false);
                        } else {
                            b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                            cz2Var7.p(uu5Var, 0);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        cz2Var4 = cz2Var7;
                        sr9Var2 = sr9Var6;
                        z5 = z9;
                        s1bVar3 = s1bVar7;
                        cz2Var5 = cz2Var10;
                    } else {
                        uu5Var.b0();
                        cz2Var4 = cz2Var2;
                        cz2Var5 = cz2Var3;
                        z5 = z3;
                        s1bVar3 = s1bVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                    }
                }
                i10 |= 12582912;
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j5 = j;
                    sr9 sr9VarF5 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK4 = h8e.k(sr9VarF5, f);
                    egc egcVar4 = sl8.a;
                    s1b s1bVar8 = s1bVar4;
                    sr9 sr9Var7 = sr9Var3;
                    boolean z10 = z6;
                    sr9 sr9VarE3 = leg.E0(u6e.i0(v76.w(sr9VarK4, qf2.g(((pl8) uu5Var.k(egcVar4)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar8);
                    xhd xhdVarA4 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarE3);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA4);
                    tl8.P(akd.x, uu5Var, scbVarM4);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF6);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar4 = ((pl8) uu5Var.k(egcVar4)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var11 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j5, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar4, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var7;
                    z5 = z10;
                    s1bVar3 = s1bVar8;
                    cz2Var5 = cz2Var11;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i3 |= 24576;
            z3 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    cz2Var3 = cz2Var;
                } else {
                    cz2Var3 = cz2Var;
                    if ((i & 1572864) == 0) {
                        if (uu5Var.i(cz2Var3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i3;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((i & 12582912) == 0) {
                        if (uu5Var.i(cz2Var2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i10 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i13 != 0) {
                            sr9Var3 = pr9Var;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if (i8 != 0) {
                            cz2Var3 = null;
                        }
                        if (i11 != 0) {
                            cz2Var6 = null;
                        } else {
                            cz2Var6 = cz2Var2;
                        }
                        if (z) {
                            uu5Var.i0(-132804707);
                            j = ((hc2) uu5Var.k(p6h.g)).i;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-132747202);
                            j = ((pl8) uu5Var.k(sl8.a)).a.q;
                            uu5Var.r(false);
                        }
                        long j6 = j;
                        sr9 sr9VarF7 = ttf.f(sr9Var3, 1.0f);
                        if (z6) {
                            f = 1.0f;
                        } else {
                            f = 0.38f;
                        }
                        sr9 sr9VarK5 = h8e.k(sr9VarF7, f);
                        egc egcVar5 = sl8.a;
                        s1b s1bVar9 = s1bVar4;
                        sr9 sr9Var8 = sr9Var3;
                        boolean z11 = z6;
                        sr9 sr9VarE4 = leg.E0(u6e.i0(v76.w(sr9VarK5, qf2.g(((pl8) uu5Var.k(egcVar5)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar9);
                        xhd xhdVarA5 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode5 = Long.hashCode(uu5Var.U);
                        scb scbVarM5 = uu5Var.m();
                        sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarE4);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA5);
                        tl8.P(akd.x, uu5Var, scbVarM5);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode5));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF8);
                        if (cz2Var3 == null) {
                            uu5Var.i0(-287216009);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-287216008);
                            cz2Var3.p(uu5Var, 0);
                            ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                            uu5Var.r(false);
                        }
                        t5h t5hVar5 = ((pl8) uu5Var.k(egcVar5)).b.j;
                        if (z) {
                            po5Var = po5.z;
                        } else {
                            po5Var = po5.x;
                        }
                        cz2 cz2Var12 = cz2Var3;
                        cz2Var7 = cz2Var6;
                        r4h.b(str, new xj7(1.0f, true), j6, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar5, uu5Var, i10 & 14, 0, 131000);
                        if (cz2Var7 == null) {
                            uu5Var.i0(-286847016);
                            uu5Var.r(false);
                        } else {
                            b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                            cz2Var7.p(uu5Var, 0);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        cz2Var4 = cz2Var7;
                        sr9Var2 = sr9Var8;
                        z5 = z11;
                        s1bVar3 = s1bVar9;
                        cz2Var5 = cz2Var12;
                    } else {
                        uu5Var.b0();
                        cz2Var4 = cz2Var2;
                        cz2Var5 = cz2Var3;
                        z5 = z3;
                        s1bVar3 = s1bVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                    }
                }
                i10 |= 12582912;
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j7 = j;
                    sr9 sr9VarF9 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK6 = h8e.k(sr9VarF9, f);
                    egc egcVar6 = sl8.a;
                    s1b s1bVar10 = s1bVar4;
                    sr9 sr9Var9 = sr9Var3;
                    boolean z12 = z6;
                    sr9 sr9VarE5 = leg.E0(u6e.i0(v76.w(sr9VarK6, qf2.g(((pl8) uu5Var.k(egcVar6)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar10);
                    xhd xhdVarA6 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode6 = Long.hashCode(uu5Var.U);
                    scb scbVarM6 = uu5Var.m();
                    sr9 sr9VarF10 = v7h.f0(uu5Var, sr9VarE5);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA6);
                    tl8.P(akd.x, uu5Var, scbVarM6);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode6));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF10);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar6 = ((pl8) uu5Var.k(egcVar6)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var13 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j7, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar6, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var9;
                    z5 = z12;
                    s1bVar3 = s1bVar10;
                    cz2Var5 = cz2Var13;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i3 |= 196608;
            s1bVar2 = s1bVar;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                cz2Var3 = cz2Var;
            } else {
                cz2Var3 = cz2Var;
                if ((i & 1572864) == 0) {
                    if (uu5Var.i(cz2Var3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i3;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((i & 12582912) == 0) {
                    if (uu5Var.i(cz2Var2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j8 = j;
                    sr9 sr9VarF11 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK7 = h8e.k(sr9VarF11, f);
                    egc egcVar7 = sl8.a;
                    s1b s1bVar11 = s1bVar4;
                    sr9 sr9Var10 = sr9Var3;
                    boolean z13 = z6;
                    sr9 sr9VarE6 = leg.E0(u6e.i0(v76.w(sr9VarK7, qf2.g(((pl8) uu5Var.k(egcVar7)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar11);
                    xhd xhdVarA7 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode7 = Long.hashCode(uu5Var.U);
                    scb scbVarM7 = uu5Var.m();
                    sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarE6);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA7);
                    tl8.P(akd.x, uu5Var, scbVarM7);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF12);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar7 = ((pl8) uu5Var.k(egcVar7)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var14 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j8, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar7, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var10;
                    z5 = z13;
                    s1bVar3 = s1bVar11;
                    cz2Var5 = cz2Var14;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i10 |= 12582912;
            if ((i10 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i10 & 1, z4)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if (i8 != 0) {
                    cz2Var3 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var2;
                }
                if (z) {
                    uu5Var.i0(-132804707);
                    j = ((hc2) uu5Var.k(p6h.g)).i;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-132747202);
                    j = ((pl8) uu5Var.k(sl8.a)).a.q;
                    uu5Var.r(false);
                }
                long j9 = j;
                sr9 sr9VarF13 = ttf.f(sr9Var3, 1.0f);
                if (z6) {
                    f = 1.0f;
                } else {
                    f = 0.38f;
                }
                sr9 sr9VarK8 = h8e.k(sr9VarF13, f);
                egc egcVar8 = sl8.a;
                s1b s1bVar12 = s1bVar4;
                sr9 sr9Var11 = sr9Var3;
                boolean z14 = z6;
                sr9 sr9VarE7 = leg.E0(u6e.i0(v76.w(sr9VarK8, qf2.g(((pl8) uu5Var.k(egcVar8)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar12);
                xhd xhdVarA8 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode8 = Long.hashCode(uu5Var.U);
                scb scbVarM8 = uu5Var.m();
                sr9 sr9VarF14 = v7h.f0(uu5Var, sr9VarE7);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA8);
                tl8.P(akd.x, uu5Var, scbVarM8);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode8));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF14);
                if (cz2Var3 == null) {
                    uu5Var.i0(-287216009);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-287216008);
                    cz2Var3.p(uu5Var, 0);
                    ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                    uu5Var.r(false);
                }
                t5h t5hVar8 = ((pl8) uu5Var.k(egcVar8)).b.j;
                if (z) {
                    po5Var = po5.z;
                } else {
                    po5Var = po5.x;
                }
                cz2 cz2Var15 = cz2Var3;
                cz2Var7 = cz2Var6;
                r4h.b(str, new xj7(1.0f, true), j9, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar8, uu5Var, i10 & 14, 0, 131000);
                if (cz2Var7 == null) {
                    uu5Var.i0(-286847016);
                    uu5Var.r(false);
                } else {
                    b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                    cz2Var7.p(uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                cz2Var4 = cz2Var7;
                sr9Var2 = sr9Var11;
                z5 = z14;
                s1bVar3 = s1bVar12;
                cz2Var5 = cz2Var15;
            } else {
                uu5Var.b0();
                cz2Var4 = cz2Var2;
                cz2Var5 = cz2Var3;
                z5 = z3;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z3 = z2;
                if (uu5Var.h(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    cz2Var3 = cz2Var;
                } else {
                    cz2Var3 = cz2Var;
                    if ((i & 1572864) == 0) {
                        if (uu5Var.i(cz2Var3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i3;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((i & 12582912) == 0) {
                        if (uu5Var.i(cz2Var2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i10 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i13 != 0) {
                            sr9Var3 = pr9Var;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if (i8 != 0) {
                            cz2Var3 = null;
                        }
                        if (i11 != 0) {
                            cz2Var6 = null;
                        } else {
                            cz2Var6 = cz2Var2;
                        }
                        if (z) {
                            uu5Var.i0(-132804707);
                            j = ((hc2) uu5Var.k(p6h.g)).i;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-132747202);
                            j = ((pl8) uu5Var.k(sl8.a)).a.q;
                            uu5Var.r(false);
                        }
                        long j10 = j;
                        sr9 sr9VarF15 = ttf.f(sr9Var3, 1.0f);
                        if (z6) {
                            f = 1.0f;
                        } else {
                            f = 0.38f;
                        }
                        sr9 sr9VarK9 = h8e.k(sr9VarF15, f);
                        egc egcVar9 = sl8.a;
                        s1b s1bVar13 = s1bVar4;
                        sr9 sr9Var12 = sr9Var3;
                        boolean z15 = z6;
                        sr9 sr9VarE8 = leg.E0(u6e.i0(v76.w(sr9VarK9, qf2.g(((pl8) uu5Var.k(egcVar9)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar13);
                        xhd xhdVarA9 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode9 = Long.hashCode(uu5Var.U);
                        scb scbVarM9 = uu5Var.m();
                        sr9 sr9VarF16 = v7h.f0(uu5Var, sr9VarE8);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA9);
                        tl8.P(akd.x, uu5Var, scbVarM9);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode9));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF16);
                        if (cz2Var3 == null) {
                            uu5Var.i0(-287216009);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-287216008);
                            cz2Var3.p(uu5Var, 0);
                            ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                            uu5Var.r(false);
                        }
                        t5h t5hVar9 = ((pl8) uu5Var.k(egcVar9)).b.j;
                        if (z) {
                            po5Var = po5.z;
                        } else {
                            po5Var = po5.x;
                        }
                        cz2 cz2Var16 = cz2Var3;
                        cz2Var7 = cz2Var6;
                        r4h.b(str, new xj7(1.0f, true), j10, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar9, uu5Var, i10 & 14, 0, 131000);
                        if (cz2Var7 == null) {
                            uu5Var.i0(-286847016);
                            uu5Var.r(false);
                        } else {
                            b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                            cz2Var7.p(uu5Var, 0);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        cz2Var4 = cz2Var7;
                        sr9Var2 = sr9Var12;
                        z5 = z15;
                        s1bVar3 = s1bVar13;
                        cz2Var5 = cz2Var16;
                    } else {
                        uu5Var.b0();
                        cz2Var4 = cz2Var2;
                        cz2Var5 = cz2Var3;
                        z5 = z3;
                        s1bVar3 = s1bVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                    }
                }
                i10 |= 12582912;
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j11 = j;
                    sr9 sr9VarF17 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK10 = h8e.k(sr9VarF17, f);
                    egc egcVar10 = sl8.a;
                    s1b s1bVar14 = s1bVar4;
                    sr9 sr9Var13 = sr9Var3;
                    boolean z16 = z6;
                    sr9 sr9VarE9 = leg.E0(u6e.i0(v76.w(sr9VarK10, qf2.g(((pl8) uu5Var.k(egcVar10)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar14);
                    xhd xhdVarA10 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode10 = Long.hashCode(uu5Var.U);
                    scb scbVarM10 = uu5Var.m();
                    sr9 sr9VarF18 = v7h.f0(uu5Var, sr9VarE9);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA10);
                    tl8.P(akd.x, uu5Var, scbVarM10);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode10));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF18);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar10 = ((pl8) uu5Var.k(egcVar10)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var17 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j11, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar10, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var13;
                    z5 = z16;
                    s1bVar3 = s1bVar14;
                    cz2Var5 = cz2Var17;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i3 |= 196608;
            s1bVar2 = s1bVar;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                cz2Var3 = cz2Var;
            } else {
                cz2Var3 = cz2Var;
                if ((i & 1572864) == 0) {
                    if (uu5Var.i(cz2Var3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i3;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((i & 12582912) == 0) {
                    if (uu5Var.i(cz2Var2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j12 = j;
                    sr9 sr9VarF19 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK11 = h8e.k(sr9VarF19, f);
                    egc egcVar11 = sl8.a;
                    s1b s1bVar15 = s1bVar4;
                    sr9 sr9Var14 = sr9Var3;
                    boolean z17 = z6;
                    sr9 sr9VarE10 = leg.E0(u6e.i0(v76.w(sr9VarK11, qf2.g(((pl8) uu5Var.k(egcVar11)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar15);
                    xhd xhdVarA11 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode11 = Long.hashCode(uu5Var.U);
                    scb scbVarM11 = uu5Var.m();
                    sr9 sr9VarF110 = v7h.f0(uu5Var, sr9VarE10);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA11);
                    tl8.P(akd.x, uu5Var, scbVarM11);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF110);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar11 = ((pl8) uu5Var.k(egcVar11)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var18 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j12, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar11, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var14;
                    z5 = z17;
                    s1bVar3 = s1bVar15;
                    cz2Var5 = cz2Var18;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i10 |= 12582912;
            if ((i10 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i10 & 1, z4)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if (i8 != 0) {
                    cz2Var3 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var2;
                }
                if (z) {
                    uu5Var.i0(-132804707);
                    j = ((hc2) uu5Var.k(p6h.g)).i;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-132747202);
                    j = ((pl8) uu5Var.k(sl8.a)).a.q;
                    uu5Var.r(false);
                }
                long j13 = j;
                sr9 sr9VarF111 = ttf.f(sr9Var3, 1.0f);
                if (z6) {
                    f = 1.0f;
                } else {
                    f = 0.38f;
                }
                sr9 sr9VarK12 = h8e.k(sr9VarF111, f);
                egc egcVar12 = sl8.a;
                s1b s1bVar16 = s1bVar4;
                sr9 sr9Var15 = sr9Var3;
                boolean z18 = z6;
                sr9 sr9VarE11 = leg.E0(u6e.i0(v76.w(sr9VarK12, qf2.g(((pl8) uu5Var.k(egcVar12)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar16);
                xhd xhdVarA12 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode12 = Long.hashCode(uu5Var.U);
                scb scbVarM12 = uu5Var.m();
                sr9 sr9VarF112 = v7h.f0(uu5Var, sr9VarE11);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA12);
                tl8.P(akd.x, uu5Var, scbVarM12);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode12));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF112);
                if (cz2Var3 == null) {
                    uu5Var.i0(-287216009);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-287216008);
                    cz2Var3.p(uu5Var, 0);
                    ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                    uu5Var.r(false);
                }
                t5h t5hVar12 = ((pl8) uu5Var.k(egcVar12)).b.j;
                if (z) {
                    po5Var = po5.z;
                } else {
                    po5Var = po5.x;
                }
                cz2 cz2Var19 = cz2Var3;
                cz2Var7 = cz2Var6;
                r4h.b(str, new xj7(1.0f, true), j13, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar12, uu5Var, i10 & 14, 0, 131000);
                if (cz2Var7 == null) {
                    uu5Var.i0(-286847016);
                    uu5Var.r(false);
                } else {
                    b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                    cz2Var7.p(uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                cz2Var4 = cz2Var7;
                sr9Var2 = sr9Var15;
                z5 = z18;
                s1bVar3 = s1bVar16;
                cz2Var5 = cz2Var19;
            } else {
                uu5Var.b0();
                cz2Var4 = cz2Var2;
                cz2Var5 = cz2Var3;
                z5 = z3;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
            }
        }
        i3 |= 24576;
        z3 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                s1bVar2 = s1bVar;
                if (uu5Var.g(s1bVar2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                cz2Var3 = cz2Var;
            } else {
                cz2Var3 = cz2Var;
                if ((i & 1572864) == 0) {
                    if (uu5Var.i(cz2Var3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i3;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((i & 12582912) == 0) {
                    if (uu5Var.i(cz2Var2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                if ((i10 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i10 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if (i8 != 0) {
                        cz2Var3 = null;
                    }
                    if (i11 != 0) {
                        cz2Var6 = null;
                    } else {
                        cz2Var6 = cz2Var2;
                    }
                    if (z) {
                        uu5Var.i0(-132804707);
                        j = ((hc2) uu5Var.k(p6h.g)).i;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-132747202);
                        j = ((pl8) uu5Var.k(sl8.a)).a.q;
                        uu5Var.r(false);
                    }
                    long j14 = j;
                    sr9 sr9VarF113 = ttf.f(sr9Var3, 1.0f);
                    if (z6) {
                        f = 1.0f;
                    } else {
                        f = 0.38f;
                    }
                    sr9 sr9VarK13 = h8e.k(sr9VarF113, f);
                    egc egcVar13 = sl8.a;
                    s1b s1bVar17 = s1bVar4;
                    sr9 sr9Var16 = sr9Var3;
                    boolean z19 = z6;
                    sr9 sr9VarE12 = leg.E0(u6e.i0(v76.w(sr9VarK13, qf2.g(((pl8) uu5Var.k(egcVar13)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar17);
                    xhd xhdVarA13 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode13 = Long.hashCode(uu5Var.U);
                    scb scbVarM13 = uu5Var.m();
                    sr9 sr9VarF114 = v7h.f0(uu5Var, sr9VarE12);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA13);
                    tl8.P(akd.x, uu5Var, scbVarM13);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode13));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF114);
                    if (cz2Var3 == null) {
                        uu5Var.i0(-287216009);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-287216008);
                        cz2Var3.p(uu5Var, 0);
                        ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                        uu5Var.r(false);
                    }
                    t5h t5hVar13 = ((pl8) uu5Var.k(egcVar13)).b.j;
                    if (z) {
                        po5Var = po5.z;
                    } else {
                        po5Var = po5.x;
                    }
                    cz2 cz2Var110 = cz2Var3;
                    cz2Var7 = cz2Var6;
                    r4h.b(str, new xj7(1.0f, true), j14, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar13, uu5Var, i10 & 14, 0, 131000);
                    if (cz2Var7 == null) {
                        uu5Var.i0(-286847016);
                        uu5Var.r(false);
                    } else {
                        b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                        cz2Var7.p(uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    cz2Var4 = cz2Var7;
                    sr9Var2 = sr9Var16;
                    z5 = z19;
                    s1bVar3 = s1bVar17;
                    cz2Var5 = cz2Var110;
                } else {
                    uu5Var.b0();
                    cz2Var4 = cz2Var2;
                    cz2Var5 = cz2Var3;
                    z5 = z3;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
                }
            }
            i10 |= 12582912;
            if ((i10 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i10 & 1, z4)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if (i8 != 0) {
                    cz2Var3 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var2;
                }
                if (z) {
                    uu5Var.i0(-132804707);
                    j = ((hc2) uu5Var.k(p6h.g)).i;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-132747202);
                    j = ((pl8) uu5Var.k(sl8.a)).a.q;
                    uu5Var.r(false);
                }
                long j15 = j;
                sr9 sr9VarF115 = ttf.f(sr9Var3, 1.0f);
                if (z6) {
                    f = 1.0f;
                } else {
                    f = 0.38f;
                }
                sr9 sr9VarK14 = h8e.k(sr9VarF115, f);
                egc egcVar14 = sl8.a;
                s1b s1bVar18 = s1bVar4;
                sr9 sr9Var17 = sr9Var3;
                boolean z110 = z6;
                sr9 sr9VarE13 = leg.E0(u6e.i0(v76.w(sr9VarK14, qf2.g(((pl8) uu5Var.k(egcVar14)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar18);
                xhd xhdVarA14 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode14 = Long.hashCode(uu5Var.U);
                scb scbVarM14 = uu5Var.m();
                sr9 sr9VarF116 = v7h.f0(uu5Var, sr9VarE13);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA14);
                tl8.P(akd.x, uu5Var, scbVarM14);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode14));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF116);
                if (cz2Var3 == null) {
                    uu5Var.i0(-287216009);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-287216008);
                    cz2Var3.p(uu5Var, 0);
                    ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                    uu5Var.r(false);
                }
                t5h t5hVar14 = ((pl8) uu5Var.k(egcVar14)).b.j;
                if (z) {
                    po5Var = po5.z;
                } else {
                    po5Var = po5.x;
                }
                cz2 cz2Var111 = cz2Var3;
                cz2Var7 = cz2Var6;
                r4h.b(str, new xj7(1.0f, true), j15, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar14, uu5Var, i10 & 14, 0, 131000);
                if (cz2Var7 == null) {
                    uu5Var.i0(-286847016);
                    uu5Var.r(false);
                } else {
                    b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                    cz2Var7.p(uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                cz2Var4 = cz2Var7;
                sr9Var2 = sr9Var17;
                z5 = z110;
                s1bVar3 = s1bVar18;
                cz2Var5 = cz2Var111;
            } else {
                uu5Var.b0();
                cz2Var4 = cz2Var2;
                cz2Var5 = cz2Var3;
                z5 = z3;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
            }
        }
        i3 |= 196608;
        s1bVar2 = s1bVar;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            cz2Var3 = cz2Var;
        } else {
            cz2Var3 = cz2Var;
            if ((i & 1572864) == 0) {
                if (uu5Var.i(cz2Var3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        i10 = i3;
        i11 = i2 & 128;
        if (i11 != 0) {
            if ((i & 12582912) == 0) {
                if (uu5Var.i(cz2Var2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i10 |= i12;
            }
            if ((i10 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i10 & 1, z4)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if (i8 != 0) {
                    cz2Var3 = null;
                }
                if (i11 != 0) {
                    cz2Var6 = null;
                } else {
                    cz2Var6 = cz2Var2;
                }
                if (z) {
                    uu5Var.i0(-132804707);
                    j = ((hc2) uu5Var.k(p6h.g)).i;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-132747202);
                    j = ((pl8) uu5Var.k(sl8.a)).a.q;
                    uu5Var.r(false);
                }
                long j16 = j;
                sr9 sr9VarF117 = ttf.f(sr9Var3, 1.0f);
                if (z6) {
                    f = 1.0f;
                } else {
                    f = 0.38f;
                }
                sr9 sr9VarK15 = h8e.k(sr9VarF117, f);
                egc egcVar15 = sl8.a;
                s1b s1bVar19 = s1bVar4;
                sr9 sr9Var18 = sr9Var3;
                boolean z111 = z6;
                sr9 sr9VarE14 = leg.E0(u6e.i0(v76.w(sr9VarK15, qf2.g(((pl8) uu5Var.k(egcVar15)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar19);
                xhd xhdVarA15 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode15 = Long.hashCode(uu5Var.U);
                scb scbVarM15 = uu5Var.m();
                sr9 sr9VarF118 = v7h.f0(uu5Var, sr9VarE14);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA15);
                tl8.P(akd.x, uu5Var, scbVarM15);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode15));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF118);
                if (cz2Var3 == null) {
                    uu5Var.i0(-287216009);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-287216008);
                    cz2Var3.p(uu5Var, 0);
                    ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                    uu5Var.r(false);
                }
                t5h t5hVar15 = ((pl8) uu5Var.k(egcVar15)).b.j;
                if (z) {
                    po5Var = po5.z;
                } else {
                    po5Var = po5.x;
                }
                cz2 cz2Var112 = cz2Var3;
                cz2Var7 = cz2Var6;
                r4h.b(str, new xj7(1.0f, true), j16, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar15, uu5Var, i10 & 14, 0, 131000);
                if (cz2Var7 == null) {
                    uu5Var.i0(-286847016);
                    uu5Var.r(false);
                } else {
                    b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                    cz2Var7.p(uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                cz2Var4 = cz2Var7;
                sr9Var2 = sr9Var18;
                z5 = z111;
                s1bVar3 = s1bVar19;
                cz2Var5 = cz2Var112;
            } else {
                uu5Var.b0();
                cz2Var4 = cz2Var2;
                cz2Var5 = cz2Var3;
                z5 = z3;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
            }
        }
        i10 |= 12582912;
        if ((i10 & 4793491) != 4793490) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i10 & 1, z4)) {
            pr9Var = pr9.q;
            if (i13 != 0) {
                sr9Var3 = pr9Var;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (i6 != 0) {
                s1bVar4 = new s1b(16.0f, 14.0f, 16.0f, 14.0f);
            } else {
                s1bVar4 = s1bVar2;
            }
            if (i8 != 0) {
                cz2Var3 = null;
            }
            if (i11 != 0) {
                cz2Var6 = null;
            } else {
                cz2Var6 = cz2Var2;
            }
            if (z) {
                uu5Var.i0(-132804707);
                j = ((hc2) uu5Var.k(p6h.g)).i;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-132747202);
                j = ((pl8) uu5Var.k(sl8.a)).a.q;
                uu5Var.r(false);
            }
            long j17 = j;
            sr9 sr9VarF119 = ttf.f(sr9Var3, 1.0f);
            if (z6) {
                f = 1.0f;
            } else {
                f = 0.38f;
            }
            sr9 sr9VarK16 = h8e.k(sr9VarF119, f);
            egc egcVar16 = sl8.a;
            s1b s1bVar110 = s1bVar4;
            sr9 sr9Var19 = sr9Var3;
            boolean z112 = z6;
            sr9 sr9VarE15 = leg.E0(u6e.i0(v76.w(sr9VarK16, qf2.g(((pl8) uu5Var.k(egcVar16)).a.G, uu5Var), qt.e), z, z6, null, et5Var, 12), s1bVar110);
            xhd xhdVarA16 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode16 = Long.hashCode(uu5Var.U);
            scb scbVarM16 = uu5Var.m();
            sr9 sr9VarF1110 = v7h.f0(uu5Var, sr9VarE15);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA16);
            tl8.P(akd.x, uu5Var, scbVarM16);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode16));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1110);
            if (cz2Var3 == null) {
                uu5Var.i0(-287216009);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-287216008);
                cz2Var3.p(uu5Var, 0);
                ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
                uu5Var.r(false);
            }
            t5h t5hVar16 = ((pl8) uu5Var.k(egcVar16)).b.j;
            if (z) {
                po5Var = po5.z;
            } else {
                po5Var = po5.x;
            }
            cz2 cz2Var113 = cz2Var3;
            cz2Var7 = cz2Var6;
            r4h.b(str, new xj7(1.0f, true), j17, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar16, uu5Var, i10 & 14, 0, 131000);
            if (cz2Var7 == null) {
                uu5Var.i0(-286847016);
                uu5Var.r(false);
            } else {
                b3.r(8.0f, -286847015, uu5Var, uu5Var, pr9Var);
                cz2Var7.p(uu5Var, 0);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            cz2Var4 = cz2Var7;
            sr9Var2 = sr9Var19;
            z5 = z112;
            s1bVar3 = s1bVar110;
            cz2Var5 = cz2Var113;
        } else {
            uu5Var.b0();
            cz2Var4 = cz2Var2;
            cz2Var5 = cz2Var3;
            z5 = z3;
            s1bVar3 = s1bVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e4c(str, z, et5Var, sr9Var2, z5, s1bVar3, cz2Var5, cz2Var4, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x018a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0196  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, boolean z, et5 et5Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        cz2 cz2Var2;
        boolean z2;
        sr9 sr9Var2;
        cz2 cz2Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        boolean z3;
        Object objT;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(-495000025);
        int i3 = (uu5Var2.g(str) ? 4 : 2) | i | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        int i4 = i3 | 3072;
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                cz2Var2 = cz2Var;
                i4 |= uu5Var2.i(cz2Var2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i4 & 1, z2)) {
                if (i5 != 0) {
                    cz2Var2 = null;
                }
                pr9Var = pr9.q;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                zk4 zk4Var = sl8.a;
                sr9 sr9VarW = v76.w(sr9VarF, qf2.g(((pl8) uu5Var2.k(zk4Var)).a.G, uu5Var2), qt.e);
                hgd hgdVar = new hgd(2);
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objT = uu5Var2.T();
                if (z3 || objT == a13.a) {
                    objT = new i4c(et5Var, (byte) 7);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarG0 = leg.G0(o7g.v0(sr9VarW, z, hgdVar, (gt5) objT), 16.0f, 10.0f);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                if (cz2Var2 == null) {
                    uu5Var2.i0(-1072067455);
                    uu5Var2.r(false);
                } else {
                    bvc.r(uu5Var2, -1072067454, 0, cz2Var2, uu5Var2);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
                    uu5Var2.r(false);
                }
                sr9Var2 = pr9Var;
                r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, i4 & 14, 0, 131068);
                uu5Var2 = uu5Var;
                lt4.g(z, null, null, false, uu5Var2, ((i4 >> 3) & 14) | 48, 12);
                uu5Var2.r(true);
                cz2Var3 = cz2Var2;
            } else {
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                cz2Var3 = cz2Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new x52(str, z, et5Var, sr9Var2, cz2Var3, i, i2);
            }
        }
        i4 = i3 | 27648;
        cz2Var2 = cz2Var;
        if ((i4 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i4 & 1, z2)) {
            if (i5 != 0) {
                cz2Var2 = null;
            }
            pr9Var = pr9.q;
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            zk4 zk4Var2 = sl8.a;
            sr9 sr9VarW2 = v76.w(sr9VarF2, qf2.g(((pl8) uu5Var2.k(zk4Var2)).a.G, uu5Var2), qt.e);
            hgd hgdVar2 = new hgd(2);
            if ((i4 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            objT = uu5Var2.T();
            if (z3) {
                objT = new i4c(et5Var, (byte) 7);
                uu5Var2.t0(objT);
            } else {
                objT = new i4c(et5Var, (byte) 7);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG1 = leg.G0(o7g.v0(sr9VarW2, z, hgdVar2, (gt5) objT), 16.0f, 10.0f);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG1);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            if (cz2Var2 == null) {
                uu5Var2.i0(-1072067455);
                uu5Var2.r(false);
            } else {
                bvc.r(uu5Var2, -1072067454, 0, cz2Var2, uu5Var2);
                ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
                uu5Var2.r(false);
            }
            sr9Var2 = pr9Var;
            r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.j, uu5Var2, i4 & 14, 0, 131068);
            uu5Var2 = uu5Var;
            lt4.g(z, null, null, false, uu5Var2, ((i4 >> 3) & 14) | 48, 12);
            uu5Var2.r(true);
            cz2Var3 = cz2Var2;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            cz2Var3 = cz2Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x52(str, z, et5Var, sr9Var2, cz2Var3, i, i2);
        }
    }

    public static final void d(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        jw6 jw6VarA;
        et5Var.getClass();
        uu5Var.k0(1549190333);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            if (z) {
                jw6VarA = gq4.i;
                if (jw6VarA == null) {
                    iw6 iw6Var = new iw6("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new x6b(7.41f, 15.41f));
                    arrayList.add(new w6b(12.0f, 10.83f));
                    arrayList.add(new e7b(4.59f, 4.58f));
                    arrayList.add(new w6b(18.0f, 14.0f));
                    arrayList.add(new e7b(-6.0f, -6.0f));
                    arrayList.add(new e7b(-6.0f, 6.0f));
                    arrayList.add(t6b.c);
                    iw6.a(iw6Var, arrayList, 0, h1gVar);
                    jw6VarA = iw6Var.b();
                    gq4.i = jw6VarA;
                }
            } else {
                jw6VarA = qt.A();
            }
            rs6.a(jw6VarA, ual.d0(z ? R.string.ascending : R.string.descending, uu5Var), ayc.q(dtk.g(ttf.p(pr9.q, 24.0f), khd.a), false, null, new hgd(0), et5Var, 11), ((hc2) uu5Var.k(p6h.g)).i, uu5Var, 0, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i, (byte) 12);
        }
    }
}
