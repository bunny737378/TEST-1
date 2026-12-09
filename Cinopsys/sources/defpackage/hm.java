package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hm implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ hm(float f, eh7 eh7Var, cz2 cz2Var) {
        this.q = (byte) 0;
        this.t = f;
        this.u = eh7Var;
        this.v = cz2Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ef A[PHI: r2
      0x01ef: PHI (r2v11 float) = (r2v0 float), (r2v14 float), (r2v15 float), (r2v16 float) binds: [B:57:0x01dd, B:61:0x01ec, B:60:0x01e8, B:59:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        h3b h3bVarO;
        mz1 mz1Var;
        String str;
        byte b = this.q;
        float f = 1.0f;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        byte b2 = 1;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        float f2 = this.t;
        switch (b) {
            case 0:
                eh7 eh7Var = (eh7) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(f2, true, new ds()), null, 0, 0, ul8.N(879927511, new nb(eh7Var, cz2Var, b2), uu5Var), uu5Var, 1572864, 57);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                k2g.a((ha0) obj4, f2, (sr9) obj3, (uu5) obj, nal.K(49));
                return woiVar;
            case 2:
                nke nkeVar = (nke) obj4;
                t5h t5hVar = (t5h) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                switch (nkeVar.a) {
                    case t:
                        i = R.drawable.ic_imdb;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case u:
                        i = R.drawable.ic_rotten_tomatoes;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case v:
                        i = R.drawable.ic_metacritic_m;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case w:
                        i = R.drawable.ic_letterboxd;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case x:
                        i = R.drawable.ic_mal;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case y:
                        i = R.drawable.ic_simkl_icon;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case null:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 1:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case 6:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    case z:
                        i = R.drawable.ic_tmdb;
                        h3bVarO = ck7.O(i, 0, uu5Var2);
                        mz1Var = nkeVar.a;
                        str = mz1Var.q;
                        switch (mz1Var) {
                            case t:
                                f = 1.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case u:
                                f = 0.98f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case v:
                            case w:
                            case x:
                            case y:
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            case z:
                                f = 0.92f;
                                dq4.d(h3bVarO, str, ttf.q(pr9Var, (f * f2) + 0.0f, f2), null, null, 0.0f, null, uu5Var2, 8, 120);
                                leg.I(nkeVar.b, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                uu5Var2.r(true);
                                return woiVar;
                            default:
                                qp3.c();
                                return null;
                        }
                    default:
                        qp3.c();
                        return null;
                }
            case 3:
                ((Integer) obj2).getClass();
                q7b.d((t3c) obj4, f2, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 4:
                d0e d0eVar = (d0e) obj4;
                String str2 = (String) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String str3 = d0eVar.c;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if (str2 == null) {
                        uu5Var3.i0(-2043237109);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-2043237108);
                        hv6 hv6Var = new hv6((Context) uu5Var3.k(st.b));
                        hv6Var.c = str2;
                        qgl.a(hv6Var.a(), null, h8e.k(ttf.d(pr9Var, 1.0f), f2), s73.a, uu5Var3, 1572912, 1976);
                        uu5Var3.r(false);
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 5:
                ((Integer) obj2).getClass();
                z6e.a((et5) obj4, f2, (sr9) obj3, (uu5) obj, nal.K(49));
                return woiVar;
            default:
                s1b s1bVar = (s1b) obj4;
                cz2 cz2Var2 = (cz2) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    sr9 sr9VarE0 = leg.E0(ttf.b(pr9Var, 0.0f, f2, 1), s1bVar);
                    xhd xhdVarA2 = uhd.a(jn4.e, xe8.E, uu5Var4, 54);
                    int iHashCode2 = Long.hashCode(uu5Var4.U);
                    scb scbVarM2 = uu5Var4.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarE0);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, xhdVarA2);
                    tl8.P(akd.x, uu5Var4, scbVarM2);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF1);
                    uu5Var4.i0(1884008924);
                    uu5Var4.r(false);
                    cz2Var2.g(aid.a, uu5Var4, 6);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ hm(float f, s1b s1bVar, float f2, float f3, cz2 cz2Var) {
        this.q = (byte) 6;
        this.t = f;
        this.u = s1bVar;
        this.v = cz2Var;
    }

    public /* synthetic */ hm(d0e d0eVar, String str, float f) {
        this.q = (byte) 4;
        this.u = d0eVar;
        this.v = str;
        this.t = f;
    }

    public /* synthetic */ hm(nke nkeVar, float f, t5h t5hVar) {
        this.q = (byte) 2;
        this.u = nkeVar;
        this.t = f;
        this.v = t5hVar;
    }

    public /* synthetic */ hm(Object obj, float f, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = f;
        this.v = obj2;
    }
}
