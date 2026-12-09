package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ktb {
    public final String a;
    public final String b;
    public final ArrayList c;

    public ktb(String str, String str2, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ktb)) {
            return false;
        }
        ktb ktbVar = (ktb) obj;
        return this.a.equals(ktbVar.a) && e77.i(this.b, ktbVar.b) && this.c.equals(ktbVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Mapping(productIdentifier=" + this.a + ", basePlanId=" + this.b + ", entitlements=" + this.c + ')';
    }
}
