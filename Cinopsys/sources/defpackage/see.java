package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class see implements pfe {
    public final j7a a;

    public see(j7a j7aVar) {
        this.a = j7aVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof see) && this.a == ((see) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetNavigationStyle(style=" + this.a + ")";
    }
}
