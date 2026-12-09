package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zj0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;

    public /* synthetic */ zj0(long j, byte b) {
        this.q = b;
        this.t = j;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                g63 g63Var = (g63) obj3;
                ab9Var.getClass();
                sa9Var.getClass();
                lib libVarI = sa9Var.I(g63.a(g63Var.a, 0, 0, 0, 0, 10));
                return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new ek0(this.t, (Object) libVarI, (Object) g63Var, (byte) 0));
            case 1:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    String strD0 = ual.d0(R.string.backend_tile_state_syncing, uu5Var);
                    sr9 sr9VarP = ttf.p(leg.J0(pr9.q, 0.0f, 0.0f, 6.0f, 0.0f, 11), 16.0f);
                    boolean zG = uu5Var.g(strD0);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new u6(strD0, (byte) 11);
                        uu5Var.t0(objT);
                    }
                    r4c.a(a8e.b(sr9VarP, false, (gt5) objT), this.t, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 56);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.cancel, uu5Var2), null, this.t, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var2, 0, 0, 131066);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.h(zBooleanValue) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    pr9 pr9Var = pr9.q;
                    long j = this.t;
                    if (zBooleanValue) {
                        uu5Var3.i0(395340085);
                        r4c.a(ttf.p(pr9Var, 12.0f), j, 1.5f, 0L, 0, 0.0f, uu5Var3, 390, 56);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(395582071);
                        rs6.a(ul8.A(), null, ttf.p(pr9Var, 14.0f), j, uu5Var3, 432, 0);
                        uu5Var3.r(false);
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 4:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.show_progress_finish, uu5Var4), null, this.t, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var4, 1572864, 0, 262074);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((xn1) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    jw6 jw6VarB = lt4.e;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Rounded.FilterList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(11.0f, 18.0f);
                        q6bVar.g(2.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        q6bVar.m(-0.45f, -1.0f, -1.0f, -1.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.m(0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.c();
                        q6bVar.j(3.0f, 7.0f);
                        q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.g(16.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        q6bVar.m(-0.45f, -1.0f, -1.0f, -1.0f);
                        q6bVar.h(4.0f, 6.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.c();
                        q6bVar.j(7.0f, 13.0f);
                        q6bVar.g(10.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        q6bVar.m(-0.45f, -1.0f, -1.0f, -1.0f);
                        q6bVar.h(7.0f, 11.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.m(0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.c();
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        lt4.e = jw6VarB;
                    }
                    rs6.a(jw6VarB, ual.d0(R.string.list_filter_type, uu5Var5), null, this.t, uu5Var5, 0, 4);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
        }
    }
}
