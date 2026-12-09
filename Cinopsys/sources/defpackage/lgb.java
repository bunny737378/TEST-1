package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lgb {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public lgb(int i, int i2, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgb)) {
            return false;
        }
        lgb lgbVar = (lgb) obj;
        return this.a == lgbVar.a && e77.i(this.b, lgbVar.b) && e77.i(this.c, lgbVar.c) && this.d == lgbVar.d;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("PersonFrequency(personId=", this.a, ", personName=", this.b, ", profilePath=");
        sbS.append(this.c);
        sbS.append(", appearanceCount=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
