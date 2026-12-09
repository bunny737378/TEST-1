package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jdh {
    public final kdh a;
    public final String b;

    public jdh(kdh kdhVar, String str) {
        str.getClass();
        this.a = kdhVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jdh)) {
            return false;
        }
        jdh jdhVar = (jdh) obj;
        return this.a == jdhVar.a && e77.i(this.b, jdhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TitleLink(kind=" + this.a + ", url=" + this.b + ")";
    }
}
