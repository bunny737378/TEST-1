package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class euj {
    public static final duj Companion = new duj();
    public final String a;
    public final String b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ euj(int i, Integer num, Integer num2, String str, String str2) {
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
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euj)) {
            return false;
        }
        euj eujVar = (euj) obj;
        return e77.i(this.a, eujVar.a) && e77.i(this.b, eujVar.b) && e77.i(this.c, eujVar.c) && e77.i(this.d, eujVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(tb2.t("WetrakrPlanFeature(key=", this.a, ", type=", this.b, ", used="), this.c, ", limit=", this.d, ")");
    }
}
