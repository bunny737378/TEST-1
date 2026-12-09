package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class my7 implements gz7 {
    public final boolean a;

    public my7(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof my7) && this.a == ((my7) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetListLayout(on=", ")", this.a);
    }
}
