package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class ze4 {
    public final int a;
    public final eo5 b;
    public final File c;

    public ze4(int i, eo5 eo5Var, File file) {
        eo5Var.getClass();
        this.a = i;
        this.b = eo5Var;
        this.c = file;
    }

    public final /* synthetic */ File a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze4)) {
            return false;
        }
        ze4 ze4Var = (ze4) obj;
        return this.a == ze4Var.a && this.b == ze4Var.b && this.c.equals(ze4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a * 31)) * 31);
    }

    public final String toString() {
        return "DownloadedFont(weight=" + this.a + ", style=" + this.b + ", file=" + this.c + ')';
    }
}
