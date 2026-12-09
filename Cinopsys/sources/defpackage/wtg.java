package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wtg {
    public final rmg a;
    public final String b;
    public final int c;

    public wtg(rmg rmgVar, String str, int i) {
        rmgVar.getClass();
        str.getClass();
        this.a = rmgVar;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtg)) {
            return false;
        }
        wtg wtgVar = (wtg) obj;
        return this.a == wtgVar.a && e77.i(this.b, wtgVar.b) && this.c == wtgVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyncQueueError(operationType=");
        sb.append(this.a);
        sb.append(", lastError=");
        sb.append(this.b);
        sb.append(", retryCount=");
        return bjb.r(sb, this.c, ")");
    }
}
