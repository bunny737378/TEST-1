package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ncd {
    public final String a;
    public final int b;
    public String c;
    public final String d;

    public ncd(int i, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = null;
        this.d = str2;
    }

    public final boolean a() {
        return this.c != null;
    }

    public final boolean b() {
        return this.c == null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ncd)) {
            return false;
        }
        ncd ncdVar = (ncd) obj;
        return this.b == ncdVar.b && Objects.equals(this.a, ncdVar.a) && Objects.equals(this.c, ncdVar.c) && Objects.equals(this.d, ncdVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d);
    }

    public ncd(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }
}
