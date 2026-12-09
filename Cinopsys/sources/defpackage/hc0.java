package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hc0 {
    public final int a;

    public hc0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hc0) && this.a == ((hc0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return cg5.o(new StringBuilder("AppWidgetId(appWidgetId="), this.a, ')');
    }
}
