package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jce {
    public final wad a;
    public final int b;

    public jce(wad wadVar, int i) {
        this.a = wadVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jce)) {
            return false;
        }
        jce jceVar = (jce) obj;
        return this.a.equals(jceVar.a) && this.b == jceVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SettingMatch(setting=" + this.a + ", score=" + this.b + ")";
    }
}
