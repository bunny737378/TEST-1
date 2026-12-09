package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class wu {
    public final Context a;
    public final w04 b;
    public final s1b c;

    public wu(Context context, w04 w04Var, s1b s1bVar) {
        this.a = context;
        this.b = w04Var;
        this.c = s1bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!wu.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        wu wuVar = (wu) obj;
        return e77.i(this.a, wuVar.a) && e77.i(this.b, wuVar.b) && ili.a(-43234558140743680L, -43234558140743680L) && this.c.equals(wuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) - 10066330) * 31);
    }
}
