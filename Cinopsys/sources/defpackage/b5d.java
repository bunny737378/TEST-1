package defpackage;

import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes2.dex */
public final class b5d {
    public final RemoteViews a;
    public final t27 b;

    public b5d(RemoteViews remoteViews, t27 t27Var) {
        this.a = remoteViews;
        this.b = t27Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5d)) {
            return false;
        }
        b5d b5dVar = (b5d) obj;
        return this.a.equals(b5dVar.a) && this.b.equals(b5dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.a + ", view=" + this.b + ')';
    }
}
