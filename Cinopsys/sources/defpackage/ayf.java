package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ayf {
    public final String a;
    public final String b;
    public final xxf c;

    public ayf(String str, String str2, xxf xxfVar) {
        this.a = str;
        this.b = str2;
        this.c = xxfVar;
    }

    public final String a() {
        return this.b;
    }

    public final xxf b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ayf.class != obj.getClass()) {
            return false;
        }
        ayf ayfVar = (ayf) obj;
        return e77.i(this.a, ayfVar.a) && e77.i(this.b, ayfVar.b) && this.c == ayfVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + 1237) * 31);
    }
}
