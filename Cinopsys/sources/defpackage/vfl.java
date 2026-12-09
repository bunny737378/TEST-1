package defpackage;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class vfl {
    public final d2d a;
    public final d2d b;
    public final UUID c;

    public vfl(d2d d2dVar, d2d d2dVar2, UUID uuid) {
        this.a = d2dVar;
        this.b = d2dVar2;
        this.c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vfl)) {
            return false;
        }
        vfl vflVar = (vfl) obj;
        return this.a.equals(vflVar.a) && this.b.equals(vflVar.b) && this.c.equals(vflVar.c);
    }

    public final int hashCode() {
        return (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.a);
    }
}
