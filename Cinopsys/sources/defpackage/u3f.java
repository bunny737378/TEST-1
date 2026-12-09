package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u3f {
    public static final t3f Companion = new t3f();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ u3f(int i, String str, String str2, String str3) {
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
        if (!(obj instanceof u3f)) {
            return false;
        }
        u3f u3fVar = (u3f) obj;
        return e77.i(this.a, u3fVar.a) && e77.i(this.b, u3fVar.b) && e77.i(this.c, u3fVar.c);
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
        return tb2.q(tb2.t("SimklAirs(day=", this.a, ", time=", this.b, ", timezone="), this.c, ")");
    }
}
