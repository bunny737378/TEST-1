package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ctb {
    public final List a;
    public final String b;
    public final rn c;
    public final rn d;

    public ctb(List list, String str, rn rnVar, rn rnVar2) {
        this.a = list;
        this.b = str;
        this.c = rnVar;
        this.d = rnVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ctb) {
            ctb ctbVar = (ctb) obj;
            return this.a.equals(ctbVar.a) && this.b.equals(ctbVar.b) && this.c == ctbVar.c && this.d == ctbVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "Request(skuList=" + this.a + ", marketplace=" + this.b + ", onReceive=" + this.c + ", onError=" + this.d + ')';
    }
}
