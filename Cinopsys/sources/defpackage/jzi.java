package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jzi {
    public final String a;
    public final String b;

    public jzi(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        boolean zI;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jzi)) {
            return false;
        }
        jzi jziVar = (jzi) obj;
        if (e77.i(this.a, jziVar.a)) {
            String str = jziVar.b;
            String str2 = this.b;
            if (str2 != null) {
                zI = e77.i(str2, str);
            } else {
                zI = str == null;
            }
            if (zI) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return ycg.n0("\n            |ViewInfo {\n            |   name = '" + this.a + "',\n            |   sql = '" + this.b + "'\n            |}\n        ");
    }
}
