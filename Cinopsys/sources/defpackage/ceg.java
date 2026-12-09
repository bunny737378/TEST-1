package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ceg {
    public final String a;
    public final String b;
    public final Integer c;

    public ceg(Integer num, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ceg)) {
            return false;
        }
        ceg cegVar = (ceg) obj;
        return this.a.equals(cegVar.a) && this.b.equals(cegVar.b) && e77.i(this.c, cegVar.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "SubscriberAttributeError(keyName=" + this.a + ", message=" + this.b + ", backendErrorCode=" + this.c + ')';
    }
}
