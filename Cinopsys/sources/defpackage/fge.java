package defpackage;

import com.cinopsys.movieshows.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class fge {
    public static final fge A;
    public static final fge B;
    public static final fge C;
    public static final /* synthetic */ fge[] D;
    public static final /* synthetic */ ws4 E;
    public static final okb x;
    public static final fge y;
    public static final fge z;
    public final tge q;
    public final gce t;
    public final int u;
    public final jw6 v;
    public final vaa w;

    static {
        fge fgeVar = new fge("APPEARANCE", 0, tge.u, gce.v0, R.string.settings_section_appearance, gk7.z(), vaa.q);
        y = fgeVar;
        fge fgeVar2 = new fge("CUSTOMIZATION", 1, tge.v, gce.w0, R.string.settings_advanced_section_customization, ual.K(), null);
        z = fgeVar2;
        fge fgeVar3 = new fge("LANGUAGE_REGION", 2, tge.w, gce.x0, R.string.settings_section_language_region, as4.N(), null);
        A = fgeVar3;
        fge fgeVar4 = new fge("TRACKING", 3, tge.x, gce.y0, R.string.settings_section_tracking_content, jz1.B(), null);
        B = fgeVar4;
        jw6 jw6VarB = as4.a;
        if (jw6VarB == null) {
            iw6 iw6Var = new iw6("Outlined.Extension", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar = new h1g(-72057594037927936L);
            q6b q6bVarI = tb2.i(10.5f, 4.5f);
            q6bVarI.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
            q6bVarI.o(2.0f);
            q6bVarI.g(6.0f);
            q6bVarI.o(6.0f);
            q6bVarI.g(2.0f);
            q6bVarI.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
            q6bVarI.m(-0.22f, 0.5f, -0.5f, 0.5f);
            q6bVarI.g(-2.0f);
            q6bVarI.o(6.0f);
            q6bVarI.g(-2.12f);
            q6bVarI.e(-0.68f, -1.75f, -2.39f, -3.0f, -4.38f, -3.0f);
            q6bVarI.m(-3.7f, 1.25f, -4.38f, 3.0f);
            q6bVarI.f(4.0f);
            q6bVarI.o(-2.12f);
            q6bVarI.e(1.75f, -0.68f, 3.0f, -2.39f, 3.0f, -4.38f);
            q6bVarI.e(0.0f, -1.99f, -1.24f, -3.7f, -2.99f, -4.38f);
            q6bVarI.h(4.0f, 7.0f);
            q6bVarI.g(6.0f);
            q6bVarI.n(5.0f);
            q6bVarI.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
            q6bVarI.k(0.0f, -2.0f);
            q6bVarI.d(9.12f, 2.5f, 8.0f, 3.62f, 8.0f, 5.0f);
            q6bVarI.f(4.0f);
            q6bVarI.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
            q6bVarI.o(3.8f);
            q6bVarI.g(0.29f);
            q6bVarI.e(1.49f, 0.0f, 2.7f, 1.21f, 2.7f, 2.7f);
            q6bVarI.m(-1.21f, 2.7f, -2.7f, 2.7f);
            q6bVarI.f(2.0f);
            q6bVarI.n(20.0f);
            q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            q6bVarI.g(3.8f);
            q6bVarI.o(-0.3f);
            q6bVarI.e(0.0f, -1.49f, 1.21f, -2.7f, 2.7f, -2.7f);
            q6bVarI.m(2.7f, 1.21f, 2.7f, 2.7f);
            q6bVarI.o(0.3f);
            q6bVarI.f(17.0f);
            q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            q6bVarI.o(-4.0f);
            q6bVarI.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
            q6bVarI.l(20.38f, 11.0f, 19.0f, 11.0f);
            q6bVarI.n(7.0f);
            q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            q6bVarI.g(-4.0f);
            q6bVarI.e(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
            q6bVarI.c();
            iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
            jw6VarB = iw6Var.b();
            as4.a = jw6VarB;
        }
        fge fgeVar5 = new fge("INTEGRATIONS", 4, tge.y, gce.z0, R.string.settings_section_integrations, jw6VarB, null);
        C = fgeVar5;
        fge[] fgeVarArr = {fgeVar, fgeVar2, fgeVar3, fgeVar4, fgeVar5};
        D = fgeVarArr;
        E = new ws4(fgeVarArr);
        x = new okb((byte) 12);
    }

    public fge(String str, int i, tge tgeVar, gce gceVar, int i2, jw6 jw6Var, vaa vaaVar) {
        super(str, i);
        this.q = tgeVar;
        this.t = gceVar;
        this.u = i2;
        this.v = jw6Var;
        this.w = vaaVar;
    }

    public static ws4 a() {
        return E;
    }

    public static fge valueOf(String str) {
        return (fge) Enum.valueOf(fge.class, str);
    }

    public static fge[] values() {
        return (fge[]) D.clone();
    }
}
