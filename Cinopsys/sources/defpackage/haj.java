package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class haj {
    public static final gaj Companion = new gaj();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ haj(int i, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof haj)) {
            return false;
        }
        haj hajVar = (haj) obj;
        return e77.i(this.a, hajVar.a) && e77.i(this.b, hajVar.b) && e77.i(this.c, hajVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("WetrakrAirs(day=", this.a, ", time=", this.b, ", timezone="), this.c, ")");
    }
}
