package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cpj implements fpj {
    public final kmj a;

    public cpj(kmj kmjVar) {
        this.a = kmjVar;
    }

    public final kmj a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof cpj) && this.a.equals(((cpj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(list=" + this.a + ")";
    }
}
