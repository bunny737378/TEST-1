package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uek {
    public static final tek Companion = new tek();
    public final String a;
    public final String b;

    public /* synthetic */ uek(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, sek.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uek)) {
            return false;
        }
        uek uekVar = (uek) obj;
        return e77.i(this.a, uekVar.a) && e77.i(this.b, uekVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Route(audienceId=");
        sb.append(this.a);
        sb.append(", stepId=");
        return tb2.p(sb, this.b, ')');
    }
}
