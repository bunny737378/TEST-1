package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class jp8 {
    public final boolean a;
    public final int b;
    public final Set c;

    public jp8(Set set, int i) {
        boolean z = (i & 1) == 0;
        int i2 = (i & 2) != 0 ? 0 : 1;
        set = (i & 4) != 0 ? tp4.q : set;
        set.getClass();
        this.a = z;
        this.b = i2;
        this.c = set;
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final Set c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp8)) {
            return false;
        }
        jp8 jp8Var = (jp8) obj;
        return this.a == jp8Var.a && this.b == jp8Var.b && this.c.equals(jp8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "JournalPhase(committed=" + this.a + ", failed=" + this.b + ", touched=" + this.c + ")";
    }
}
