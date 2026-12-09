package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class btf {
    public final yz a;
    public long b;

    public btf(yz yzVar, long j) {
        this.a = yzVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof btf) {
            btf btfVar = (btf) obj;
            if (this.a == btfVar.a && a57.b(this.b, btfVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.a + ", startSize=" + a57.c(this.b) + ")";
    }
}
