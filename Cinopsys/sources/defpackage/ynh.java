package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ynh {
    public static final xnh Companion = new xnh();
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;

    public /* synthetic */ ynh(int i, Integer num, Integer num2, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
    }

    public final Integer a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final Integer c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ynh)) {
            return false;
        }
        ynh ynhVar = (ynh) obj;
        return e77.i(this.a, ynhVar.a) && e77.i(this.b, ynhVar.b) && e77.i(this.c, ynhVar.c) && e77.i(this.d, ynhVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("TmdbWatchProvider(logoPath=", this.a, ", providerId=", this.b, ", providerName=");
        sbO.append(this.c);
        sbO.append(", displayPriority=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
