package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jfb implements uc2 {
    public static final ifb Companion = new ifb();
    public final String a;
    public final Integer b;

    public /* synthetic */ jfb(int i, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jfb)) {
            return false;
        }
        jfb jfbVar = (jfb) obj;
        return e77.i(this.a, jfbVar.a) && e77.i(this.b, jfbVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PersonDetailKey(backendId=" + this.a + ", tmdbPersonId=" + this.b + ")";
    }

    public jfb(Integer num, String str) {
        this.a = str;
        this.b = num;
    }

    public /* synthetic */ jfb(String str, Integer num, int i) {
        this((i & 2) != 0 ? null : num, (i & 1) != 0 ? null : str);
    }
}
