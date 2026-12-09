package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yre {
    public final String a;
    public final String b;

    public yre(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yre)) {
            return false;
        }
        yre yreVar = (yre) obj;
        return e77.i(this.a, yreVar.a) && e77.i(this.b, yreVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("ShowExternalIdRow(backendId=", this.a, ", externalIdsJson=", this.b, ")");
    }
}
