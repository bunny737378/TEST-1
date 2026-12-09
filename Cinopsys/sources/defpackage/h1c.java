package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h1c implements z2c {
    public final l1f a;
    public final int b;

    public h1c(l1f l1fVar, int i) {
        this.a = l1fVar;
        this.b = i;
    }

    public final int a() {
        return this.b;
    }

    public final l1f b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1c)) {
            return false;
        }
        h1c h1cVar = (h1c) obj;
        return this.a.equals(h1cVar.a) && this.b == h1cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PrepareForCommentsNavigation(item=" + this.a + ", currentPagerIndex=" + this.b + ")";
    }
}
