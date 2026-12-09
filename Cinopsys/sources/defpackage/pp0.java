package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pp0 extends if3 {
    public final String a;
    public final int b;
    public final List c;

    public pp0(int i, String str, List list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof if3) {
            pp0 pp0Var = (pp0) ((if3) obj);
            if (this.a.equals(pp0Var.a) && this.b == pp0Var.b && this.c.equals(pp0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Thread{name=");
        sb.append(this.a);
        sb.append(", importance=");
        sb.append(this.b);
        sb.append(", frames=");
        return ee6.i("}", sb, this.c);
    }
}
