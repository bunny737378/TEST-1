package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ye4 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final eo5 e;

    public ye4(String str, String str2, String str3, int i, eo5 eo5Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        eo5Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = eo5Var;
    }

    public final /* synthetic */ String a() {
        return this.b;
    }

    public final /* synthetic */ String b() {
        return this.c;
    }

    public final /* synthetic */ eo5 c() {
        return this.e;
    }

    public final /* synthetic */ String d() {
        return this.a;
    }

    public final /* synthetic */ int e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye4)) {
            return false;
        }
        ye4 ye4Var = (ye4) obj;
        return e77.i(this.a, ye4Var.a) && e77.i(this.b, ye4Var.b) && e77.i(this.c, ye4Var.c) && this.d == ye4Var.d && this.e == ye4Var.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.b(this.d, bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        return "DownloadableFontInfo(url=" + this.a + ", expectedMd5=" + this.b + ", family=" + this.c + ", weight=" + this.d + ", style=" + this.e + ')';
    }
}
