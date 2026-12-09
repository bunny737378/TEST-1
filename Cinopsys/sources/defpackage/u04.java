package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u04 {
    public int a = 0;

    public final int a() {
        return this.a;
    }

    public final void b(int i) {
        this.a += i;
    }

    public final void c(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u04) && this.a == ((u04) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return cg5.o(new StringBuilder("DeltaCounter(count="), this.a, ')');
    }
}
