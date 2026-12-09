package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q5h {
    public final String a;
    public String b;
    public boolean c = false;
    public r3b d = null;

    public q5h(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final r3b a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(r3b r3bVar) {
        this.d = r3bVar;
    }

    public final void e(boolean z) {
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5h)) {
            return false;
        }
        q5h q5hVar = (q5h) obj;
        return e77.i(this.a, q5hVar.a) && e77.i(this.b, q5hVar.b) && this.c == q5hVar.c && e77.i(this.d, q5hVar.d);
    }

    public final void f(String str) {
        this.b = str;
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        r3b r3bVar = this.d;
        return iD + (r3bVar == null ? 0 : r3bVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ")";
    }
}
