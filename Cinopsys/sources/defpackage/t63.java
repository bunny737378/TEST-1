package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t63 {
    public final int a;

    public t63(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t63) && this.a == ((t63) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return cg5.o(new StringBuilder("ContainerInfo(layoutId="), this.a, ')');
    }
}
