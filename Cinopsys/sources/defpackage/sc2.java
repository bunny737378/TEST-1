package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sc2 {
    public static final rc2 Companion = new rc2();
    public static final zj7[] j = {e77.H(ip7.t, new rq1(28)), null, null, null, null, null, null, null, null};
    public final wv0 a;
    public final String b;
    public final int c;
    public final gc2 d;
    public final gc2 e;
    public final gc2 f;
    public final gc2 g;
    public final yb8 h;
    public final tfe i;

    public /* synthetic */ sc2(int i, wv0 wv0Var, String str, int i2, gc2 gc2Var, gc2 gc2Var2, gc2 gc2Var3, gc2 gc2Var4, yb8 yb8Var, tfe tfeVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, qc2.a.e());
            throw null;
        }
        this.a = wv0Var;
        this.b = str;
        this.c = i2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = gc2Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = gc2Var2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = gc2Var3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = gc2Var4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = yb8Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = tfeVar;
        }
    }

    public static sc2 a(sc2 sc2Var, gc2 gc2Var, gc2 gc2Var2, gc2 gc2Var3, gc2 gc2Var4, int i) {
        wv0 wv0Var = sc2Var.a;
        String str = sc2Var.b;
        int i2 = sc2Var.c;
        if ((i & 8) != 0) {
            gc2Var = sc2Var.d;
        }
        gc2 gc2Var5 = gc2Var;
        if ((i & 16) != 0) {
            gc2Var2 = sc2Var.e;
        }
        gc2 gc2Var6 = gc2Var2;
        if ((i & 32) != 0) {
            gc2Var3 = sc2Var.f;
        }
        gc2 gc2Var7 = gc2Var3;
        if ((i & 64) != 0) {
            gc2Var4 = sc2Var.g;
        }
        yb8 yb8Var = sc2Var.h;
        tfe tfeVar = sc2Var.i;
        wv0Var.getClass();
        str.getClass();
        return new sc2(wv0Var, str, i2, gc2Var5, gc2Var6, gc2Var7, gc2Var4, yb8Var, tfeVar);
    }

    public final wv0 b() {
        return this.a;
    }

    public final yb8 c() {
        return this.h;
    }

    public final tfe d() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc2)) {
            return false;
        }
        sc2 sc2Var = (sc2) obj;
        return this.a == sc2Var.a && e77.i(this.b, sc2Var.b) && this.c == sc2Var.c && e77.i(this.d, sc2Var.d) && e77.i(this.e, sc2Var.e) && e77.i(this.f, sc2Var.f) && e77.i(this.g, sc2Var.g) && e77.i(this.h, sc2Var.h) && e77.i(this.i, sc2Var.i);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31);
        gc2 gc2Var = this.d;
        int iHashCode = (iB + (gc2Var == null ? 0 : gc2Var.hashCode())) * 31;
        gc2 gc2Var2 = this.e;
        int iHashCode2 = (iHashCode + (gc2Var2 == null ? 0 : gc2Var2.hashCode())) * 31;
        gc2 gc2Var3 = this.f;
        int iHashCode3 = (iHashCode2 + (gc2Var3 == null ? 0 : gc2Var3.hashCode())) * 31;
        gc2 gc2Var4 = this.g;
        int iHashCode4 = (iHashCode3 + (gc2Var4 == null ? 0 : gc2Var4.hashCode())) * 31;
        yb8 yb8Var = this.h;
        int iHashCode5 = (iHashCode4 + (yb8Var == null ? 0 : yb8Var.hashCode())) * 31;
        tfe tfeVar = this.i;
        return iHashCode5 + (tfeVar != null ? tfeVar.a.hashCode() : 0);
    }

    public final String toString() {
        return "CinopsysDualBackup(activeBackend=" + this.a + ", appVersion=" + this.b + ", schemaVersion=" + this.c + ", trakt=" + this.d + ", simkl=" + this.e + ", mdblist=" + this.f + ", wetrakr=" + this.g + ", profile=" + this.h + ", settings=" + this.i + ")";
    }

    public sc2(wv0 wv0Var, String str, int i, gc2 gc2Var, gc2 gc2Var2, gc2 gc2Var3, gc2 gc2Var4, yb8 yb8Var, tfe tfeVar) {
        wv0Var.getClass();
        str.getClass();
        this.a = wv0Var;
        this.b = str;
        this.c = i;
        this.d = gc2Var;
        this.e = gc2Var2;
        this.f = gc2Var3;
        this.g = gc2Var4;
        this.h = yb8Var;
        this.i = tfeVar;
    }

    public /* synthetic */ sc2(wv0 wv0Var, String str, int i, gc2 gc2Var, yb8 yb8Var, tfe tfeVar, int i2) {
        this(wv0Var, str, i, (i2 & 8) != 0 ? null : gc2Var, null, null, null, (i2 & 128) != 0 ? null : yb8Var, (i2 & 256) != 0 ? null : tfeVar);
    }
}
