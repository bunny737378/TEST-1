package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class kcl implements Comparable {
    public final long q;
    public final String t;
    public final int u;
    public final long v;
    public final Object w;
    public final RuntimeException x;

    public kcl(long j, String str, int i, long j2, Object obj) {
        qgl.q(((j > 0L ? 1 : (j == 0L ? 0 : -1)) == 0) == (str != null));
        this.q = j;
        this.t = str;
        this.u = i;
        this.v = j2;
        this.w = obj;
        if (i == 5) {
            if (obj == null) {
                this.x = new NullPointerException("Null stringOrBytes");
                return;
            } else if (!(obj instanceof byte[]) && !(obj instanceof onk)) {
                this.x = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
                return;
            }
        }
        this.x = null;
    }

    public final Object a() {
        int i = this.u;
        if (i == 0) {
            return Boolean.FALSE;
        }
        if (i == 1) {
            return Boolean.TRUE;
        }
        long j = this.v;
        if (i == 2) {
            return Long.valueOf(j);
        }
        if (i == 3) {
            return Double.valueOf(Double.longBitsToDouble(j));
        }
        Object obj = this.w;
        if (i == 4) {
            obj.getClass();
            return obj;
        }
        if (i != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((onk) obj).p();
        } catch (Throwable th) {
            RuntimeException runtimeException = this.x;
            if (runtimeException != null) {
                th.addSuppressed(runtimeException);
            }
            throw th;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        kcl kclVar = (kcl) obj;
        long j = kclVar.q;
        long j2 = this.q;
        int iCompare = Long.compare(j2, j);
        if (iCompare != 0) {
            return iCompare;
        }
        if (j2 != 0) {
            return 0;
        }
        String str = this.t;
        str.getClass();
        String str2 = kclVar.t;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcl)) {
            return false;
        }
        kcl kclVar = (kcl) obj;
        return this.q == kclVar.q && Objects.equals(this.t, kclVar.t);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.q), this.t);
    }

    public final String toString() {
        String string = this.t;
        if (string == null) {
            string = Long.toString(this.q);
        }
        String strValueOf = String.valueOf(a());
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 1 + strValueOf.length());
        sb.append(string);
        sb.append(':');
        sb.append(strValueOf);
        return sb.toString();
    }
}
