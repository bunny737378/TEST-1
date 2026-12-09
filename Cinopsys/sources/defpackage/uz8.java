package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uz8 {
    public final ArrayList a;
    public final boolean b;

    public uz8(ArrayList arrayList, boolean z) {
        arrayList.getClass();
        this.a = arrayList;
        this.b = z;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uz8)) {
            return false;
        }
        uz8 uz8Var = (uz8) obj;
        return this.a.equals(uz8Var.a) && this.b == uz8Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Walk(pages=" + this.a + ", complete=" + this.b + ")";
    }
}
