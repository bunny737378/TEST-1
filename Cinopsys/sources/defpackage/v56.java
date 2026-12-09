package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v56 implements w56 {
    public final int a;

    public v56(int i) {
        this.a = i;
        if (i > 0) {
            return;
        }
        m17.a("Provided count should be larger than zero");
    }

    @Override // defpackage.w56
    public final ArrayList a(w04 w04Var, int i, int i2) {
        return jn4.w(i, this.a, i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v56) {
            return this.a == ((v56) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
