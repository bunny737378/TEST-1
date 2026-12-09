package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tl {
    public final String a;

    public tl(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tl) && this.a.equals(((tl) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("TodayAt(timeStr=", this.a, ")");
    }
}
