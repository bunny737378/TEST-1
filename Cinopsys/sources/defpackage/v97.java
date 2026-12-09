package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class v97 extends CancellationException implements ta3 {
    public final transient da7 q;

    public v97(String str, Throwable th, da7 da7Var) {
        super(str);
        this.q = da7Var;
        if (th != null) {
            initCause(th);
        }
    }

    @Override // defpackage.ta3
    public final Throwable a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v97)) {
            return false;
        }
        v97 v97Var = (v97) obj;
        if (!e77.i(v97Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = v97Var.q;
        if (obj2 == null) {
            obj2 = oca.t;
        }
        Object obj3 = this.q;
        if (obj3 == null) {
            obj3 = oca.t;
        }
        return e77.i(obj2, obj3) && e77.i(v97Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.q;
        if (obj == null) {
            obj = oca.t;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.q;
        if (obj == null) {
            obj = oca.t;
        }
        sb.append(obj);
        return sb.toString();
    }
}
