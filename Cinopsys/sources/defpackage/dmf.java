package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dmf {
    public static final cmf Companion = new cmf();
    public final String a;
    public final String b;

    public /* synthetic */ dmf(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, bmf.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dmf)) {
            return false;
        }
        dmf dmfVar = (dmf) obj;
        return e77.i(this.a, dmfVar.a) && e77.i(this.b, dmfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("SimklRevokeRequest(clientId=", this.a, ", token=", this.b, ")");
    }

    public dmf(String str) {
        str.getClass();
        this.a = "dbbcb942926a2d40e049a88100da1a7cd8cbc6a3615cd92f24476b52e32ff85b";
        this.b = str;
    }
}
