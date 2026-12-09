package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qwi {
    public final String a;
    public final String b;

    public qwi(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qwi)) {
            return false;
        }
        qwi qwiVar = (qwi) obj;
        return this.a.equals(qwiVar.a) && this.b.equals(qwiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("ValueUnit(value=", this.a, ", unit=", this.b, ")");
    }
}
