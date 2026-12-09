package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yk8 {
    public final String a;
    public final List b;

    public yk8(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk8)) {
            return false;
        }
        yk8 yk8Var = (yk8) obj;
        return this.a.equals(yk8Var.a) && this.b.equals(yk8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MarkdownText(text=" + this.a + ", spans=" + this.b + ")";
    }
}
