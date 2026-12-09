package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sq2 {
    public static final zk4 a = new zk4(new fd2((byte) 11), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4 A[PHI: r2
      0x00d4: PHI (r2v22 java.lang.String) = (r2v8 java.lang.String), (r2v24 java.lang.String) binds: [B:54:0x00bc, B:47:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x0242  */
    /* JADX WARN: Code duplicated, block: B:84:0x0278  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0305 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void a(final yth ythVar, float f, uu5 uu5Var, final int i, final int i2) {
        final float f2;
        int i3;
        boolean z;
        yth ythVar2;
        f0d f0dVarW;
        ut5 ut5Var;
        pq2 pq2Var;
        Object objT;
        jy1 jy1Var;
        e4a e4aVar;
        Object objT2;
        e4a e4aVar2;
        oei oeiVar;
        String str;
        String str2;
        rei reiVar;
        String str3;
        boolean z2;
        za7 za7Var;
        Object objT3;
        jw6 jw6VarB;
        Object objT4;
        String str4;
        boolean zG;
        Object objT5;
        Object objT6;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-71684752);
        int i4 = i | (uu5Var2.i(ythVar) ? 4 : 2);
        if ((i2 & 2) == 0) {
            f2 = f;
            int i5 = uu5Var2.d(f2) ? 32 : 16;
            i3 = i4 | i5;
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                uu5Var2.d0();
                if ((i & 1) == 0 && !uu5Var2.D()) {
                    uu5Var2.b0();
                    int i6 = i2 & 2;
                } else if ((i2 & 2) != 0) {
                    f2 = 18.0f;
                }
                uu5Var2.s();
                pq2Var = (pq2) uu5Var2.k(a);
                if (pq2Var == null) {
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b = 0;
                    ut5Var = new ut5(ythVar, f2, i, i2, b) { // from class: rq2
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ yth t;
                        public final /* synthetic */ float u;
                        public final /* synthetic */ byte v;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.q = b;
                            this.v = i2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = this.q;
                            woi woiVar = woi.a;
                            byte b3 = this.v;
                            float f3 = this.u;
                            yth ythVar3 = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    sq2.a(ythVar3, f3, uu5Var3, nal.K(1), b3);
                                    break;
                                default:
                                    sq2.a(ythVar3, f3, uu5Var3, nal.K(1), b3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    float f3 = f2;
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT2);
                    }
                    e4aVar2 = (e4a) objT2;
                    oeiVar = ythVar.m;
                    if (oeiVar != null || (str = oeiVar.d) == null) {
                        if (oeiVar != null || (str = oeiVar.a) == null || xcg.X0(str)) {
                            str = null;
                        }
                        if (str == null) {
                            str2 = str;
                        } else if (oeiVar != null || (reiVar = oeiVar.h) == null || (str3 = reiVar.a) == null || xcg.X0(str3)) {
                            str2 = null;
                        } else {
                            str2 = str3;
                        }
                    } else {
                        if (xcg.X0(str)) {
                            str = null;
                        }
                        if (str == null) {
                            if (oeiVar != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str2 = str;
                            } else if (oeiVar != null) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                        } else {
                            str2 = str;
                        }
                    }
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    z2 = uu5Var2.T;
                    za7Var = ci7.l0;
                    if (z2) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, wa9VarC);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    sr9 sr9VarG = b3.g(16.0f, 16.0f, 16.0f, 16.0f, pr9Var);
                    hgd hgdVar = new hgd(0);
                    objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        objT3 = new rd(e4aVar, (byte) 27);
                        uu5Var2.t0(objT3);
                    }
                    sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarG, false, null, hgdVar, (et5) objT3, 11), 6.0f, 2.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    jw6VarB = yg7.d;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Outlined.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarI = tb2.i(6.0f, 10.0f);
                        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
                        q6bVarI.c();
                        q6bVarI.j(18.0f, 10.0f);
                        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
                        q6bVarI.c();
                        q6bVarI.j(12.0f, 10.0f);
                        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
                        q6bVarI.c();
                        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        yg7.d = jw6VarB;
                    }
                    rs6.a(jw6VarB, ual.d0(R.string.comment_more, uu5Var2), ttf.p(pr9Var, f3), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.q), uu5Var2, 0, 0);
                    uu5Var2.r(true);
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = new rd(e4aVar, (byte) 28);
                        uu5Var2.t0(objT4);
                    }
                    str4 = str2;
                    ythVar2 = ythVar;
                    cz1.e(zBooleanValue, (et5) objT4, null, 0L, ul8.N(-1358889419, new tg0(pq2Var, ythVar, str4, e4aVar, e4aVar2), uu5Var2), uu5Var2, 24624);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(true);
                    if (str4 != null) {
                        uu5Var2.i0(-959822614);
                        boolean zBooleanValue2 = ((Boolean) e4aVar2.getValue()).booleanValue();
                        String strE0 = ual.e0(R.string.block_title, new Object[]{str4}, uu5Var2);
                        String strD0 = ual.d0(R.string.block_body, uu5Var2);
                        String strD1 = ual.d0(R.string.block_confirm, uu5Var2);
                        zG = uu5Var2.g(pq2Var) | uu5Var2.i(ythVar2);
                        objT5 = uu5Var2.T();
                        if (zG || objT5 == jy1Var) {
                            objT5 = new qq2(pq2Var, ythVar2, e4aVar2, (byte) 1);
                            uu5Var2.t0(objT5);
                        }
                        et5 et5Var = (et5) objT5;
                        objT6 = uu5Var2.T();
                        if (objT6 == jy1Var) {
                            objT6 = new rd(e4aVar2, (byte) 29);
                            uu5Var2.t0(objT6);
                        }
                        cz1.v(zBooleanValue2, false, strE0, strD0, et5Var, (et5) objT6, null, strD1, uu5Var, 196656, 64);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-959378446);
                        uu5Var2.r(false);
                    }
                    f2 = f3;
                }
                f0dVarW.d = ut5Var;
            }
            ythVar2 = ythVar;
            uu5Var2.b0();
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final byte b2 = 1;
                final yth ythVar3 = ythVar2;
                ut5Var = new ut5(ythVar3, f2, i, i2, b2) { // from class: rq2
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ yth t;
                    public final /* synthetic */ float u;
                    public final /* synthetic */ byte v;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b2;
                        this.v = i2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        byte b4 = this.v;
                        float f4 = this.u;
                        yth ythVar4 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                sq2.a(ythVar4, f4, uu5Var3, nal.K(1), b4);
                                break;
                            default:
                                sq2.a(ythVar4, f4, uu5Var3, nal.K(1), b4);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        f2 = f;
        i3 = i4 | i5;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            uu5Var2.d0();
            if ((i & 1) == 0) {
                if ((i2 & 2) != 0) {
                    f2 = 18.0f;
                }
            } else if ((i2 & 2) != 0) {
                f2 = 18.0f;
            }
            uu5Var2.s();
            pq2Var = (pq2) uu5Var2.k(a);
            if (pq2Var == null) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b3 = 0;
                ut5Var = new ut5(ythVar, f2, i, i2, b3) { // from class: rq2
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ yth t;
                    public final /* synthetic */ float u;
                    public final /* synthetic */ byte v;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b3;
                        this.v = i2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = this.q;
                        woi woiVar = woi.a;
                        byte b5 = this.v;
                        float f4 = this.u;
                        yth ythVar4 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b4) {
                            case 0:
                                sq2.a(ythVar4, f4, uu5Var3, nal.K(1), b5);
                                break;
                            default:
                                sq2.a(ythVar4, f4, uu5Var3, nal.K(1), b5);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                float f4 = f2;
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT2);
                }
                e4aVar2 = (e4a) objT2;
                oeiVar = ythVar.m;
                if (oeiVar != null) {
                    if (oeiVar != null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str2 = str;
                    } else if (oeiVar != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                } else {
                    if (oeiVar != null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str2 = str;
                    } else if (oeiVar != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                }
                wa9 wa9VarC3 = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                pr9 pr9Var2 = pr9.q;
                sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var2);
                u03.d.getClass();
                uu5Var2.m0();
                z2 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var5 = akd.y;
                tl8.P(e00Var5, uu5Var2, wa9VarC3);
                e00 e00Var6 = akd.x;
                tl8.P(e00Var6, uu5Var2, scbVarM3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                e00 e00Var7 = akd.z;
                tl8.P(e00Var7, uu5Var2, numValueOf2);
                tl8.K(uu5Var2);
                e00 e00Var8 = akd.w;
                tl8.P(e00Var8, uu5Var2, sr9VarF2);
                sr9 sr9VarG2 = b3.g(16.0f, 16.0f, 16.0f, 16.0f, pr9Var2);
                hgd hgdVar2 = new hgd(0);
                objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = new rd(e4aVar, (byte) 27);
                    uu5Var2.t0(objT3);
                }
                sr9 sr9VarG1 = leg.G0(ayc.q(sr9VarG2, false, null, hgdVar2, (et5) objT3, 11), 6.0f, 2.0f);
                wa9 wa9VarC4 = tn1.c(xe8.y, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarG1);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, wa9VarC4);
                tl8.P(e00Var6, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
                tl8.P(e00Var8, uu5Var2, sr9VarF3);
                jw6VarB = yg7.d;
                if (jw6VarB == null) {
                    iw6 iw6Var2 = new iw6("Outlined.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar2 = new h1g(-72057594037927936L);
                    q6b q6bVarI2 = tb2.i(6.0f, 10.0f);
                    q6bVarI2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVarI2.m(0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVarI2.m(2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarI2.m(-0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVarI2.c();
                    q6bVarI2.j(18.0f, 10.0f);
                    q6bVarI2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVarI2.m(0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVarI2.m(2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarI2.m(-0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVarI2.c();
                    q6bVarI2.j(12.0f, 10.0f);
                    q6bVarI2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVarI2.m(0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVarI2.m(2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarI2.m(-0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVarI2.c();
                    iw6.a(iw6Var2, q6bVarI2.a, 0, h1gVar2);
                    jw6VarB = iw6Var2.b();
                    yg7.d = jw6VarB;
                }
                rs6.a(jw6VarB, ual.d0(R.string.comment_more, uu5Var2), ttf.p(pr9Var2, f4), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.q), uu5Var2, 0, 0);
                uu5Var2.r(true);
                boolean zBooleanValue3 = ((Boolean) e4aVar.getValue()).booleanValue();
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = new rd(e4aVar, (byte) 28);
                    uu5Var2.t0(objT4);
                }
                str4 = str2;
                ythVar2 = ythVar;
                cz1.e(zBooleanValue3, (et5) objT4, null, 0L, ul8.N(-1358889419, new tg0(pq2Var, ythVar, str4, e4aVar, e4aVar2), uu5Var2), uu5Var2, 24624);
                uu5Var2 = uu5Var2;
                uu5Var2.r(true);
                if (str4 != null) {
                    uu5Var2.i0(-959822614);
                    boolean zBooleanValue4 = ((Boolean) e4aVar2.getValue()).booleanValue();
                    String strE1 = ual.e0(R.string.block_title, new Object[]{str4}, uu5Var2);
                    String strD2 = ual.d0(R.string.block_body, uu5Var2);
                    String strD3 = ual.d0(R.string.block_confirm, uu5Var2);
                    zG = uu5Var2.g(pq2Var) | uu5Var2.i(ythVar2);
                    objT5 = uu5Var2.T();
                    if (zG) {
                        objT5 = new qq2(pq2Var, ythVar2, e4aVar2, (byte) 1);
                        uu5Var2.t0(objT5);
                    } else {
                        objT5 = new qq2(pq2Var, ythVar2, e4aVar2, (byte) 1);
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var2 = (et5) objT5;
                    objT6 = uu5Var2.T();
                    if (objT6 == jy1Var) {
                        objT6 = new rd(e4aVar2, (byte) 29);
                        uu5Var2.t0(objT6);
                    }
                    cz1.v(zBooleanValue4, false, strE1, strD2, et5Var2, (et5) objT6, null, strD3, uu5Var, 196656, 64);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-959378446);
                    uu5Var2.r(false);
                }
                f2 = f4;
            }
            f0dVarW.d = ut5Var;
        }
        ythVar2 = ythVar;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            final yth ythVar4 = ythVar2;
            ut5Var = new ut5(ythVar4, f2, i, i2, b4) { // from class: rq2
                public final /* synthetic */ byte q;
                public final /* synthetic */ yth t;
                public final /* synthetic */ float u;
                public final /* synthetic */ byte v;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = b4;
                    this.v = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = this.q;
                    woi woiVar = woi.a;
                    byte b6 = this.v;
                    float f5 = this.u;
                    yth ythVar5 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b5) {
                        case 0:
                            sq2.a(ythVar5, f5, uu5Var3, nal.K(1), b6);
                            break;
                        default:
                            sq2.a(ythVar5, f5, uu5Var3, nal.K(1), b6);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(int i, et5 et5Var, et5 et5Var2, uu5 uu5Var, sr9 sr9Var) {
        int i2;
        za7 za7Var;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(-2105953591);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) uu5Var2.k(st.b);
            sr9 sr9VarG0 = leg.G0(bf3.c0(ttf.d(sr9Var, 1.0f), bf3.a0(uu5Var2), true), 24.0f, 16.0f);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            jw6 jw6VarB = q6e.a;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(12.0f, 2.0f);
                q6bVar.h(4.0f, 5.0f);
                q6bVar.o(6.09f);
                q6bVar.e(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
                q6bVar.e(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
                q6bVar.n(5.0f);
                q6bVar.h(12.0f, 2.0f);
                q6bVar.c();
                q6bVar.j(18.0f, 11.09f);
                q6bVar.e(0.0f, 4.0f, -2.55f, 7.7f, -6.0f, 8.83f);
                q6bVar.e(-3.45f, -1.13f, -6.0f, -4.82f, -6.0f, -8.83f);
                q6bVar.o(-4.7f);
                q6bVar.i(6.0f, -2.25f);
                q6bVar.i(6.0f, 2.25f);
                q6bVar.n(11.09f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                q6e.a = jw6VarB;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 32.0f);
            zk4 zk4Var = sl8.a;
            int i3 = i2;
            rs6.a(jw6VarB, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.a, uu5Var, 48, 0);
            ayc.k(uu5Var, ttf.p(pr9Var, 12.0f));
            Object[] objArr = 3;
            r4h.b(ual.d0(R.string.terms_title, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.g, uu5Var, 1572864, 0, 129982);
            ayc.k(uu5Var, ttf.p(pr9Var, 8.0f));
            float f = 8.0f;
            r4h.b(ual.d0(R.string.terms_body, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 130042);
            uu5 uu5Var3 = uu5Var;
            ayc.k(uu5Var3, ttf.p(pr9Var, 12.0f));
            boolean z2 = true;
            int i4 = 6;
            bo2 bo2VarA2 = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var3, 6);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                za7Var = za7Var2;
                uu5Var3.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA2);
            tl8.P(e00Var3, uu5Var3, scbVarM2);
            e00 e00Var5 = e00Var2;
            tb2.x(iHashCode2, uu5Var3, e00Var5, uu5Var3);
            e00 e00Var6 = e00Var;
            tl8.P(e00Var6, uu5Var3, sr9VarF1);
            uu5Var3.i0(1508642207);
            Iterator it = bn1.O(Integer.valueOf(R.string.terms_rule_1), Integer.valueOf(R.string.terms_rule_2)).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                xhd xhdVarA = uhd.a(new ee0(f, z2, new ds()), xe8.D, uu5Var3, i4);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var);
                u03.d.getClass();
                uu5Var3.m0();
                Object[] objArr2 = objArr;
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var4, uu5Var3, xhdVarA);
                tl8.P(e00Var3, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var5, uu5Var3);
                tl8.P(e00Var6, uu5Var3, sr9VarF2);
                zk4 zk4Var2 = sl8.a;
                boolean z3 = z2;
                r4h.b("•", null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.k, uu5Var, 6, 0, 131070);
                r4h.b(ual.d0(iIntValue, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.k, uu5Var, 0, 0, 131070);
                uu5Var3 = uu5Var;
                uu5Var3.r(z3);
                z2 = z3;
                objArr = objArr2;
                e00Var5 = e00Var5;
                e00Var6 = e00Var6;
                e00Var3 = e00Var3;
                i4 = i4;
                za7Var = za7Var;
                f = 8.0f;
            }
            boolean z4 = z2;
            uu5Var3.r(false);
            uu5Var3.r(z4);
            ayc.k(uu5Var3, ttf.p(pr9Var, 20.0f));
            sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
            z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            s1b s1bVar = qr1.a;
            zk4 zk4Var3 = sl8.a;
            rpe.j(et5Var, sr9VarJ, false, z3gVar, qr1.b(((pl8) uu5Var3.k(zk4Var3)).a.a, ((pl8) uu5Var3.k(zk4Var3)).a.b, 0L, 0L, uu5Var, 12), null, null, null, null, pyk.r, uu5Var, (i3 & 14) | 805306368, 484);
            uu5Var2 = uu5Var;
            rpe.y(et5Var2, ttf.f(pr9Var, 1.0f), false, null, null, null, pyk.s, uu5Var2, ((i3 >> 3) & 14) | 805306416, 508);
            boolean zI = uu5Var2.i(context);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new zf2(context, z4 ? (byte) 1 : (byte) 0);
                uu5Var2.t0(objT);
            }
            rpe.y((et5) objT, null, false, null, null, null, pyk.t, uu5Var2, 805306368, 510);
            uu5Var2.r(z4);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) et5Var, (Object) et5Var2, (Object) sr9Var, i, (byte) 6);
        }
    }
}
