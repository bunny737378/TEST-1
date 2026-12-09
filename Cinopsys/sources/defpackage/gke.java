package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gke {
    public final String a;
    public final float b;
    public final String c;

    public gke(String str, float f, String str2) {
        str.getClass();
        this.a = str;
        this.b = f;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gke)) {
            return false;
        }
        gke gkeVar = (gke) obj;
        return e77.i(this.a, gkeVar.a) && Float.compare(this.b, gkeVar.b) == 0 && this.c.equals(gkeVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fk2.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Genre(name=");
        sb.append(this.a);
        sb.append(", share=");
        sb.append(this.b);
        sb.append(", shareText=");
        return tb2.q(sb, this.c, ")");
    }
}
