package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oce implements pfe {
    public final String a;
    public final String b;

    public oce(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oce)) {
            return false;
        }
        oce oceVar = (oce) obj;
        return e77.i(this.a, oceVar.a) && e77.i(this.b, oceVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("BannerClicked(bannerId=", this.a, ", url=", this.b, ")");
    }
}
