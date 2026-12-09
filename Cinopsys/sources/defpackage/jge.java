package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jge implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ gce t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ et5 y;

    public /* synthetic */ jge(gce gceVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5) {
        this.t = gceVar;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = et5Var3;
        this.x = et5Var4;
        this.y = et5Var5;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9.q, 1.0f), 0.0f, 8.0f, 1);
                    xhd xhdVarA = uhd.a(jn4.f, xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
                    h3b h3bVarO = ck7.O(R.drawable.ic_discord, 0, uu5Var);
                    String strD0 = ual.d0(R.string.cd_discord, uu5Var);
                    gce gceVar = gce.q0;
                    gce gceVar2 = this.t;
                    h6e.e(gceVar, h3bVarO, strD0, gceVar2, this.u, 38.0f, null, uu5Var, 196678, 64);
                    h6e.e(gce.r0, ck7.O(R.drawable.ic_reddit, 0, uu5Var), ual.d0(R.string.settings_reddit, uu5Var), gceVar2, this.v, 0.0f, null, uu5Var, 70, 96);
                    h6e.e(gce.s0, ck7.O(R.drawable.ic_kofi, 0, uu5Var), ual.d0(R.string.settings_support_kofi, uu5Var), gceVar2, this.w, 40.0f, null, uu5Var, 196678, 64);
                    jw6 jw6VarB = sy1.j;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Filled.Email", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarE = cg5.e(20.0f, 4.0f, 4.0f, 4.0f);
                        q6bVarE.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        q6bVarE.h(2.0f, 18.0f);
                        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVarE.g(16.0f);
                        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVarE.h(22.0f, 6.0f);
                        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        q6bVarE.c();
                        q6bVarE.j(20.0f, 8.0f);
                        q6bVarE.i(-8.0f, 5.0f);
                        q6bVarE.i(-8.0f, -5.0f);
                        q6bVarE.h(4.0f, 6.0f);
                        q6bVarE.i(8.0f, 5.0f);
                        q6bVarE.i(8.0f, -5.0f);
                        q6bVarE.o(2.0f);
                        q6bVarE.c();
                        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        sy1.j = jw6VarB;
                    }
                    h6e.e(gce.t0, i53.M(jw6VarB, uu5Var), ual.d0(R.string.settings_send_feedback, uu5Var), gceVar2, this.x, 0.0f, new yi1(5, ((pl8) uu5Var.k(sl8.a)).a.q), uu5Var, 70, 32);
                    h6e.e(gce.p0, ck7.O(R.drawable.ic_google_play, 0, uu5Var), ual.d0(R.string.settings_rate_us, uu5Var), gceVar2, this.y, 0.0f, null, uu5Var, 70, 96);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                h6e.y(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ jge(gce gceVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, int i) {
        this.t = gceVar;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = et5Var3;
        this.x = et5Var4;
        this.y = et5Var5;
    }
}
