package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ugf {
    public static final tgf Companion = new tgf();
    public final String a;
    public final krf b;

    public /* synthetic */ ugf(int i, String str, krf krfVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = krfVar;
        }
    }

    public final krf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ugf)) {
            return false;
        }
        ugf ugfVar = (ugf) obj;
        return e77.i(this.a, ugfVar.a) && e77.i(this.b, ugfVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        krf krfVar = this.b;
        return iHashCode + (krfVar != null ? krfVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklNotFoundItem(title=" + this.a + ", ids=" + this.b + ")";
    }
}
