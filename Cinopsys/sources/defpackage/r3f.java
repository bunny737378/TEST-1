package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r3f {
    public static final q3f Companion = new q3f();
    public final String a;
    public final String b;
    public final krf c;
    public final String d;

    public /* synthetic */ r3f(int i, String str, String str2, krf krfVar, String str3) {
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
            this.c = krfVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3f)) {
            return false;
        }
        r3f r3fVar = (r3f) obj;
        return e77.i(this.a, r3fVar.a) && e77.i(this.b, r3fVar.b) && e77.i(this.c, r3fVar.c) && e77.i(this.d, r3fVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        krf krfVar = this.c;
        int iHashCode3 = (iHashCode2 + (krfVar == null ? 0 : krfVar.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklAddedListItem(to=", this.a, ", title=", this.b, ", ids=");
        sbT.append(this.c);
        sbT.append(", type=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
