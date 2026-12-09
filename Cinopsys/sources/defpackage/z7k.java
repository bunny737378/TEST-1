package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class z7k implements d8k {
    public final String a;
    public final String b;
    public final Bitmap c;
    public final String d;
    public final String e;
    public final qv4 f;
    public final String g;

    public z7k(String str, String str2, Bitmap bitmap, String str3, String str4, qv4 qv4Var, String str5) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = bitmap;
        this.d = str3;
        this.e = str4;
        this.f = qv4Var;
        this.g = str5;
    }

    @Override // defpackage.d8k
    public final long getId() {
        return "episode|".concat(this.a).hashCode();
    }
}
