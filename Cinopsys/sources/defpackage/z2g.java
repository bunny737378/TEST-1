package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z2g {
    public static final List a;

    static {
        float f;
        Integer numValueOf = Integer.valueOf(R.array.settings_keywords_spoilers);
        Integer numValueOf2 = Integer.valueOf(R.string.settings_spoilers_section_hide);
        jw6 jw6VarB = a7e.f;
        if (jw6VarB == null) {
            iw6 iw6Var = new iw6("Outlined.Subtitles", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar = new h1g(-72057594037927936L);
            q6b q6bVarE = cg5.e(20.0f, 4.0f, 4.0f, 4.0f);
            q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            q6bVarE.o(12.0f);
            q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            q6bVarE.g(16.0f);
            q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            q6bVarE.h(22.0f, 6.0f);
            q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            lra.y(q6bVarE, 20.0f, 18.0f, 4.0f, 18.0f);
            tb2.C(q6bVarE, 4.0f, 6.0f, 16.0f, 12.0f);
            cg5.B(q6bVarE, 6.0f, 10.0f, 2.0f, 2.0f);
            tb2.y(q6bVarE, 6.0f, 12.0f, 6.0f, 14.0f);
            q6bVarE.g(8.0f);
            q6bVarE.o(2.0f);
            q6bVarE.h(6.0f, 16.0f);
            q6bVarE.c();
            cg5.B(q6bVarE, 16.0f, 14.0f, 2.0f, 2.0f);
            q6bVarE.g(-2.0f);
            q6bVarE.c();
            q6bVarE.j(10.0f, 10.0f);
            q6bVarE.g(8.0f);
            q6bVarE.o(2.0f);
            q6bVarE.g(-8.0f);
            q6bVarE.c();
            iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
            jw6VarB = iw6Var.b();
            a7e.f = jw6VarB;
        }
        k0g k0gVar = new k0g((byte) 6);
        lnd lndVar = new lnd((byte) 24);
        jw6 jw6Var = jw6VarB;
        gce gceVar = gce.A0;
        tge tgeVar = tge.z;
        ece eceVarV = q6e.V(gceVar, tgeVar, R.string.settings_spoilers_hide_titles_title, R.string.settings_spoilers_hide_titles_subtitle, jw6Var, numValueOf, null, k0gVar, lndVar, 192);
        ece eceVarV2 = q6e.V(gce.B0, tgeVar, R.string.settings_spoilers_hide_overviews_title, R.string.settings_spoilers_hide_overviews_subtitle, sqh.t(), numValueOf, null, new k0g((byte) 7), new lnd((byte) 25), 192);
        jw6 jw6VarB2 = dq4.h;
        if (jw6VarB2 != null) {
            f = 4.0f;
        } else {
            iw6 iw6Var2 = new iw6("Outlined.HideImage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar2 = new h1g(-72057594037927936L);
            q6b q6bVar = new q6b();
            q6bVar.j(19.0f, 5.0f);
            q6bVar.o(11.17f);
            q6bVar.i(2.0f, 2.0f);
            q6bVar.n(5.0f);
            q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            q6bVar.f(5.83f);
            q6bVar.i(2.0f, 2.0f);
            q6bVar.f(19.0f);
            q6bVar.c();
            iw6.a(iw6Var2, q6bVar.a, 0, h1gVar2);
            h1g h1gVar3 = new h1g(-72057594037927936L);
            q6b q6bVarE2 = cg5.e(2.81f, 2.81f, 1.39f, 4.22f);
            q6bVarE2.h(3.0f, 5.83f);
            q6bVarE2.n(19.0f);
            q6bVarE2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            q6bVarE2.g(13.17f);
            q6bVarE2.i(1.61f, 1.61f);
            bvc.t(q6bVarE2, 1.41f, -1.41f, 2.81f, 2.81f);
            q6bVarE2.j(5.0f, 19.0f);
            q6bVarE2.n(7.83f);
            q6bVarE2.i(7.07f, 7.07f);
            q6bVarE2.h(11.25f, 16.0f);
            q6bVarE2.h(9.0f, 13.0f);
            f = 4.0f;
            q6bVarE2.i(-3.0f, 4.0f);
            q6bVarE2.g(8.17f);
            q6bVarE2.i(2.0f, 2.0f);
            q6bVarE2.f(5.0f);
            q6bVarE2.c();
            iw6.a(iw6Var2, q6bVarE2.a, 0, h1gVar3);
            jw6VarB2 = iw6Var2.b();
            dq4.h = jw6VarB2;
        }
        jw6 jw6Var2 = jw6VarB2;
        fce fceVar = new fce(numValueOf2, null, bn1.O(eceVarV, eceVarV2, q6e.V(gce.C0, tgeVar, R.string.settings_spoilers_hide_stills_title, R.string.settings_spoilers_hide_stills_subtitle, jw6Var2, numValueOf, null, new k0g((byte) 8), new lnd((byte) 26), 192), q6e.V(gce.D0, tgeVar, R.string.settings_spoilers_hide_ratings_title, R.string.settings_spoilers_hide_ratings_subtitle, h6e.j0(), numValueOf, null, new k0g((byte) 9), new lnd((byte) 27), 192)));
        Integer numValueOf3 = Integer.valueOf(R.string.settings_spoilers_section_behaviour);
        jw6 jw6VarB3 = h7e.b;
        if (jw6VarB3 == null) {
            iw6 iw6Var3 = new iw6("Outlined.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar4 = new h1g(-72057594037927936L);
            q6b q6bVarJ = b3.j(18.19f, 12.44f, -3.24f, -1.62f);
            q6bVarJ.e(1.29f, -1.0f, 2.12f, -2.56f, 2.12f, -4.32f);
            q6bVarJ.e(0.0f, -3.03f, -2.47f, -5.5f, -5.5f, -5.5f);
            q6bVarJ.m(-5.5f, 2.47f, -5.5f, 5.5f);
            q6bVarJ.e(0.0f, 2.13f, 1.22f, 3.98f, 3.0f, 4.89f);
            q6bVarJ.o(3.26f);
            q6bVarJ.e(-2.15f, -0.46f, -2.02f, -0.44f, -2.26f, -0.44f);
            q6bVarJ.e(-0.53f, 0.0f, -1.03f, 0.21f, -1.41f, 0.59f);
            q6bVarJ.h(f, 16.22f);
            q6bVarJ.i(5.09f, 5.09f);
            q6bVarJ.d(9.52f, 21.75f, 10.12f, 22.0f, 10.74f, 22.0f);
            q6bVarJ.g(6.3f);
            q6bVarJ.e(0.98f, 0.0f, 1.81f, -0.7f, 1.97f, -1.67f);
            q6bVarJ.i(0.8f, -4.71f);
            q6bVarJ.d(20.03f, 14.32f, 19.38f, 13.04f, 18.19f, 12.44f);
            lra.y(q6bVarJ, 17.84f, 15.29f, 17.04f, 20.0f);
            q6bVarJ.g(-6.3f);
            q6bVarJ.e(-0.09f, 0.0f, -0.17f, -0.04f, -0.24f, -0.1f);
            q6bVarJ.i(-3.68f, -3.68f);
            q6bVarJ.i(4.25f, 0.89f);
            q6bVarJ.n(6.5f);
            q6bVarJ.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
            q6bVarJ.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
            q6bVarJ.o(6.0f);
            q6bVarJ.g(1.76f);
            q6bVarJ.i(3.46f, 1.73f);
            q6bVarJ.d(17.69f, 14.43f, 17.91f, 14.86f, 17.84f, 15.29f);
            q6bVarJ.c();
            q6bVarJ.j(8.07f, 6.5f);
            q6bVarJ.e(0.0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f);
            q6bVarJ.m(3.5f, 1.57f, 3.5f, 3.5f);
            q6bVarJ.e(0.0f, 0.95f, -0.38f, 1.81f, -1.0f, 2.44f);
            q6bVarJ.n(6.5f);
            q6bVarJ.e(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
            q6bVarJ.e(-1.38f, 0.0f, -2.5f, 1.12f, -2.5f, 2.5f);
            q6bVarJ.o(2.44f);
            q6bVarJ.d(8.45f, 8.31f, 8.07f, 7.45f, 8.07f, 6.5f);
            q6bVarJ.c();
            iw6.a(iw6Var3, q6bVarJ.a, 0, h1gVar4);
            jw6VarB3 = iw6Var3.b();
            h7e.b = jw6VarB3;
        }
        jw6 jw6Var3 = jw6VarB3;
        a = bn1.O(fceVar, new fce(numValueOf3, null, bn1.N(q6e.V(gce.E0, tgeVar, R.string.settings_spoilers_tap_to_reveal_title, R.string.settings_spoilers_tap_to_reveal_subtitle, jw6Var3, numValueOf, null, new k0g((byte) 10), new lnd((byte) 28), 192))));
    }
}
