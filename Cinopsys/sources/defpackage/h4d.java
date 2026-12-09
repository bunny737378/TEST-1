package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h4d {
    public final oe5 a;
    public final ia5 b;
    public final hb7 c;

    public h4d(oe5 oe5Var, ia5 ia5Var) {
        oe5Var.getClass();
        ia5Var.getClass();
        this.a = oe5Var;
        this.b = ia5Var;
        this.c = dtk.b(new u3d((byte) 0));
    }

    public final long a() {
        long jF = this.a.f("availability_refresh_ttl_days");
        if (jF > 0) {
            return jF * 86400000;
        }
        return 432000000L;
    }

    public final long b() {
        long jF = this.a.f("metadata_refresh_ended_ttl_days");
        if (jF > 0) {
            return jF * 86400000;
        }
        return 4320000000L;
    }

    public final long c() {
        long jF = this.a.f("metadata_refresh_ttl_days");
        if (jF > 0) {
            return jF * 86400000;
        }
        return 432000000L;
    }

    public final epa d() {
        String strG = this.a.g("onboarding_poster_urls");
        hb7 hb7Var = fpa.a;
        if (xcg.X0(strG)) {
            return new epa();
        }
        try {
            hb7 hb7Var2 = fpa.a;
            hb7Var2.getClass();
            return (epa) hb7Var2.b(epa.Companion.serializer(), strG);
        } catch (Exception e) {
            vc7 vc7Var = ef8.b;
            leg.g0("OnboardingConfig", "Failed to parse onboarding config: ".concat(strG), e);
            return new epa();
        }
    }

    public final a9g e() {
        String strG = this.a.g("stats_paywall_config");
        if (!xcg.X0(strG)) {
            try {
                a9g a9gVar = (a9g) this.c.b(a9g.Companion.serializer(), strG);
                int i = a9gVar.c;
                if (i < 1) {
                    i = 1;
                }
                boolean z = a9gVar.a;
                String str = a9gVar.b;
                List list = a9gVar.d;
                str.getClass();
                list.getClass();
                return new a9g(i, str, list, z);
            } catch (Exception e) {
                vc7 vc7Var = ef8.b;
                leg.g0("RemoteConfigManager", "Failed to parse stats paywall config: ".concat(strG), e);
            }
        }
        return new a9g(3, "", mp4.q, false);
    }

    public final int f() {
        int iF = (int) this.a.f("trakt_page_size");
        if (iF <= 0) {
            return 250;
        }
        if (iF > 1000) {
            return 1000;
        }
        return iF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (defpackage.v7h.K(r11, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r11) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4d.g(la3):java.lang.Object");
    }

    public final List h(String str) {
        mp4 mp4Var = mp4.q;
        try {
            return xcg.X0(str) ? mp4Var : (List) this.c.b(new le0(ocg.a), str);
        } catch (Exception e) {
            vc7 vc7Var = ef8.b;
            leg.g0("RemoteConfigManager", "Failed to parse string list: ".concat(str), e);
            return mp4Var;
        }
    }
}
