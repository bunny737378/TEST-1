package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iu implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ iu(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jw6 jw6VarI;
        int i;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new mh((byte) 14);
                        uu5Var.t0(objT);
                    }
                    h8e.i(a8e.b(pr9Var, false, (gt5) objT), (ut5) e4aVar.getValue(), uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str = (String) e4aVar.getValue();
                    boolean zG = uu5Var2.g(e4aVar);
                    Object objT2 = uu5Var2.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new vj3(e4aVar, (byte) 7);
                        uu5Var2.t0(objT2);
                    }
                    in4.i(str, (gt5) objT2, ual.d0(R.string.edit_profile_bio_placeholder, uu5Var2), null, false, 3, 0, false, null, null, uu5Var2, 221184, 968);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Object objT3 = uu5Var3.T();
                    if (objT3 == jy1Var) {
                        objT3 = new ss5(e4aVar, (byte) 13);
                        uu5Var3.t0(objT3);
                    }
                    rpe.y((et5) objT3, null, false, null, null, null, wpa.w, uu5Var3, 805306374, 510);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Object objT4 = uu5Var4.T();
                    if (objT4 == jy1Var) {
                        objT4 = new md9((byte) 15);
                        uu5Var4.t0(objT4);
                    }
                    sr9 sr9VarB = a8e.b(pr9Var, false, (gt5) objT4);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarB);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, wa9VarC);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    ((ut5) e4aVar.getValue()).p(uu5Var4, 0);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                ((Integer) obj).getClass();
                k24 k24Var = (k24) obj2;
                k24Var.getClass();
                return ((s6d) e4aVar.getValue()).a + "_" + k24Var.q;
            case 5:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                    return woiVar;
                }
                int iOrdinal = ((r0e) e4aVar.getValue()).ordinal();
                if (iOrdinal == 0) {
                    jw6VarI = nsh.i();
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            jw6VarI = qqh.e;
                            if (jw6VarI == null) {
                                iw6 iw6Var = new iw6("Filled.ViewStream", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                h1g h1gVar = new h1g(-72057594037927936L);
                                q6b q6bVar = new q6b();
                                q6bVar.j(3.0f, 17.0f);
                                q6bVar.o(-2.0f);
                                q6bVar.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
                                q6bVar.g(14.0f);
                                q6bVar.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
                                q6bVar.o(2.0f);
                                q6bVar.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
                                q6bVar.f(5.0f);
                                q6bVar.d(3.9f, 19.0f, 3.0f, 18.1f, 3.0f, 17.0f);
                                q6bVar.c();
                                q6bVar.j(3.0f, 7.0f);
                                q6bVar.o(2.0f);
                                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                q6bVar.g(14.0f);
                                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                q6bVar.n(7.0f);
                                q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                q6bVar.f(5.0f);
                                q6bVar.d(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
                                q6bVar.c();
                                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                                jw6VarI = iw6Var.b();
                                qqh.e = jw6VarI;
                            }
                        } else {
                            qp3.c();
                        }
                        return null;
                    }
                    jw6VarI = c2i.b;
                    if (jw6VarI == null) {
                        iw6 iw6Var2 = new iw6("Filled.ViewAgenda", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVar2 = new q6b();
                        q6bVar2.j(19.0f, 13.0f);
                        q6bVar2.f(5.0f);
                        q6bVar2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q6bVar2.o(4.0f);
                        q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVar2.g(14.0f);
                        q6bVar2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVar2.o(-4.0f);
                        q6bVar2.d(21.0f, 13.9f, 20.1f, 13.0f, 19.0f, 13.0f);
                        q6bVar2.c();
                        iw6.a(iw6Var2, q6bVar2.a, 0, h1gVar2);
                        h1g h1gVar3 = new h1g(-72057594037927936L);
                        q6b q6bVar3 = new q6b();
                        q6bVar3.j(19.0f, 3.0f);
                        q6bVar3.f(5.0f);
                        q6bVar3.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                        q6bVar3.o(4.0f);
                        q6bVar3.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVar3.g(14.0f);
                        q6bVar3.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVar3.n(5.0f);
                        q6bVar3.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
                        q6bVar3.c();
                        iw6.a(iw6Var2, q6bVar3.a, 0, h1gVar3);
                        jw6VarI = iw6Var2.b();
                        c2i.b = jw6VarI;
                    }
                }
                jw6 jw6Var = jw6VarI;
                int iOrdinal2 = ((r0e) e4aVar.getValue()).ordinal();
                if (iOrdinal2 == 0) {
                    i = R.string.list_view;
                } else if (iOrdinal2 == 1) {
                    i = R.string.detailed_view;
                } else {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.detailed_plain_view;
                }
                rs6.a(jw6Var, ual.d0(i, uu5Var5), ttf.p(pr9Var, 18.0f), wl2.c(0.6f, ((pl8) uu5Var5.k(sl8.a)).a.q), uu5Var5, 384, 0);
                return woiVar;
            case 6:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Object objT5 = uu5Var6.T();
                    if (objT5 == jy1Var) {
                        objT5 = new t7g(e4aVar, (byte) 17);
                        uu5Var6.t0(objT5);
                    }
                    rpe.y((et5) objT5, null, false, null, null, null, lyb.P, uu5Var6, 805306374, 510);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    Object objT6 = uu5Var7.T();
                    if (objT6 == jy1Var) {
                        objT6 = new t7g(e4aVar, (byte) 13);
                        uu5Var7.t0(objT6);
                    }
                    rpe.y((et5) objT6, null, false, null, null, null, lyb.R, uu5Var7, 805306374, 510);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
        }
    }
}
