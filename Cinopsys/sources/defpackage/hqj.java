package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hqj {
    public final otj a;
    public final wh9 b;
    public final rtj c;

    public hqj(otj otjVar, wh9 wh9Var, rtj rtjVar) {
        rtjVar.getClass();
        this.a = otjVar;
        this.b = wh9Var;
        this.c = rtjVar;
    }

    public final rtj a() {
        return this.c;
    }

    public final wh9 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hqj)) {
            return false;
        }
        hqj hqjVar = (hqj) obj;
        return this.a.equals(hqjVar.a) && this.b == hqjVar.b && e77.i(this.c, hqjVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fk2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "NoteRow(note=" + this.a + ", type=" + this.b + ", target=" + this.c + ")";
    }
}
