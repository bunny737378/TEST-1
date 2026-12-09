package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ro0 {
    public final qo0 a;
    public final String b;
    public final File c;

    public ro0(qo0 qo0Var, String str, File file) {
        this.a = qo0Var;
        if (str == null) {
            vbd.s("Null sessionId");
            throw null;
        }
        this.b = str;
        this.c = file;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ro0)) {
            return false;
        }
        ro0 ro0Var = (ro0) obj;
        return this.a.equals(ro0Var.a) && this.b.equals(ro0Var.b) && this.c.equals(ro0Var.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}
