package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class eq0 extends sg3 {
    public final Context a;
    public final evg b;
    public final evg c;
    public final String d;

    public eq0(Context context, evg evgVar, evg evgVar2, String str) {
        if (context == null) {
            vbd.s("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (evgVar == null) {
            vbd.s("Null wallClock");
            throw null;
        }
        this.b = evgVar;
        if (evgVar2 == null) {
            vbd.s("Null monotonicClock");
            throw null;
        }
        this.c = evgVar2;
        if (str != null) {
            this.d = str;
        } else {
            vbd.s("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sg3) {
            eq0 eq0Var = (eq0) ((sg3) obj);
            if (this.a.equals(eq0Var.a) && this.b.equals(eq0Var.b) && this.c.equals(eq0Var.c) && this.d.equals(eq0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return tb2.q(sb, this.d, "}");
    }
}
