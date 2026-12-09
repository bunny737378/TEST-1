package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nhb {
    public final int a;
    public final String b;

    public nhb(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhb)) {
            return false;
        }
        nhb nhbVar = (nhb) obj;
        return this.a == nhbVar.a && e77.i(this.b, nhbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("SeasonRelease(seasonNumber=", this.a, ", airDate=", this.b, ")");
    }
}
