package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class c8k implements d8k {
    public final String a;
    public final String b;
    public final Bitmap c;
    public final String d;
    public final qv4 e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final boolean k;
    public final String l;

    public c8k(String str, String str2, Bitmap bitmap, String str3, qv4 qv4Var, int i, int i2, int i3, int i4, String str4, boolean z, String str5) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = bitmap;
        this.d = str3;
        this.e = qv4Var;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = str4;
        this.k = z;
        this.l = str5;
    }

    @Override // defpackage.d8k
    public final long getId() {
        return ("show|" + this.a).hashCode();
    }
}
