package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qfe {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public qfe(boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        str.getClass();
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
        this.i = z8;
        this.j = z9;
        this.k = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qfe)) {
            return false;
        }
        qfe qfeVar = (qfe) obj;
        return this.a == qfeVar.a && this.b == qfeVar.b && e77.i(this.c, qfeVar.c) && this.d == qfeVar.d && this.e == qfeVar.e && this.f == qfeVar.f && this.g == qfeVar.g && this.h == qfeVar.h && this.i == qfeVar.i && this.j == qfeVar.j && this.k == qfeVar.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(bjb.e(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SettingsAvailabilityContext(isSignedIn=", this.a, ", canUseNavigationRail=", this.b, ", backendName=");
        bvc.x(this.c, ", tracksLastWatched=", ", hasAccountLimits=", sbO, this.d);
        ee6.t(sbO, this.e, ", hasDailyQuota=", this.f, ", tmdbPoweredDiscover=");
        ee6.t(sbO, this.g, ", syncsToBackend=", this.h, ", hasGoogleDrive=");
        ee6.t(sbO, this.i, ", achievements=", this.j, ", canCopyActivity=");
        return lra.r(sbO, this.k, ")");
    }
}
