package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qq3 {
    public final String a;
    public final char b;
    public final String c;

    public qq3(String str, char c) {
        this.a = str;
        this.b = c;
        this.c = edg.B0(str, String.valueOf(c), "", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq3)) {
            return false;
        }
        qq3 qq3Var = (qq3) obj;
        return this.a.equals(qq3Var.a) && this.b == qq3Var.b;
    }

    public final int hashCode() {
        return Character.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.a + ", delimiter=" + this.b + ")";
    }
}
